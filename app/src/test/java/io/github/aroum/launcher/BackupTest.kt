package io.github.aroum.launcher

import io.github.aroum.android.common.BackupStreams
import org.json.JSONArray
import org.junit.Assert.assertArrayEquals
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotEquals
import org.junit.Assert.assertThrows
import org.junit.Rule
import org.junit.Test
import org.junit.rules.TemporaryFolder
import java.io.ByteArrayOutputStream
import java.util.zip.ZipEntry
import java.util.zip.ZipOutputStream

class BackupTest {
    @get:Rule val temp = TemporaryFolder()

    @Test fun stagesFontWithSameIdWithoutReplacingInstalledFile() {
        val installed = temp.newFolder("fonts")
        val active = installed.resolve("custom.ttf").apply { writeText("current font") }
        val staged = temp.newFolder("restore")
        val incoming = ByteArray(12).apply { this[1] = 1 }
        val bytes = ByteArrayOutputStream()
        ZipOutputStream(bytes).use { zip ->
            val entries = mapOf(
                "manifest.json" to """{"version":1}""".toByteArray(),
                "settings.json" to """{"theme":0,"font":"custom"}""".toByteArray(),
                "apps.json" to "{}".toByteArray(),
                "fonts/custom.ttf" to incoming,
            )
            for ((name, data) in entries) {
                zip.putNextEntry(ZipEntry(name))
                zip.write(data)
                zip.closeEntry()
            }
        }

        val values = Backup.read(bytes.toByteArray().inputStream(), staged)
        val font = JSONArray(values.getValue("imported_fonts") as String).getJSONObject(0)
        val filename = font.getString("file")
        assertEquals("custom", font.getString("id"))
        assertNotEquals(active.name, filename)
        assertArrayEquals(incoming, staged.resolve(filename).readBytes())
        assertEquals("current font", active.readText())
        staged.deleteRecursively()
        assertEquals(listOf(active.name), installed.list()?.toList())
    }

    @Test fun roundTripsGroupsWithPipesAndPinsAboveTheDisplayLimit() {
        val order = JSONArray(listOf("Work|Personal", "Other")).toString()
        val preferences = mapOf(
            "groups" to setOf("Work|Personal", "Other"),
            "group_order" to order,
            "max_pins" to 1,
            "pins" to "one|two",
        )
        val bytes = ByteArrayOutputStream()
        Backup.write(bytes, preferences, "")
        val restored = Backup.read(bytes.toByteArray().inputStream())
        assertEquals(listOf("Work|Personal", "Other"),
            decodeGroupOrder(restored.getValue("group_order") as String, setOf("Work|Personal", "Other")))
        assertEquals("one|two", restored["pins"])
        assertEquals(1, restored["max_pins"])
        assertEquals(listOf("Work|Personal"), decodeGroupOrder("Work|Personal", setOf("Work|Personal")))
    }

    @Test fun roundTripsCustomThemeAndRejectsInvalidColor() {
        val theme = CustomTheme.builtIn(dark = true).json
        val colors = theme.getJSONObject("dark")
        colors.put("bright_blue", "#A1b2C3")
        val bytes = ByteArrayOutputStream()
        Backup.write(bytes, mapOf("custom_theme" to theme.toString()), "")
        val restored = Backup.read(bytes.toByteArray().inputStream())
        val restoredTheme = CustomTheme.parse(restored.getValue("custom_theme") as String)
        assertEquals("#a1b2c3", restoredTheme.json.getJSONObject("dark").getString("bright_blue"))

        colors.put("bright_blue", "#A1b2C3ff")
        assertThrows(IllegalArgumentException::class.java) { CustomTheme.parse(theme.toString()) }
    }

    @Test fun roundTripsTwentyFourPinnedApps() {
        val pins = (1..24).joinToString("|") { "example.app$it/.Main" }
        val bytes = ByteArrayOutputStream()
        Backup.write(bytes, mapOf("max_pins" to 24, "pins" to pins), "")
        val restored = Backup.read(bytes.toByteArray().inputStream())
        assertEquals(24, restored["max_pins"])
        assertEquals(pins, restored["pins"])
    }

    @Test fun restoresSplitShadeOnlyForVerticalSwipes() {
        val vertical = ByteArrayOutputStream()
        Backup.write(vertical, mapOf("gesture_up" to 5, "gesture_down" to 5), "")
        val restored = Backup.read(vertical.toByteArray().inputStream())
        assertEquals(5, restored["gesture_up"])
        assertEquals(5, restored["gesture_down"])

        val horizontal = ByteArrayOutputStream()
        Backup.write(horizontal, mapOf("gesture_left" to 5), "")
        assertThrows(IllegalArgumentException::class.java) {
            Backup.read(horizontal.toByteArray().inputStream())
        }
    }

    @Test fun rejectsUnexpectedArchivePaths() {
        val bytes = ByteArrayOutputStream()
        ZipOutputStream(bytes).use { zip ->
            zip.putNextEntry(ZipEntry("../settings.json"))
            zip.write(byteArrayOf(1))
        }
        assertThrows(IllegalStateException::class.java) { Backup.read(bytes.toByteArray().inputStream()) }
    }

    @Test fun enforcesUncompressedSizeLimit() {
        val bytes = byteArrayOf(1, 2)
        assertArrayEquals(bytes, BackupStreams.readBounded(bytes.inputStream(), 2))
        assertThrows(IllegalArgumentException::class.java) { BackupStreams.readBounded(bytes.inputStream(), 1) }
    }

    @Test fun rejectsExcessBackupEntries() {
        val bytes = ByteArrayOutputStream()
        ZipOutputStream(bytes).use { zip ->
            repeat(MAX_BACKUP_ENTRIES + 1) { index ->
                zip.putNextEntry(ZipEntry("themes/user/t$index-dark.json"))
                zip.write("{}".toByteArray())
                zip.closeEntry()
            }
        }
        assertThrows(IllegalArgumentException::class.java) { Backup.read(bytes.toByteArray().inputStream()) }
    }
}
