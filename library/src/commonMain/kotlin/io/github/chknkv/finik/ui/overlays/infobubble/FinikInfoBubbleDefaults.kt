package io.github.chknkv.finik.ui.overlays.infobubble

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

/** Builds the appearance and placement metrics for [FinikInfoBubble]. */
object FinikInfoBubbleDefaults {

    /**
     * Resolves the current theme's tokens and applies inherited bubble customizations.
     *
     * @return The complete style to use directly or copy for an individual bubble.
     */
    @Composable
    fun style(): FinikInfoBubbleStyle {
        val defaults = FinikInfoBubbleStyle(
            backgroundColor = ColorTokens.SurfaceInverse.getThemedColor(),
            titleColor = ColorTokens.TextPrimaryInverse.getThemedColor(),
            subtitleColor = ColorTokens.TextSecondaryInverse.getThemedColor(),
            titleStyle = TextStyles.BodyCompact.getTextStyle(),
            subtitleStyle = TextStyles.Supporting.getTextStyle(),
            shape = RoundedCornerShape(20.dp),
            minWidth = 64.dp,
            maxWidth = 280.dp,
            horizontalPadding = SizeTokens.Spacing16.getSize(),
            verticalPadding = SizeTokens.Spacing12.getSize(),
            textGap = SizeTokens.Spacing2.getSize(),
            tailGap = SizeTokens.Spacing4.getSize(),
            largeDotSize = 8.dp,
            dotGap = SizeTokens.Spacing3.getSize(),
            smallDotSize = 4.dp,
            anchorGap = SizeTokens.Spacing4.getSize(),
            tailInset = 24.dp,
            screenMargin = SizeTokens.Spacing16.getSize(),
        )
        return FinikTheme.components.infoBubble(defaults)
    }
}
