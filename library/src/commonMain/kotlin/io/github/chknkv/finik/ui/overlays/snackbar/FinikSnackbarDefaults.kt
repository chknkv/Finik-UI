package io.github.chknkv.finik.ui.overlays.snackbar

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.dp
import io.github.chknkv.finik.ui.foundation.icon.FinikIconDefaults
import io.github.chknkv.finik.ui.foundation.surface.FinikSurfaceDefaults
import io.github.chknkv.finik.ui.theme.FinikTheme
import io.github.chknkv.finik.ui.theme.config.ColorTokens
import io.github.chknkv.finik.ui.theme.config.SizeTokens
import io.github.chknkv.finik.ui.theme.config.TextStyles
import io.github.chknkv.finik.ui.theme.config.getSize
import io.github.chknkv.finik.ui.theme.config.getTextStyle
import io.github.chknkv.finik.ui.theme.config.getThemedColor

/** Creates snackbar styles from the current theme. */
object FinikSnackbarDefaults {

    /**
     * Resolves the inverse surface, text, icon and controls before applying snackbar transforms.
     *
     * @return A complete style ready to use or copy for one message.
     */
    @Composable
    fun style(): FinikSnackbarStyle {
        val primary = ColorTokens.TextPrimaryInverse.getThemedColor()
        val defaults = FinikSnackbarStyle(
            surfaceStyle = FinikSurfaceDefaults.style().copy(
                backgroundColor = ColorTokens.SurfaceInverse.getThemedColor(),
                shape = RoundedCornerShape(14.dp),
                horizontalPadding = SizeTokens.Spacing16.getSize(),
                verticalPadding = SizeTokens.Spacing0.getSize(),
            ),
            iconStyle = FinikIconDefaults.style().copy(tint = primary),
            titleStyle = TextStyles.BodyCompact.getTextStyle().copy(color = primary),
            subtitleStyle = TextStyles.Supporting.getTextStyle().copy(
                color = ColorTokens.TextSecondaryInverse.getThemedColor(),
            ),
            actionStyle = TextStyles.ButtonSmall.getTextStyle().copy(color = primary),
            closeColor = primary,
            closeSize = 14.dp,
            closeStrokeWidth = 2.dp,
            controlSize = 48.dp,
            contentGap = SizeTokens.Spacing12.getSize(),
            textGap = SizeTokens.Spacing2.getSize(),
            textPadding = SizeTokens.Spacing12.getSize(),
            minMessageWidth = 144.dp,
        )
        return FinikTheme.components.snackbar(defaults)
    }
}
