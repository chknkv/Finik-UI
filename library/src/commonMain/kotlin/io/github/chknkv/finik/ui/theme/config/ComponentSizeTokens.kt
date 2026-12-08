package io.github.chknkv.finik.ui.theme.config

/**
 * Semantic size tokens for the design system.
 *
 * Each token names the role a measurement serves in the UI. [sizeTokensMap] resolves it to a
 * value in `dp`. Use tokens for these measurements so the UI shares one scale across both themes.
 */
enum class ComponentSizeTokens {

    // Screen layout
    ScreenPaddingHorizontal, // Horizontal inset from the screen edge to its content.
    ScreenSectionGap, // Vertical gap between independent sections of screen content.
    ScreenControlContentGap, // Vertical gap between header controls and the content below them.
}
