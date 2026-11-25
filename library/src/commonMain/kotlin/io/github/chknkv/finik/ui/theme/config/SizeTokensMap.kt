package io.github.chknkv.finik.ui.theme.config

import androidx.compose.runtime.Composable
import androidx.compose.runtime.ReadOnlyComposable
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import io.github.chknkv.finik.ui.theme.FinikTheme

/**
 * Maps [SizeTokens] to values in `dp` for both light and dark themes.
 *
 * Include every token because [getSize] requires a corresponding entry. Switching themes
 * leaves the size scale unchanged.
 */
fun sizeTokensMap(): Map<SizeTokens, Dp> = mapOf(
    // Screen layout
    SizeTokens.ScreenPaddingHorizontal to 16.dp,
    SizeTokens.ScreenSectionGap to 14.dp,
    SizeTokens.ScreenControlContentGap to 16.dp,

    // Spacing
    SizeTokens.Spacing0 to 0.dp,
    SizeTokens.Spacing1 to 1.dp,
    SizeTokens.Spacing2 to 2.dp,
    SizeTokens.Spacing3 to 3.dp,
    SizeTokens.Spacing4 to 4.dp,
    SizeTokens.Spacing5 to 5.dp,
    SizeTokens.Spacing6 to 6.dp,
    SizeTokens.Spacing7 to 7.dp,
    SizeTokens.Spacing8 to 8.dp,
    SizeTokens.Spacing9 to 9.dp,
    SizeTokens.Spacing10 to 10.dp,
    SizeTokens.Spacing11 to 11.dp,
    SizeTokens.Spacing12 to 12.dp,
    SizeTokens.Spacing13 to 13.dp,
    SizeTokens.Spacing14 to 14.dp,
    SizeTokens.Spacing15 to 15.dp,
    SizeTokens.Spacing16 to 16.dp,
    SizeTokens.Spacing17 to 17.dp,
    SizeTokens.Spacing18 to 18.dp,
    SizeTokens.Spacing19 to 19.dp,
    SizeTokens.Spacing20 to 20.dp,
    SizeTokens.Spacing21 to 21.dp,
    SizeTokens.Spacing22 to 22.dp,
    SizeTokens.Spacing23 to 23.dp,
    SizeTokens.Spacing24 to 24.dp,

    // Strokes
    SizeTokens.StrokeWidthThin to 1.dp,
)

/**
 * Returns this token's size. This is the primary way to resolve a `Dp` value in UI code.
 *
 * ```kotlin
 * import androidx.compose.foundation.layout.Column
 * import androidx.compose.foundation.layout.padding
 * import androidx.compose.runtime.Composable
 * import androidx.compose.ui.Modifier
 * import io.github.chknkv.finik.ui.theme.config.SizeTokens
 * import io.github.chknkv.finik.ui.theme.config.getSize
 *
 * @Composable
 * fun ScreenContent(content: @Composable () -> Unit) {
 *     Column(modifier = Modifier.padding(horizontal = SizeTokens.ScreenPaddingHorizontal.getSize())) {
 *         content()
 *     }
 * }
 * ```
 *
 * @receiver Size role to resolve in the nearest theme.
 */
@Composable
@ReadOnlyComposable
fun SizeTokens.getSize(): Dp = FinikTheme.sizes.getValue(this)
