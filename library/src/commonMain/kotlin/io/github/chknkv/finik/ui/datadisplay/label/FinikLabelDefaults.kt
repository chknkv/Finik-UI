package io.github.chknkv.finik.ui.datadisplay.label

import androidx.compose.foundation.shape.CircleShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.dp
import io.github.chknkv.finik.ui.theme.FinikTheme
import io.github.chknkv.finik.ui.theme.config.ColorTokens
import io.github.chknkv.finik.ui.theme.config.SizeTokens
import io.github.chknkv.finik.ui.theme.config.TextStyles
import io.github.chknkv.finik.ui.theme.config.getSize
import io.github.chknkv.finik.ui.theme.config.getTextStyle
import io.github.chknkv.finik.ui.theme.config.getThemedColor

/** Creates label styles from the active theme and the component's own dimensions. */
object FinikLabelDefaults {

    /**
     * Resolves the defaults for [tone] and applies component overrides from the outermost
     * [FinikTheme] to the nearest one. Copy the result to customize an individual label.
     *
     * @param tone Selects the base color roles for the label. Pass [FinikLabelConfig.tone]
     * to match the label's configuration.
     * @return The complete style for this tone in the current composition.
     */
    @Composable
    fun style(tone: FinikLabelConfig.Tone): FinikLabelStyle {
        val colors = colors(tone)
        val indicator = colors.indicator.getThemedColor()
        val defaults = FinikLabelStyle(
            backgroundColor = colors.fill.getThemedColor(),
            outlineColor = indicator,
            dotColor = indicator,
            textColor = colors.foreground.getThemedColor(),
            textStyle = TextStyles.StatusLabel.getTextStyle(),
            shape = CircleShape,
            horizontalPadding = SizeTokens.Spacing9.getSize(),
            verticalPadding = SizeTokens.Spacing3.getSize(),
            outlineWidth = SizeTokens.StrokeWidthThin.getSize(),
            dotSize = 5.dp,
            dotOnlySize = 8.dp,
            dotGap = SizeTokens.Spacing5.getSize(),
            counterMinWidth = 18.dp,
        )
        return FinikTheme.components.label(defaults)
    }

    /**
     * Color roles shared by the variants of a single tone.
     *
     * @property indicator Default color token for the dot and outline.
     * @property fill Background token for tinted labels.
     * @property foreground Text token for both variants.
     */
    private class Colors(
        val indicator: ColorTokens,
        val fill: ColorTokens,
        val foreground: ColorTokens,
    )

    private val accent = Colors(
        indicator = ColorTokens.Accent,
        fill = ColorTokens.AccentTint,
        foreground = ColorTokens.AccentForeground,
    )
    private val warning = Colors(
        indicator = ColorTokens.Warning,
        fill = ColorTokens.WarningTint,
        foreground = ColorTokens.WarningForeground,
    )
    private val danger = Colors(
        indicator = ColorTokens.Danger,
        fill = ColorTokens.DangerTint,
        foreground = ColorTokens.DangerForeground,
    )
    private val neutral = Colors(
        indicator = ColorTokens.Divider,
        fill = ColorTokens.NeutralTint,
        foreground = ColorTokens.TextSecondary,
    )

    /**
     * Selects the color roles to resolve against the active theme.
     *
     * @param tone Semantic tone requested by the label.
     */
    private fun colors(tone: FinikLabelConfig.Tone): Colors = when (tone) {
        FinikLabelConfig.Tone.ACCENT -> accent
        FinikLabelConfig.Tone.WARNING -> warning
        FinikLabelConfig.Tone.DANGER -> danger
        FinikLabelConfig.Tone.NEUTRAL -> neutral
    }
}
