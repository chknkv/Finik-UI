package io.github.chknkv.finik.ui.loading.loader

import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.dp
import io.github.chknkv.finik.ui.theme.FinikTheme
import io.github.chknkv.finik.ui.theme.config.ColorTokens
import io.github.chknkv.finik.ui.theme.config.SizeTokens
import io.github.chknkv.finik.ui.theme.config.TextStyles
import io.github.chknkv.finik.ui.theme.config.getSize
import io.github.chknkv.finik.ui.theme.config.getTextStyle
import io.github.chknkv.finik.ui.theme.config.getThemedColor

/** Creates loader styles from the active theme and the component's own dimensions. */
object FinikLoaderDefaults {

    /**
     * Resolves the ring and caption appearance, then applies loader overrides from the outermost
     * [FinikTheme] to the nearest one.
     *
     * @param size Ring size to match [FinikLoaderConfig.size]. Defaults to the medium size.
     * @return The complete style for the selected size in the current composition.
     */
    @Composable
    fun style(size: FinikLoaderConfig.Size = FinikLoaderConfig.Size.MEDIUM): FinikLoaderStyle {
        val diameter = when (size) {
            FinikLoaderConfig.Size.SMALL -> 16.dp
            FinikLoaderConfig.Size.MEDIUM -> 24.dp
            FinikLoaderConfig.Size.LARGE -> 36.dp
        }
        val defaults = FinikLoaderStyle(
            indicatorColor = ColorTokens.Accent.getThemedColor(),
            trackColor = ColorTokens.Divider.getThemedColor(),
            diameter = diameter,
            strokeWidth = if (size == FinikLoaderConfig.Size.SMALL) 2.dp else 3.dp,
            textColor = ColorTokens.TextSecondary.getThemedColor(),
            textStyle = TextStyles.LabelSmall.getTextStyle(),
            textGap = SizeTokens.Spacing8.getSize(),
        )
        return FinikTheme.components.loader(defaults)
    }
}
