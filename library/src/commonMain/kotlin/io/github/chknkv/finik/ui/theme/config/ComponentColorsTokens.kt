package io.github.chknkv.finik.ui.theme.config

import androidx.compose.runtime.Composable
import androidx.compose.runtime.ReadOnlyComposable
import androidx.compose.ui.graphics.Color
import io.github.chknkv.finik.ui.theme.FinikTheme

/**
 * Semantic color tokens for the design system.
 *
 * Each token names the role a color serves in the UI. The active theme resolves that role to
 * a palette color through [lightThemeTokensMap] or [darkThemeTokensMap]. Use these tokens in
 * UI code so colors update when the theme changes.
 */
enum class ComponentColorsTokens {

    // Shared colors
    Background, // Background of screens and nested statistics tiles.
    Surface, // Raised surfaces such as question cards and language selection cards.
    Divider, // Hairline row dividers and borders around icon buttons and cards.
}

/**
 * Returns this token's color for the active theme. This is the primary way to resolve a color
 * token in UI code.
 *
 * ```kotlin
 * import androidx.compose.foundation.background
 * import androidx.compose.foundation.layout.Box
 * import androidx.compose.runtime.Composable
 * import androidx.compose.ui.Modifier
 * import io.github.chknkv.finik.ui.theme.config.ComponentColorsTokens
 * import io.github.chknkv.finik.ui.theme.config.getThemedColor
 *
 * @Composable
 * fun Panel(content: @Composable () -> Unit) {
 *     Box(modifier = Modifier.background(ComponentColorsTokens.Surface.getThemedColor())) {
 *         content()
 *     }
 * }
 * ```
 */
@Composable
@ReadOnlyComposable
fun ComponentColorsTokens.getThemedColor(): Color = FinikTheme.componentColorsTokens.getValue(this)
