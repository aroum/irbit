package io.github.aroum.launcher

import android.content.Context
import io.github.aroum.android.common.ThemeColors
import android.content.res.ColorStateList
import android.graphics.Color
import android.graphics.drawable.GradientDrawable
import android.graphics.drawable.RippleDrawable
import android.view.ContextThemeWrapper
import androidx.core.graphics.ColorUtils

internal class MaterialPalette(private val source: CustomTheme) {
    val surface = source.color("background")
    val surfaceContainer = source.color("surface")
    val surfaceBar = if (surfaceContainer != surface) surfaceContainer
        else ColorUtils.blendARGB(surface, source.color("text"), 0.08f)
    val onSurface = source.color("text")
    val onSurfaceVariant = readable(source.color("secondaryText"), surfaceContainer)
    val primary = readable(source.color("accent"), surfaceContainer)
    val onPrimary = readable(surfaceContainer, primary)
    val secondaryContainer = source.color("selection")
    val onSecondaryContainer = readable(onSurface, secondaryContainer)
    val outlineVariant = source.color("divider")
    val error = source.color("error")

    private var cachedContext: Context? = null
    private var cachedDialogContext: Context? = null

    fun context(context: Context): Context = cachedContext ?: ContextThemeWrapper(
        context,
        if (source.dark) R.style.LauncherThemeDark else R.style.LauncherThemeLight,
    ).also { cachedContext = it }

    fun dialogContext(context: Context): Context = cachedDialogContext ?: ContextThemeWrapper(
        context,
        if (ColorUtils.calculateContrast(Color.WHITE, surfaceContainer) >= ColorUtils.calculateContrast(Color.BLACK, surfaceContainer)) R.style.LauncherThemeDark
        else R.style.LauncherThemeLight,
    ).also { cachedDialogContext = it }

    fun selectionTint() = ColorStateList(
        arrayOf(intArrayOf(android.R.attr.state_checked), intArrayOf()),
        intArrayOf(primary, onSurfaceVariant),
    )

    fun shape(color: Int, radius: Float) = GradientDrawable().apply {
        setColor(color)
        cornerRadius = radius
    }

    fun ripple(color: Int, radius: Float) = RippleDrawable(
        ColorStateList.valueOf(ColorUtils.setAlphaComponent(onSurface, 28)),
        shape(color, radius),
        shape(Color.WHITE, radius),
    )

    fun settingsSegment(first: Boolean, last: Boolean, outer: Float, inner: Float): RippleDrawable {
        val top = if (first) outer else inner
        val bottom = if (last) outer else inner
        val segment = GradientDrawable().apply {
            setColor(surfaceContainer)
            cornerRadii = floatArrayOf(top, top, top, top, bottom, bottom, bottom, bottom)
        }
        return RippleDrawable(ColorStateList.valueOf(ColorUtils.setAlphaComponent(onSurface, 28)), segment, null)
    }

    private fun readable(foreground: Int, background: Int): Int {
        if (ColorUtils.calculateContrast(foreground, background) >= 4.5) return foreground
        return ThemeColors.mostContrasting(
            { ColorUtils.calculateContrast(it, background) },
            onSurface, surface, surfaceContainer, source.color("secondaryText"), source.color("accent"),
        )
    }
}
