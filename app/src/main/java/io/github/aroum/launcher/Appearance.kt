package io.github.aroum.launcher

import android.content.Context
import android.graphics.Color
import android.graphics.Typeface
import io.github.aroum.android.common.SfntFonts
import io.github.aroum.android.common.ThemeColors
import io.github.aroum.android.common.ThemeJson
import org.json.JSONObject
import java.io.File
import java.util.Locale

internal class CustomTheme private constructor(val json: JSONObject, val dark: Boolean) {
    private val mode = if (dark) "dark" else "light"
    val name = json.getString("name")
    private val colors = json.getJSONObject(mode)
    val id: String = java.util.UUID.nameUUIDFromBytes(
        (listOf(mode, name) + ThemeColors.ANSI_SLOTS.map(colors::getString)).joinToString("\u0000").toByteArray(),
    ).toString()
    val storageKey get() = "$id:$mode"
    private val colorCache = HashMap<String, Int>(10)

    fun color(role: String): Int = colorCache.getOrPut(role) {
        Color.parseColor(colors.getString(roleSlots.getValue(role)))
    }

    companion object {
        private val roleSlots = mapOf(
            "background" to "black",
            "surface" to "bright_black",
            "text" to "bright_white",
            "secondaryText" to "white",
            "accent" to "bright_blue",
            "error" to "bright_red",
            "selection" to "yellow",
            "divider" to "magenta",
            "link" to "bright_blue",
            "checkbox" to "bright_green",
        )
        private val darkColors = listOf(
            "#282828", "#cc241d", "#98971a", "#504945", "#458588", "#504945", "#689d6a", "#a89984",
            "#3c3836", "#fb4934", "#b8bb26", "#fabd2f", "#83a598", "#d3869b", "#8ec07c", "#ebdbb2",
        )
        private val lightColors = listOf(
            "#fbf1c7", "#cc241d", "#98971a", "#d5c4a1", "#458588", "#d5c4a1", "#689d6a", "#7c6f64",
            "#ebdbb2", "#9d0006", "#79740e", "#b57614", "#076678", "#8f3f71", "#427b58", "#3c3836",
        )

        fun parse(text: String): CustomTheme = parseAll(text).single()

        fun parseAll(text: String, fallbackName: String = "Custom theme"): List<CustomTheme> {
            val source = ThemeJson.parseAnsi(text.trimStart('\uFEFF'))
            val declared = source.opt("name")
            require(declared == null || declared is String)
            val name = (declared as? String)?.trim()?.takeIf { it.isNotEmpty() }
                ?: fallbackName.trim().take(80).ifEmpty { "Custom theme" }
            require(name.length <= 80)
            return ThemeJson.readVariants(source).map { variant ->
                val palette = source.getJSONObject(variant.key())
                val canonical = JSONObject(ThemeColors.normalizeAnsi(palette.length(), palette::opt))
                fromColors(name, variant == ThemeJson.Variant.DARK, canonical)
            }
        }

        private fun fromColors(name: String, dark: Boolean, colors: JSONObject): CustomTheme =
            CustomTheme(JSONObject().put("name", name).put(if (dark) "dark" else "light", colors), dark)

        private fun defaultColors(dark: Boolean) =
            JSONObject(ThemeColors.ANSI_SLOTS.zip(if (dark) darkColors else lightColors).toMap())

        fun builtIn(dark: Boolean): CustomTheme = fromColors("Gruvbox", dark, defaultColors(dark))

        fun exportPair(dark: CustomTheme, light: CustomTheme): JSONObject =
            JSONObject().put("name", if (dark.name == light.name) dark.name else "Irbit")
                .put("dark", dark.colors).put("light", light.colors)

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
            val colors = defaultColors(dark)
            roleSlots.values.zip(values).forEach { (slot, value) -> colors.put(slot, value) }
            return fromColors("Material You", dark, colors)
        }
    }
}

internal fun loadFontFile(file: File): Typeface =
    Typeface.Builder(file).build() ?: error("Invalid font")


internal fun fontExtension(bytes: ByteArray): String =
    SfntFonts.detect(bytes)?.takeIf { it in SfntFonts.STANDARD_FORMATS }?.extension()
        ?: error("Unsupported font")

internal fun fontDisplayName(read: (SfntFonts.NameReader) -> Unit): String? = runCatching {
    var bestScore = -1
    var best: String? = null
    read { record ->
        if (record.id() != 1 && record.id() != 4) return@read
        val value = record.decodeStandard()?.trim()?.takeIf { it.length in 1..80 } ?: return@read
        val score = (if (record.id() == 4) 10 else 5) +
            (if (record.platform() == 3) 4 else if (record.platform() == 0) 2 else 0)
        if (score > bestScore) {
            best = value
            bestScore = score
        }
    }
    best
}.getOrNull()
