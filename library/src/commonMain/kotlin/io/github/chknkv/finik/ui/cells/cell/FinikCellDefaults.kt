package io.github.chknkv.finik.ui.cells.cell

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

/** Creates styles for standalone and grouped [FinikCell] rows. */
object FinikCellDefaults {

    /**
     * Resolves shared tokens and cell geometry, then applies the cell transforms from the
     * outermost [FinikTheme] to the nearest one.
     *
     * @return A complete style ready to use or copy for a single row.
     */
    @Composable
    fun style(): FinikCellStyle {
        val secondary = ColorTokens.TextSecondary.getThemedColor()
        val defaults = FinikCellStyle(
            titleColor = ColorTokens.TextPrimary.getThemedColor(),
            titleTextStyle = TextStyles.TitleSmall.getTextStyle(),
            subtitleColor = secondary,
            subtitleTextStyle = TextStyles.BodySmall.getTextStyle(),
            minTouchSize = 48.dp,
            horizontalPadding = SizeTokens.Spacing12.getSize(),
            verticalPadding = SizeTokens.Spacing10.getSize(),
            slotGap = SizeTokens.Spacing9.getSize(),
            textGap = SizeTokens.Spacing3.getSize(),
            iconEndPadding = SizeTokens.Spacing2.getSize(),
            iconBackgroundColor = ColorTokens.NeutralTint.getThemedColor(),
            iconShape = RoundedCornerShape(10.dp),
            iconBadgeSize = 34.dp,
            iconTint = secondary,
            iconSize = 19.dp,
            chevronColor = secondary,
            chevronSize = 18.dp,
            dividerColor = ColorTokens.Divider.getThemedColor(),
            dividerThickness = SizeTokens.StrokeWidthThin.getSize(),
            focusRingColor = ColorTokens.Accent.getThemedColor(),
            focusRingWidth = 2.dp,
            focusRingInset = 4.dp,
            focusRingRadius = 10.dp,
        )
        return FinikTheme.components.cell(defaults)
    }
}
