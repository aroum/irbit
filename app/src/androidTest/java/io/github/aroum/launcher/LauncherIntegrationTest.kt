package io.github.aroum.launcher

import android.app.Instrumentation
import android.content.Context
import android.content.Intent
import android.content.pm.LauncherApps
import android.net.Uri
import android.os.Process
import android.os.SystemClock
import android.view.accessibility.AccessibilityNodeInfo
import android.widget.LinearLayout
import android.widget.TextView
import androidx.test.platform.app.InstrumentationRegistry
import java.io.File
import java.util.concurrent.CountDownLatch
import java.util.concurrent.TimeUnit.SECONDS
import java.util.zip.ZipEntry
import java.util.zip.ZipOutputStream
import org.junit.Assert.assertArrayEquals
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class LauncherIntegrationTest {
    private val instrumentation: Instrumentation = InstrumentationRegistry.getInstrumentation()
    private val context = instrumentation.targetContext
    private val preferences = context.getSharedPreferences("launcher", Context.MODE_PRIVATE)

    private fun launch(): MainActivity {
        check(preferences.edit().putBoolean("home_offer_seen", true).commit())
        return instrumentation.startActivitySync(
            Intent(context, MainActivity::class.java).addFlags(Intent.FLAG_ACTIVITY_NEW_TASK),
        ) as MainActivity
    }

    @Test fun cancellingAndConfirmingRestoreWithTheSameFontId() {
        val font = File("/system/fonts").listFiles().orEmpty().first {
            it.isFile && it.extension == "ttf" && it.length() in 12..1_000_000 &&
                runCatching { android.graphics.Typeface.createFromFile(it) }.isSuccess
        }
        val incoming = font.readBytes()
        val fonts = File(context.filesDir, "fonts").apply { mkdirs() }
        val previous = File(fonts, "custom.ttf").apply { writeBytes(incoming + byteArrayOf(0)) }
        val before = previous.readBytes()
        val beforeNames = fonts.list().orEmpty().toSet()
        val currentFont = org.json.JSONObject().put("id", "custom")
            .put("name", "Current").put("file", previous.name)
        check(preferences.edit().putString("font", "custom").putString("font_id", "custom")
            .putString("imported_fonts", org.json.JSONArray().put(currentFont).toString()).commit())
        val archive = File.createTempFile("integration-", ".zip", context.cacheDir)
        ZipOutputStream(archive.outputStream()).use { zip ->
            for ((name, bytes) in mapOf(
                "manifest.json" to """{"version":1}""".toByteArray(),
                "settings.json" to """{"theme":0,"font":"custom"}""".toByteArray(),
                "apps.json" to "{}".toByteArray(),
                "note.md" to "restored note".toByteArray(),
                "fonts/custom.ttf" to incoming,
            )) {
                zip.putNextEntry(ZipEntry(name))
                zip.write(bytes)
                zip.closeEntry()
            }
        }
        val activity = launch()
        try {
            val resultMethod = MainActivity::class.java.getDeclaredMethod(
                "onActivityResult", Int::class.javaPrimitiveType, Int::class.javaPrimitiveType, Intent::class.java,
            )
            fun importArchive() = instrumentation.runOnMainSync {
                resultMethod.invoke(activity, 4, android.app.Activity.RESULT_OK, Intent().setData(Uri.fromFile(archive)))
            }
            importArchive()
            val cancel = context.getString(android.R.string.cancel)
            waitUntil { dialogButton(cancel) != null }
            assertArrayEquals(before, previous.readBytes())
            assertTrue(dialogButton(cancel)?.performAction(AccessibilityNodeInfo.ACTION_CLICK) == true)
            waitUntil { dialogButton(cancel) == null }
            assertArrayEquals(before, previous.readBytes())
            assertEquals(beforeNames, fonts.list().orEmpty().toSet())
            assertEquals(previous.name, org.json.JSONArray(preferences.getString("imported_fonts", null))
                .getJSONObject(0).getString("file"))

            importArchive()
            val okay = context.getString(android.R.string.ok)
            waitUntil { dialogButton(okay) != null }
            assertTrue(dialogButton(okay)?.performAction(AccessibilityNodeInfo.ACTION_CLICK) == true)
            val note = File(context.filesDir, "note.md")
            waitUntil { note.exists() && note.readText() == "restored note" }
            val installed = org.json.JSONArray(preferences.getString("imported_fonts", null))
                .getJSONObject(0).getString("file")
            assertEquals("custom", preferences.getString("font_id", null))
            assertArrayEquals(incoming, File(fonts, installed).readBytes())
        } finally {
            instrumentation.runOnMainSync { activity.finish() }
            archive.delete()
        }
    }

    @Test fun aVisibleIconRecoversAfterTheQueueDrains() {
        val activity = launch()
        val workerField = MainActivity::class.java.getDeclaredField("worker").apply { isAccessible = true }
        val worker = workerField.get(activity) as BackgroundWork
        val release = CountDownLatch(1)
        try {
            val ready = CountDownLatch(1)
            assertTrue(worker.submit(PRIORITY_LOW) { ready.countDown() })
            assertTrue(ready.await(10, SECONDS))
            instrumentation.waitForIdleSync()

            val launcher = context.getSystemService(LauncherApps::class.java)
            val app = checkNotNull(launcher).getActivityList(null, Process.myUserHandle()).first {
                it.componentName.packageName != context.packageName &&
                    it.getIcon(context.resources.displayMetrics.densityDpi).constantState != null
            }
            val active = CountDownLatch(1)
            assertTrue(worker.submit(PRIORITY_HIGH) {
                active.countDown()
                release.await(15, SECONDS)
            })
            assertTrue(active.await(10, SECONDS))
            repeat(128) { assertTrue(worker.submit(PRIORITY_MEDIUM) {}) }

            lateinit var row: TextView
            instrumentation.runOnMainSync {
                preferences.edit().putBoolean("app_icons", true).apply()
                row = TextView(activity).apply { text = "icon test" }
                activity.findViewById<LinearLayout>(R.id.screen).addView(row)
                val bind = MainActivity::class.java.getDeclaredMethod(
                    "bindIcon", TextView::class.java, android.content.pm.LauncherActivityInfo::class.java,
                ).apply { isAccessible = true }
                bind.invoke(activity, row, app)
                assertTrue(row.compoundDrawablesRelative[0] == null)
            }
            release.countDown()
            waitUntil {
                var loaded = false
                instrumentation.runOnMainSync { loaded = row.compoundDrawablesRelative[0] != null }
                loaded
            }
        } finally {
            release.countDown()
            instrumentation.runOnMainSync { activity.finish() }
        }
    }

    private fun dialogButton(label: String): AccessibilityNodeInfo? =
        instrumentation.uiAutomation.rootInActiveWindow?.findAccessibilityNodeInfosByText(label)
            ?.firstOrNull { it.isClickable && it.text?.toString() == label }

    private fun waitUntil(condition: () -> Boolean) {
        val deadline = SystemClock.uptimeMillis() + 12_000
        while (!condition()) {
            check(SystemClock.uptimeMillis() < deadline) { "Timed out waiting for Launcher UI" }
            SystemClock.sleep(50)
        }
    }
}
