package io.github.chknkv.finik.ui.theme.config

/**
 * Size tokens for the design system.
 *
 * [sizeTokensMap] resolves each token to a value in `dp`. Use role-specific tokens where they
 * apply and the numbered spacing scale for general padding and gaps.
 */
enum class ComponentSizeTokens {

    // Screen layout
    ScreenPaddingHorizontal, // Horizontal inset from the screen edge to its content.
    ScreenSectionGap, // Vertical gap between independent sections of screen content.
    ScreenControlContentGap, // Vertical gap between header controls and the content below them.

    // Spacing
    Spacing0, // Zero padding or gap.
    Spacing1, // 1 dp padding or gap.
    Spacing2, // 2 dp padding or gap.
    Spacing3, // 3 dp padding or gap.
    Spacing4, // 4 dp padding or gap.
    Spacing5, // 5 dp padding or gap.
    Spacing6, // 6 dp padding or gap.
    Spacing7, // 7 dp padding or gap.
    Spacing8, // 8 dp padding or gap.
    Spacing9, // 9 dp padding or gap.
    Spacing10, // 10 dp padding or gap.
    Spacing11, // 11 dp padding or gap.
    Spacing12, // 12 dp padding or gap.
    Spacing13, // 13 dp padding or gap.
    Spacing14, // 14 dp padding or gap.
    Spacing15, // 15 dp padding or gap.
    Spacing16, // 16 dp padding or gap.
    Spacing17, // 17 dp padding or gap.
    Spacing18, // 18 dp padding or gap.
    Spacing19, // 19 dp padding or gap.
    Spacing20, // 20 dp padding or gap.
    Spacing21, // 21 dp padding or gap.
    Spacing22, // 22 dp padding or gap.
    Spacing23, // 23 dp padding or gap.
    Spacing24, // 24 dp padding or gap.

    // Strokes
    StrokeWidthThin, // Thin outline around controls and containers.

    // FinikLabel
    FinikLabelDotSize, // Diameter of the dot beside the label text.
    FinikLabelDotOnlySize, // Diameter of a label rendered as a standalone dot.
    FinikLabelCounterMinWidth, // Minimum text width in the counter variant.
}
