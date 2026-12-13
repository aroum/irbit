package io.github.aroum.launcher

import io.github.aroum.android.common.BackupStreams
import org.json.JSONArray
import org.json.JSONObject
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

    @Test fun restoresV1BackupWithRoleThemeAndExistingSelection() {
        val theme = oldNightTheme()
        val bytes = ByteArrayOutputStream()
        ZipOutputStream(bytes).use { zip ->
            val entries = mapOf(
                "manifest.json" to """{"version":1}""",
                "settings.json" to """{"theme":3,"theme_id":"old-night:dark","font":"system"}""",
                "apps.json" to "{}",
                "themes/custom.json" to theme.toString(),
            )
            for ((name, contents) in entries) {
                zip.putNextEntry(ZipEntry(name))
                zip.write(contents.toByteArray())
                zip.closeEntry()
            }
        }

        val restored = Backup.read(bytes.toByteArray().inputStream())
        val saved = CustomTheme.parse(restored.getValue("custom_theme") as String)
        assertEquals(restored["theme_id"], saved.storageKey)
        assertEquals("#112233", saved.json.getJSONObject("colors").getString("accent"))
        assertEquals("#445566", saved.json.getJSONObject("colors").getString("link"))
    }

    @Test fun importsOldThemeArrayAndExportsMixedDayNightPair() {
        val oldNight = CustomTheme.parseAll(JSONArray().put(oldNightTheme()).toString()).single()
        val day = CustomTheme.builtIn(dark = false)
        val variants = CustomTheme.parseAll(CustomTheme.exportPair(oldNight, day).toString())
        assertEquals(listOf(day.storageKey, oldNight.storageKey), variants.map { it.storageKey })
        assertEquals("#445566", variants[1].json.getJSONObject("colors").getString("link"))
    }

    private fun oldNightTheme() = JSONObject("""
        {
          "schemaVersion": 1, "id": "old-night", "name": "Old night", "variant": "dark",
          "colors": {
            "background": "#282828", "surface": "#3c3836", "text": "#ebdbb2",
            "secondaryText": "#a89984", "accent": "#112233", "error": "#fb4934",
            "selection": "#504945", "divider": "#504945", "link": "#445566", "checkbox": "#b8bb26"
          }
        }
    """.trimIndent())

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
