package io.github.chknkv.finik.ui.theme.config

import androidx.compose.runtime.Composable
import androidx.compose.runtime.ReadOnlyComposable
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import io.github.chknkv.finik.ui.theme.FinikTheme

/**
 * Maps [ComponentSizeTokens] to values in `dp` for both light and dark themes.
 *
 * Include every token because [getSize] requires a corresponding entry. Switching themes
 * leaves the size scale unchanged.
 */
fun sizeTokensMap(): Map<ComponentSizeTokens, Dp> = mapOf(
    // Screen layout
    ComponentSizeTokens.ScreenPaddingHorizontal to 16.dp,
    ComponentSizeTokens.ScreenSectionGap to 14.dp,
    ComponentSizeTokens.ScreenControlContentGap to 16.dp,

    // Spacing
    ComponentSizeTokens.Spacing0 to 0.dp,
    ComponentSizeTokens.Spacing1 to 1.dp,
    ComponentSizeTokens.Spacing2 to 2.dp,
    ComponentSizeTokens.Spacing3 to 3.dp,
    ComponentSizeTokens.Spacing4 to 4.dp,
    ComponentSizeTokens.Spacing5 to 5.dp,
    ComponentSizeTokens.Spacing6 to 6.dp,
    ComponentSizeTokens.Spacing7 to 7.dp,
    ComponentSizeTokens.Spacing8 to 8.dp,
    ComponentSizeTokens.Spacing9 to 9.dp,
    ComponentSizeTokens.Spacing10 to 10.dp,
    ComponentSizeTokens.Spacing11 to 11.dp,
    ComponentSizeTokens.Spacing12 to 12.dp,
    ComponentSizeTokens.Spacing13 to 13.dp,
    ComponentSizeTokens.Spacing14 to 14.dp,
    ComponentSizeTokens.Spacing15 to 15.dp,
    ComponentSizeTokens.Spacing16 to 16.dp,
    ComponentSizeTokens.Spacing17 to 17.dp,
    ComponentSizeTokens.Spacing18 to 18.dp,
    ComponentSizeTokens.Spacing19 to 19.dp,
    ComponentSizeTokens.Spacing20 to 20.dp,
    ComponentSizeTokens.Spacing21 to 21.dp,
    ComponentSizeTokens.Spacing22 to 22.dp,
    ComponentSizeTokens.Spacing23 to 23.dp,
    ComponentSizeTokens.Spacing24 to 24.dp,

    // Strokes
    ComponentSizeTokens.StrokeWidthThin to 1.dp,

    // FinikLabel
    ComponentSizeTokens.FinikLabelDotSize to 5.dp,
    ComponentSizeTokens.FinikLabelDotOnlySize to 8.dp,
    ComponentSizeTokens.FinikLabelCounterMinWidth to 18.dp,
)

/**
 * Returns this token's size. This is the primary way to resolve a `Dp` value in UI code.
 *
 * ```kotlin
 * import androidx.compose.foundation.layout.Column
 * import androidx.compose.foundation.layout.padding
 * import androidx.compose.runtime.Composable
 * import androidx.compose.ui.Modifier
 * import io.github.chknkv.finik.ui.theme.config.ComponentSizeTokens
 * import io.github.chknkv.finik.ui.theme.config.getSize
 *
 * @Composable
 * fun ScreenContent(content: @Composable () -> Unit) {
 *     Column(modifier = Modifier.padding(horizontal = ComponentSizeTokens.ScreenPaddingHorizontal.getSize())) {
 *         content()
 *     }
 * }
 * ```
 */
@Composable
@ReadOnlyComposable
fun ComponentSizeTokens.getSize(): Dp = FinikTheme.componentSizeTokens.getValue(this)
