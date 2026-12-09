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
    ComponentSizeTokens.ScreenPaddingHorizontal to 16.dp,
    ComponentSizeTokens.ScreenSectionGap to 14.dp,
    ComponentSizeTokens.ScreenControlContentGap to 16.dp,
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
