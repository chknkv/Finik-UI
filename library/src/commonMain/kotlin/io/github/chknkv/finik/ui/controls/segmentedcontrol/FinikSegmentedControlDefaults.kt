package io.github.chknkv.finik.ui.controls.segmentedcontrol

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.dp
import io.github.chknkv.finik.ui.theme.FinikTheme
import io.github.chknkv.finik.ui.theme.config.ColorTokens
import io.github.chknkv.finik.ui.theme.config.SizeTokens
import io.github.chknkv.finik.ui.theme.config.TextStyles
import io.github.chknkv.finik.ui.theme.config.getSize
import io.github.chknkv.finik.ui.theme.config.getTextStyle
import io.github.chknkv.finik.ui.theme.config.getThemedColor

/** Creates styles for [FinikSegmentedControl] from the active theme. */
object FinikSegmentedControlDefaults {

    /**
     * Resolves shared tokens and component geometry, then applies component transforms
     * from the outermost [FinikTheme] to the nearest one.
     *
     * @return The complete style to use directly or copy for a single control.
     */
    @Composable
    fun style(): FinikSegmentedControlStyle {
        val defaults = FinikSegmentedControlStyle(
            labelColor = ColorTokens.TextSecondary.getThemedColor(),
            labelTextStyle = TextStyles.Label.getTextStyle(),
            labelGap = SizeTokens.Spacing7.getSize(),
            outlineColor = ColorTokens.Divider.getThemedColor(),
            outlineWidth = SizeTokens.StrokeWidthThin.getSize(),
            shape = RoundedCornerShape(10.dp),
            minHeight = 36.dp,
            segmentInset = SizeTokens.Spacing0.getSize(),
            segmentShape = RoundedCornerShape(9.dp),
            segmentHorizontalPadding = SizeTokens.Spacing8.getSize(),
            segmentVerticalPadding = SizeTokens.Spacing7.getSize(),
            segmentTextStyle = TextStyles.Label.getTextStyle(),
            textColor = ColorTokens.TextPrimary.getThemedColor(),
            selectedTextColor = ColorTokens.AccentForeground.getThemedColor(),
            selectedBackgroundColor = ColorTokens.AccentTint.getThemedColor(),
        )
        return FinikTheme.components.segmentedControl(defaults)
    }
}
