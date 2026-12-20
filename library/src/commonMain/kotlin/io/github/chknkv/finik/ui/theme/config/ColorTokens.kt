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
enum class ColorTokens {

    // Shared colors
    Background, // Background of screens and nested statistics tiles.
    Surface, // Raised surfaces such as question cards and language selection cards.
    SurfaceInverse, // Contrasting surfaces behind inverse text, such as anchored hints.
    Divider, // Hairline row dividers and borders around icon buttons and cards.

    // Interaction
    PressedOverlay, // Translucent overlay while a clickable or selectable element is pressed.

    // Text
    TextPrimary, // Headings, body text, and prominent values on standard surfaces.
    TextSecondary, // Supporting text, descriptions, and secondary labels on standard surfaces.
    TextTertiary, // Low-emphasis metadata and captions on standard surfaces.
    TextPrimaryInverse, // Primary text on inverse surfaces.
    TextSecondaryInverse, // Supporting text on inverse surfaces.

    // Accent
    Accent, // Accent indicators and outlines.
    AccentTint, // Subtle fill for accented elements.
    AccentForeground, // Accent text and icons.

    // Warning
    Warning, // Warning indicators and outlines.
    WarningTint, // Subtle fill for warning elements.
    WarningForeground, // Warning text and icons.

    // Danger
    Danger, // Danger indicators and outlines.
    DangerTint, // Subtle fill for danger elements.
    DangerForeground, // Danger text and icons.

    // Success
    SuccessTint, // Subtle fill for successful outcomes.
    SuccessForeground, // Success text and icons.

    // Neutral
    NeutralTint, // Subtle fill for neutral elements.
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
 * import io.github.chknkv.finik.ui.theme.config.ColorTokens
 * import io.github.chknkv.finik.ui.theme.config.getThemedColor
 *
 * @Composable
 * fun Panel(content: @Composable () -> Unit) {
 *     Box(modifier = Modifier.background(ColorTokens.Surface.getThemedColor())) {
 *         content()
 *     }
 * }
 * ```
 *
 * @receiver Semantic color role to resolve in the nearest theme.
 */
@Composable
@ReadOnlyComposable
fun ColorTokens.getThemedColor(): Color = FinikTheme.colors.getValue(this)
