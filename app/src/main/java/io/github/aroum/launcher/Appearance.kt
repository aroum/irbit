package io.github.aroum.launcher

import android.content.Context
import android.graphics.Color
import android.graphics.Typeface
import org.json.JSONArray
import org.json.JSONObject
import org.json.JSONTokener
import java.io.File
import java.util.Locale

internal class CustomTheme private constructor(val json: JSONObject) {
    val id = json.getString("id")
    val name = json.getString("name")
    val dark = json.getString("variant") == "dark"
    val storageKey get() = "$id:${if (dark) "dark" else "light"}"
    private val colorsJson = json.getJSONObject("colors")
    private val colorCache = HashMap<String, Int>(12)

    fun color(role: String): Int = colorCache.getOrPut(role) {
        Color.parseColor(colorsJson.getString(role))
    }

    companion object {
        private val roles = listOf("background", "surface", "text", "secondaryText", "accent",
            "error", "selection", "divider", "link", "checkbox")
        private val hex = Regex("#[0-9a-fA-F]{6}")
        private val idPattern = Regex("[a-z0-9][a-z0-9_-]{0,63}")

        fun parse(text: String): CustomTheme = validateObject(JSONObject(text))

        fun parseAll(text: String): List<CustomTheme> {
            val parsed = JSONTokener(text).nextValue()
            if (parsed is JSONArray) {
                require(parsed.length() in 1..16)
                return (0 until parsed.length()).map { validateObject(parsed.getJSONObject(it)) }
            }
            val json = parsed as? JSONObject ?: error("Invalid theme JSON")
            if (json.has("light") || json.has("dark")) {
                require(json.get("schemaVersion") == 1)
                val baseId = (json.opt("id") as? String)?.takeIf { idPattern.matches(it) } ?: "custom"
                val baseName = (json.opt("name") as? String)?.trim()?.takeIf { it.isNotEmpty() && it.length <= 80 } ?: baseId
                val list = mutableListOf<CustomTheme>()
                for (variant in listOf("light", "dark")) {
                    if (!json.has(variant)) continue
                    val node = json.getJSONObject(variant)
                    val entry = if (node.has("colors")) {
                        JSONObject(node.toString()).apply {
                            if (!has("schemaVersion")) put("schemaVersion", 1)
                            if (!has("id")) put("id", "${baseId.take(57)}-$variant")
                            if (!has("name")) put("name", baseName)
                            put("variant", variant)
                        }
                    } else {
                        JSONObject()
                            .put("schemaVersion", 1)
                            .put("id", "${baseId.take(57)}-$variant")
                            .put("name", baseName)
                            .put("variant", variant)
                            .put("colors", node)
                    }
                    list += validateObject(entry)
                }
                require(list.isNotEmpty())
                return list
            }
            return listOf(validateObject(json))
        }

        private fun validateObject(json: JSONObject): CustomTheme {
            require(json.get("schemaVersion") == 1)
            val id = json.get("id")
            require(id is String && idPattern.matches(id))
            require(json.get("name") is String && json.getString("name").isNotBlank() && json.getString("name").length <= 80)
            val variant = json.get("variant")
            require(variant == "light" || variant == "dark")
            val colors = json.getJSONObject("colors")
            require(roles.all(colors::has))
            require(colors.keys().asSequence().all { colors.get(it).let { value -> value is String && hex.matches(value) } })
            return CustomTheme(json)
        }

        fun builtIn(dark: Boolean): CustomTheme {
            val values = if (dark) {
                listOf("#282828", "#3c3836", "#ebdbb2", "#a89984", "#83a598", "#fb4934",
                    "#504945", "#504945", "#83a598", "#b8bb26")
            } else {
                listOf("#fbf1c7", "#ebdbb2", "#3c3836", "#7c6f64", "#076678", "#9d0006",
                    "#d5c4a1", "#d5c4a1", "#076678", "#79740e")
            }
            val variant = if (dark) "dark" else "light"
            return CustomTheme(JSONObject().put("schemaVersion", 1).put("id", "gruvbox-$variant")
                .put("name", "Gruvbox ${if (dark) "Dark" else "Light"}").put("variant", variant)
                .put("colors", JSONObject(roles.zip(values).toMap())))
        }

        fun materialYou(context: Context, dark: Boolean): CustomTheme {
            fun hex(resId: Int): String = String.format(Locale.ROOT, "#%06X", context.getColor(resId) and 0xFFFFFF)
            val values = if (dark) {
                listOf(
                    hex(android.R.color.system_neutral1_900),
                    hex(android.R.color.system_neutral1_800),
                    hex(android.R.color.system_neutral1_100),
                    hex(android.R.color.system_neutral2_200),
                    hex(android.R.color.system_accent1_200),
                    "#F2B8B5",
                    hex(android.R.color.system_accent2_700),
                    hex(android.R.color.system_neutral2_700),
                    hex(android.R.color.system_accent1_200),
                    hex(android.R.color.system_accent3_200),
                )
            } else {
                listOf(
                    hex(android.R.color.system_neutral1_50),
                    hex(android.R.color.system_neutral1_100),
                    hex(android.R.color.system_neutral1_900),
                    hex(android.R.color.system_neutral2_700),
                    hex(android.R.color.system_accent1_600),
                    "#B3261E",
                    hex(android.R.color.system_accent2_100),
                    hex(android.R.color.system_neutral2_200),
                    hex(android.R.color.system_accent1_600),
                    hex(android.R.color.system_accent3_600),
                )
            }
            val variant = if (dark) "dark" else "light"
            return CustomTheme(JSONObject().put("schemaVersion", 1).put("id", "material-you-$variant")
                .put("name", "Material You").put("variant", variant)
                .put("colors", JSONObject(roles.zip(values).toMap())))
        }
    }
}

internal fun fontName(bytes: ByteArray): String? = runCatching {
    if (bytes.size < 12) return null
    fun u16(at: Int) = ((bytes[at].toInt() and 0xFF) shl 8) or (bytes[at + 1].toInt() and 0xFF)
    fun u32(at: Int) = ((bytes[at].toInt() and 0xFF) shl 24) or
        ((bytes[at + 1].toInt() and 0xFF) shl 16) or
        ((bytes[at + 2].toInt() and 0xFF) shl 8) or
        (bytes[at + 3].toInt() and 0xFF)
    val tables = u16(4)
    if (12 + tables * 16 > bytes.size) return null
    var nameOffset = -1
    var nameLength = 0
    for (i in 0 until tables) {
        val rec = 12 + i * 16
        if (bytes[rec] == 'n'.code.toByte() && bytes[rec + 1] == 'a'.code.toByte() &&
            bytes[rec + 2] == 'm'.code.toByte() && bytes[rec + 3] == 'e'.code.toByte()
        ) {
            nameOffset = u32(rec + 8)
            nameLength = u32(rec + 12)
            break
        }
    }
    if (nameOffset < 0 || nameOffset + 6 > bytes.size || nameOffset + nameLength > bytes.size) return null
    val count = u16(nameOffset + 2)
    val storageOffset = nameOffset + u16(nameOffset + 4)
    if (nameOffset + 6 + count * 12 > bytes.size) return null
    var bestScore = -1
    var best: String? = null
    for (i in 0 until count) {
        val rec = nameOffset + 6 + i * 12
        val platform = u16(rec)
        val nameId = u16(rec + 6)
        val len = u16(rec + 8)
        val strOff = storageOffset + u16(rec + 10)
        if ((nameId != 1 && nameId != 4) || len <= 0 || strOff < storageOffset || strOff + len > bytes.size) continue
        val charset = if (platform == 3 || platform == 0) Charsets.UTF_16BE else Charsets.ISO_8859_1
        val value = String(bytes, strOff, len, charset).trim().takeIf { it.isNotEmpty() && it.length <= 80 } ?: continue
        val score = (if (nameId == 4) 10 else 5) + (if (platform == 3) 4 else if (platform == 0) 2 else 0)
        if (score > bestScore) {
            bestScore = score
            best = value
        }
    }
    best
}.getOrNull()

internal fun fontExtension(bytes: ByteArray): String {
    require(bytes.size >= 12)
    return when (bytes.take(4)) {
        listOf<Byte>(0, 1, 0, 0) -> "ttf"
        listOf<Byte>(79, 84, 84, 79) -> "otf"
        else -> error("Unsupported font")
    }
}

internal fun loadFontFile(file: File): Typeface =
    Typeface.Builder(file).build() ?: error("Invalid font")

internal fun loadFont(directory: File, bytes: ByteArray): Typeface {
    val file = File.createTempFile("font-", ".${fontExtension(bytes)}", directory)
    return try {
        file.writeBytes(bytes)
        loadFontFile(file)
    } finally {
        file.delete()
    }
}
