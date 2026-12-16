package io.github.chknkv.finik.ui.foundation.surface

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.dp
import io.github.chknkv.finik.ui.theme.FinikTheme
import io.github.chknkv.finik.ui.theme.config.ColorTokens
import io.github.chknkv.finik.ui.theme.config.SizeTokens
import io.github.chknkv.finik.ui.theme.config.getSize
import io.github.chknkv.finik.ui.theme.config.getThemedColor

/** Creates styles for [FinikSurface] in the current theme. */
object FinikSurfaceDefaults {

    /**
     * Resolves surface tokens and applies transforms from the outermost [FinikTheme]
     * to the nearest one.
     *
     * @return A complete surface style ready to use or copy for one instance.
     */
    @Composable
    fun style(): FinikSurfaceStyle {
        val defaults = FinikSurfaceStyle(
            backgroundColor = ColorTokens.Surface.getThemedColor(),
            outlineColor = ColorTokens.Divider.getThemedColor(),
            outlineWidth = SizeTokens.StrokeWidthThin.getSize(),
            shape = RoundedCornerShape(22.dp),
            horizontalPadding = SizeTokens.Spacing16.getSize(),
            verticalPadding = SizeTokens.Spacing16.getSize(),
        )
        return FinikTheme.components.surface(defaults)
    }
}
