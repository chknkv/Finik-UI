package io.github.chknkv.finik.ui.foundation.divider

import androidx.compose.runtime.Composable
import io.github.chknkv.finik.ui.theme.FinikTheme
import io.github.chknkv.finik.ui.theme.config.ColorTokens
import io.github.chknkv.finik.ui.theme.config.SizeTokens
import io.github.chknkv.finik.ui.theme.config.getSize
import io.github.chknkv.finik.ui.theme.config.getThemedColor

/** Creates styles for [FinikDivider] in the current theme. */
object FinikDividerDefaults {

    /**
     * Resolves [ColorTokens.Divider] and [SizeTokens.StrokeWidthThin], then applies divider
     * transforms from the outermost [FinikTheme] to the nearest one.
     *
     * @return A complete divider style ready to use or copy for a single instance.
     */
    @Composable
    fun style(): FinikDividerStyle {
        val defaults = FinikDividerStyle(
            color = ColorTokens.Divider.getThemedColor(),
            thickness = SizeTokens.StrokeWidthThin.getSize(),
        )
        return FinikTheme.components.divider(defaults)
    }
}
