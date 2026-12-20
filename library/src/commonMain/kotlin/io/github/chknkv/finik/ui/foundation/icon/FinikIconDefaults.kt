package io.github.chknkv.finik.ui.foundation.icon

import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.unit.dp
import io.github.chknkv.finik.ui.foundation.icon.FinikIconConfig.BackgroundShape
import io.github.chknkv.finik.ui.foundation.icon.FinikIconConfig.Size
import io.github.chknkv.finik.ui.foundation.icon.FinikIconConfig.Tone
import io.github.chknkv.finik.ui.theme.FinikTheme
import io.github.chknkv.finik.ui.theme.config.ColorTokens
import io.github.chknkv.finik.ui.theme.config.getThemedColor

/** Creates icon styles from the active theme and the component's own dimensions. */
object FinikIconDefaults {

    /**
     * Resolves presets and applies icon transforms from the outermost [FinikTheme] to the
     * nearest one. Pass the matching choices from [FinikIconConfig] before copying a style.
     *
     * @param size Image and background dimensions. Defaults to [Size.MEDIUM].
     * @param tone Image and background colors. Defaults to [Tone.PRIMARY].
     * @param backgroundShape Fill geometry. Defaults to [BackgroundShape.CIRCLE].
     * @return A complete style ready to use or copy for a single icon.
     */
    @Composable
    fun style(
        size: Size = Size.MEDIUM,
        tone: Tone = Tone.PRIMARY,
        backgroundShape: BackgroundShape = BackgroundShape.CIRCLE,
    ): FinikIconStyle {
        val [iconSize, backgroundSize] = when (size) {
            Size.EXTRA_SMALL -> 16.dp to 24.dp
            Size.SMALL -> 20.dp to 32.dp
            Size.MEDIUM -> 24.dp to 40.dp
            Size.LARGE -> 32.dp to 48.dp
            Size.EXTRA_LARGE -> 40.dp to 64.dp
        }
        val tint = when (tone) {
            Tone.PRIMARY -> ColorTokens.TextPrimary.getThemedColor()
            Tone.SECONDARY -> ColorTokens.TextSecondary.getThemedColor()
            Tone.ACCENT -> ColorTokens.AccentForeground.getThemedColor()
            Tone.WARNING -> ColorTokens.WarningForeground.getThemedColor()
            Tone.DANGER -> ColorTokens.DangerForeground.getThemedColor()
            Tone.SUCCESS -> ColorTokens.SuccessForeground.getThemedColor()
            Tone.ORIGINAL -> Color.Unspecified
        }
        val background = when (tone) {
            Tone.PRIMARY, Tone.SECONDARY, Tone.ORIGINAL -> ColorTokens.NeutralTint
            Tone.ACCENT -> ColorTokens.AccentTint
            Tone.WARNING -> ColorTokens.WarningTint
            Tone.DANGER -> ColorTokens.DangerTint
            Tone.SUCCESS -> ColorTokens.SuccessTint
        }
        val defaults = FinikIconStyle(
            iconSize = iconSize,
            tint = tint,
            backgroundSize = backgroundSize,
            backgroundColor = background.getThemedColor(),
            backgroundShape = when (backgroundShape) {
                BackgroundShape.CIRCLE -> CircleShape
                BackgroundShape.ROUNDED_SQUARE -> RoundedCornerShape(percent = 25)
                BackgroundShape.SQUARE -> RectangleShape
            },
        )
        return FinikTheme.components.icon(defaults)
    }
}
