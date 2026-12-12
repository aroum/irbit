package io.github.aroum.launcher

import android.util.Base64
import org.json.JSONArray
import org.json.JSONObject
import java.io.File
import java.io.InputStream
import java.io.OutputStream
import java.util.zip.ZipEntry
import java.util.zip.ZipInputStream
import java.util.zip.ZipOutputStream

internal const val FONT_LIMIT = 6 * 1024 * 1024
internal val MAX_PINS_RANGE = 1..24

internal const val JSON_LIMIT = 256 * 1024
internal const val THEME_LIMIT = 32 * 1024
internal const val MAX_BACKUP_ENTRIES = 64
internal const val MAX_BACKUP_THEMES = 16
internal const val MAX_BACKUP_FONTS = 16
internal const val TOTAL_BACKUP_LIMIT = MAX_BACKUP_FONTS * FONT_LIMIT +
    (MAX_BACKUP_THEMES + 3) * THEME_LIMIT + 3 * JSON_LIMIT + NOTE_LIMIT + 1024

internal fun InputStream.readBounded(limit: Int): ByteArray {
    val output = java.io.ByteArrayOutputStream()
    val buffer = ByteArray(8192)
    while (true) {
        val count = read(buffer)
        if (count < 0) break
        require(count <= limit - output.size()) { "File exceeds size limit" }
        output.write(buffer, 0, count)
    }
    return output.toByteArray()
}

private fun InputStream.copyBounded(output: OutputStream, limit: Int, remainingTotal: Long): Long {
    val buffer = ByteArray(8192)
    var written = 0L
    while (true) {
        val count = read(buffer)
        if (count < 0) break
        written += count
        require(written <= limit && written <= remainingTotal) { "Archive exceeds size limit" }
        output.write(buffer, 0, count)
    }
    return written
}

internal fun decodeGroupOrder(value: String, groups: Set<String>): List<String> {
    if (value.startsWith("[")) {
        runCatching {
            val array = JSONArray(value)
            return (0 until array.length()).map(array::getString)
        }
    }
    return if (value in groups) listOf(value) else value.split('|').filter(String::isNotEmpty)
}

internal object Backup {
    private val switches = setOf("show_clock", "show_date", "combine_date_time", "show_weather", "show_calendar", "show_note",
        "app_icons", "sort_frequency", "auto_launch", "hide_grouped_from_all", "show_group_in_all",
        "wallpaper", "show_status", "animations")
    private val fontSizes = mapOf(
        "font_size_clock" to 16..64,
        "font_size_weather" to 12..64,
        "font_size_date" to 10..36,
        "font_size_calendar" to 10..36,
        "font_size_note" to 10..36,
        "font_size_editor" to 10..36,
        "font_size_pins" to 10..36,
        "font_size_drawer" to 12..36,
        "font_size_settings" to 12..28,
    )
    private val numbers = mapOf("note_lines" to 1..12, "max_pins" to MAX_PINS_RANGE, "pin_columns" to 1..4,
        "alignment" to 0..2, "time_format" to 0..2, "date_format" to 0..4, "weather_format" to 0..WEATHER_FORMAT_F_ICON,
        "wallpaper_opacity" to 0..100, "weather_minutes" to WEATHER_MINUTES_RANGE,
        "weather_provider" to WeatherProvider.entries.indices,
        "gesture_hold" to 0..4, "gesture_up" to 0..5, "gesture_down" to 0..5,
        "gesture_left" to 0..4, "gesture_right" to 0..4) + fontSizes
    private val stringSettings = listOf("left_app", "clock_target", "calendar_target", "all_label",
        "theme_id", "auto_day_id", "auto_night_id", "font_id")
    private val themeFiles = mapOf("custom_theme" to "themes/custom.json",
        "auto_dark" to "themes/auto-dark.json", "auto_light" to "themes/auto-light.json")
    private val limits = mapOf(
        "manifest.json" to 1024, "note.md" to NOTE_LIMIT, "settings.json" to JSON_LIMIT, "apps.json" to JSON_LIMIT,
        "fonts/custom.ttf" to FONT_LIMIT, "fonts/custom.otf" to FONT_LIMIT, "fonts/manifest.json" to JSON_LIMIT,
    ) + themeFiles.values.associateWith { THEME_LIMIT }

    fun write(output: OutputStream, preferences: Map<String, *>, note: String, fontsDir: File? = null) {
        val settings = JSONObject().put("theme", preferences["theme"] ?: 0)
            .put("font", preferences["font"] ?: "system")
        (preferences["weather_city"] as? String)?.let { settings.put("weatherCity", JSONObject(it)) }
        for (key in switches + numbers.keys + stringSettings) {
            preferences[key]?.let { settings.put(key, it) }
        }
        (preferences["calendars"] as? Set<*>)?.let { settings.put("calendars", JSONArray(it.toList())) }
        val apps = JSONObject()
        for ((key, value) in preferences) {
            if (key == "pins" || key == "group_order" || key.startsWith("alias:") || key.startsWith("group:") || key.startsWith("count:")) apps.put(key, value)
            if (key == "groups" || key == "hidden") apps.put(key, JSONArray((value as Set<*>).toList()))
        }
        ZipOutputStream(output).use { zip ->
            var remaining = TOTAL_BACKUP_LIMIT.toLong()
            val writtenEntries = mutableSetOf<String>()
            fun openEntry(name: String, size: Long) {
                require(writtenEntries.add(name) && writtenEntries.size <= MAX_BACKUP_ENTRIES)
                require(size <= limitFor(name) && size <= remaining)
                zip.putNextEntry(ZipEntry(name))
            }
            fun writeBytes(name: String, bytes: ByteArray) {
                openEntry(name, bytes.size.toLong())
                zip.write(bytes)
                zip.closeEntry()
                remaining -= bytes.size
            }
            writeBytes("note.md", note.toByteArray())
            writeBytes("manifest.json", """{"version":1}""".toByteArray())
            writeBytes("settings.json", settings.toString().toByteArray())
            writeBytes("apps.json", apps.toString().toByteArray())
            for ((key, filename) in themeFiles) {
                (preferences[key] as? String)?.let { writeBytes(filename, it.toByteArray()) }
            }
            (preferences["imported_themes"] as? String)?.let { raw ->
                val array = JSONArray(raw)
                require(array.length() <= MAX_BACKUP_THEMES)
                for (i in 0 until array.length()) {
                    val theme = CustomTheme.parse(array.getString(i))
                    val entryName = "themes/user/${theme.id}-${if (theme.dark) "dark" else "light"}.json"
                    writeBytes(entryName, theme.json.toString().toByteArray())
                }
            }
            val importedRaw = preferences["imported_fonts"] as? String
            if (importedRaw != null) {
                val array = JSONArray(importedRaw)
                require(array.length() <= MAX_BACKUP_FONTS)
                val fontMeta = JSONArray()
                for (i in 0 until array.length()) {
                    val item = array.getJSONObject(i)
                    val id = item.getString("id")
                    val name = item.getString("name")
                    val localFile = item.optString("file").takeIf { it.isNotEmpty() }?.let {
                        fontsDir?.let { dir -> File(dir, it).takeIf(File::isFile) }
                    }
                    if (localFile != null) {
                        val size = localFile.length()
                        require(size in 12..FONT_LIMIT.toLong())
                        val header = ByteArray(12)
                        localFile.inputStream().use { stream ->
                            require(stream.read(header) == 12)
                        }
                        val ext = fontExtension(header)
                        val fileName = "fonts/user/$id.$ext"
                        openEntry(fileName, size)
                        remaining -= localFile.inputStream().use { it.copyBounded(zip, FONT_LIMIT, remaining) }
                        zip.closeEntry()
                        fontMeta.put(JSONObject().put("id", id).put("name", name).put("file", fileName))
                    } else if (item.has("data")) {
                        val bytes = Base64.decode(item.getString("data"), Base64.NO_WRAP)
                        val ext = fontExtension(bytes)
                        val fileName = "fonts/user/$id.$ext"
                        writeBytes(fileName, bytes)
                        fontMeta.put(JSONObject().put("id", id).put("name", name).put("file", fileName))
                    }
                }
                if (fontMeta.length() > 0) writeBytes("fonts/manifest.json", fontMeta.toString().toByteArray())
            } else {
                (preferences["custom_font"] as? String)?.let {
                    val bytes = Base64.decode(it, Base64.NO_WRAP)
                    writeBytes("fonts/custom.${fontExtension(bytes)}", bytes)
                }
            }
        }
    }

    private fun limitFor(name: String): Int = limits[name] ?: when {
        name.startsWith("themes/user/") && name.endsWith(".json") -> THEME_LIMIT
        name.startsWith("fonts/user/") && (name.endsWith(".ttf") || name.endsWith(".otf")) -> FONT_LIMIT
        else -> error("Unknown backup entry")
    }

    fun read(input: InputStream, fontsDir: File? = null): Map<String, Any> {
        val entries = mutableMapOf<String, ByteArray>()
        val stagedFonts = mutableMapOf<String, File>()
        val tempFiles = mutableListOf<File>()
        if (fontsDir != null && !fontsDir.exists()) fontsDir.mkdirs()
        try {
            val seen = mutableSetOf<String>()
            var entryCount = 0
            var totalBytes = 0L
            var themeCount = 0
            var fontCount = 0
            ZipInputStream(input).use { zip ->
                while (true) {
                    val entry = zip.nextEntry ?: break
                    entryCount++
                    require(entryCount <= MAX_BACKUP_ENTRIES) { "Too many backup entries" }
                    require(!entry.isDirectory && entry.name !in seen)
                    seen += entry.name
                    val limit = limitFor(entry.name)
                    if (entry.size > 0) {
                        require(entry.size <= limit && totalBytes + entry.size <= TOTAL_BACKUP_LIMIT) {
                            "Archive exceeds size limit"
                        }
                    }
                    if (entry.name.startsWith("themes/user/")) {
                        themeCount++
                        require(themeCount <= MAX_BACKUP_THEMES) { "Too many themes" }
                    }
                    val isFontEntry = entry.name == "fonts/custom.ttf" ||
                        entry.name == "fonts/custom.otf" ||
                        entry.name.startsWith("fonts/user/")
                    if (isFontEntry) {
                        fontCount++
                        require(fontCount <= MAX_BACKUP_FONTS) { "Too many fonts" }
                    }
                    val remaining = TOTAL_BACKUP_LIMIT - totalBytes
                    if (isFontEntry && fontsDir != null) {
                        val temp = File.createTempFile("font-", ".${entry.name.substringAfterLast('.')}", fontsDir)
                        tempFiles += temp
                        val size = temp.outputStream().use { out ->
                            zip.copyBounded(out, limit, remaining)
                        }
                        totalBytes += size
                        val header = ByteArray(12)
                        temp.inputStream().use { require(it.read(header) == 12) }
                        require(entry.name.endsWith(".${fontExtension(header)}"))
                        stagedFonts[entry.name] = temp
                    } else {
                        val maxRead = minOf(limit.toLong(), remaining).toInt()
                        val bytes = zip.readBounded(maxRead)
                        totalBytes += bytes.size
                        entries[entry.name] = bytes
                    }
                    zip.closeEntry()
                }
            }
            fun json(name: String) = JSONObject(entries.getValue(name).decodeToString(throwOnInvalidSequence = true))
            require(json("manifest.json").get("version") == 1)
            val settings = json("settings.json")
            val theme = settings.get("theme")
            val font = settings.get("font")
            require(theme is Int && theme in 0..3)
            require(font is String && font in setOf("system", "mono", "custom"))
            val result = mutableMapOf<String, Any>("theme" to theme, "font" to font)
            if (settings.has("weatherCity")) {
                result["weather_city"] = City.read(settings.getJSONObject("weatherCity")).json().toString()
            }
            for (key in switches) {
                if (settings.has(key)) result[key] = settings.get(key) as Boolean
            }
            for ((key, range) in numbers) {
                if (settings.has(key)) {
                    val value = settings.get(key) as Int
                    require(value in range)
                    result[key] = value
                }
            }
            for (key in stringSettings) {
                if (!settings.has(key)) continue
                val limit = if (key in setOf("all_label", "theme_id", "auto_day_id", "auto_night_id", "font_id")) 128 else 512
                result[key] = (settings.get(key) as String).also { require(it.length in 1..limit) }
            }
            if (settings.has("calendars")) {
                val array = settings.getJSONArray("calendars")
                result["calendars"] = (0 until array.length()).map {
                    (array.get(it) as String).also { id -> require(id.length <= 2048 && JSONArray(id).length() == 3) }
                }.toSet()
            }
            entries["note.md"]?.let { result["note.md"] = it.decodeToString(throwOnInvalidSequence = true) }
            val apps = json("apps.json")
            fun readSet(key: String, maxLength: Int): Set<String> {
                if (!apps.has(key)) return emptySet()
                val array = apps.getJSONArray(key)
                return (0 until array.length()).map {
                    (array.get(it) as String).also { value -> require(value.isNotBlank() && value.length <= maxLength) }
                }.toSet()
            }
            val groups = readSet("groups", 80)
            result["groups"] = groups
            val hidden = readSet("hidden", 512)
            result["hidden"] = hidden
            for (key in apps.keys()) {
                when {
                    key == "groups" || key == "hidden" -> Unit
                    key == "pins" -> {
                        val value = apps.get(key) as String
                        val pins = value.split('|').filter(String::isNotEmpty)
                        require(pins.size <= MAX_PINS_RANGE.last && pins.distinct().size == pins.size && pins.all { it.length <= 512 && it !in hidden })
                        result[key] = value
                    }
                    key == "group_order" -> {
                        val value = apps.get(key) as String
                        val order = decodeGroupOrder(value, groups)
                        // Old exports with a pipe in a group name can have an ambiguous order.
                        val validOrder = order.filter { it in groups }.distinct()
                        result[key] = JSONArray(validOrder).toString()
                    }
                    key.startsWith("count:") -> {
                        require(key.length in 7..518)
                        result[key] = (apps.get(key) as Int).also { require(it >= 0) }
                    }
                    key.startsWith("alias:") || key.startsWith("group:") -> {
                        require(key.length <= 518)
                        val value = apps.get(key) as String
                        require(value.isNotBlank() && value.length <= 80)
                        if (key.startsWith("group:")) require(value in groups)
                        result[key] = value
                    }
                    else -> error("Unknown application setting")
                }
            }
            for ((key, filename) in themeFiles) {
                entries[filename]?.let {
                    val custom = CustomTheme.parse(it.decodeToString(throwOnInvalidSequence = true))
                    require(key == "custom_theme" || custom.dark == (key == "auto_dark"))
                    result[key] = custom.json.toString()
                }
            }
            val userThemes = JSONArray()
            entries.filterKeys { it.startsWith("themes/user/") }.toSortedMap().forEach { (_, bytes) ->
                val custom = CustomTheme.parse(bytes.decodeToString(throwOnInvalidSequence = true))
                userThemes.put(custom.json.toString())
            }
            if (userThemes.length() > 0) result["imported_themes"] = userThemes.toString()

            val userFonts = JSONArray()
            fun safeFontId(rawId: String): String =
                rawId.replace(Regex("[^a-zA-Z0-9_-]"), "_").take(64).ifEmpty { "font" }

            if (fontsDir != null) {
                for (ext in listOf("ttf", "otf")) {
                    val entryName = "fonts/custom.$ext"
                    if (result["font"] == "custom" && "font_id" !in result) {
                        val fileName = stagedFonts.remove(entryName)?.name ?: continue
                        userFonts.put(JSONObject().put("id", "custom").put("name", "Custom").put("file", fileName))
                        result["font_id"] = "custom"
                    }
                }
                val fontManifest = entries["fonts/manifest.json"]?.let {
                    JSONArray(it.decodeToString(throwOnInvalidSequence = true))
                }
                if (fontManifest != null) {
                    require(fontManifest.length() <= MAX_BACKUP_FONTS) { "Too many fonts" }
                    for (i in 0 until fontManifest.length()) {
                        val item = fontManifest.getJSONObject(i)
                        val id = safeFontId(item.getString("id"))
                        val name = item.getString("name")
                        val fileName = item.getString("file")
                        require(fileName.startsWith("fonts/user/"))
                        val localName = stagedFonts.remove(fileName)?.name ?: error("Missing font entry")
                        userFonts.put(JSONObject().put("id", id).put("name", name).put("file", localName))
                    }
                } else {
                    stagedFonts.keys.filter { it.startsWith("fonts/user/") }.sorted().forEach { entryName ->
                        val rawId = entryName.removePrefix("fonts/user/").substringBeforeLast('.')
                        val id = safeFontId(rawId)
                        val localName = stagedFonts.remove(entryName)?.name ?: error("Missing font entry")
                        userFonts.put(JSONObject().put("id", id).put("name", id).put("file", localName))
                    }
                }
            } else {
                entries["fonts/custom.ttf"]?.let { bytes ->
                    require(fontExtension(bytes) == "ttf")
                    result["custom_font"] = Base64.encodeToString(bytes, Base64.NO_WRAP)
                }
                entries["fonts/custom.otf"]?.let { bytes ->
                    require(fontExtension(bytes) == "otf")
                    result["custom_font"] = Base64.encodeToString(bytes, Base64.NO_WRAP)
                }
                val fontManifest = entries["fonts/manifest.json"]?.let {
                    JSONArray(it.decodeToString(throwOnInvalidSequence = true))
                }
                if (fontManifest != null) {
                    require(fontManifest.length() <= MAX_BACKUP_FONTS) { "Too many fonts" }
                    for (i in 0 until fontManifest.length()) {
                        val item = fontManifest.getJSONObject(i)
                        val id = item.getString("id")
                        val name = item.getString("name")
                        val fileName = item.getString("file")
                        require(fileName.startsWith("fonts/user/"))
                        val bytes = entries.getValue(fileName)
                        require(fileName.endsWith(".${fontExtension(bytes)}"))
                        userFonts.put(JSONObject().put("id", id).put("name", name)
                            .put("data", Base64.encodeToString(bytes, Base64.NO_WRAP)))
                    }
                } else {
                    entries.filterKeys { it.startsWith("fonts/user/") }.toSortedMap().forEach { (name, bytes) ->
                        require(name.endsWith(".${fontExtension(bytes)}"))
                        val id = name.removePrefix("fonts/user/").substringBeforeLast('.')
                        userFonts.put(JSONObject().put("id", id).put("name", id)
                            .put("data", Base64.encodeToString(bytes, Base64.NO_WRAP)))
                    }
                }
            }
            if (userFonts.length() > 0) result["imported_fonts"] = userFonts.toString()

            require(theme != 3 || "custom_theme" in result || userThemes.length() > 0)
            require(font != "custom" || "custom_font" in result || userFonts.length() > 0)
            stagedFonts.values.forEach { it.delete() }
            return result
        } catch (failure: Throwable) {
            tempFiles.forEach { it.delete() }
            throw failure
        }
    }
}
