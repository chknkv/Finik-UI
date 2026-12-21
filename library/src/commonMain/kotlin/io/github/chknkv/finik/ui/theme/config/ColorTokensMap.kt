package io.github.chknkv.finik.ui.theme.config

import androidx.compose.ui.graphics.Color

/**
 * Maps semantic [ColorTokens] to palette colors for the dark theme.
 *
 * Include every token because [getThemedColor] requires a corresponding entry. See
 * [lightThemeTokensMap] for the light theme.
 */
fun darkThemeTokensMap(): Map<ColorTokens, Color> = mapOf(
    // Shared colors
    ColorTokens.Background to Coal900,
    ColorTokens.Surface to Coal800,
    ColorTokens.SurfaceInverse to Chalk100,
    ColorTokens.Divider to Ink700,

    // Interaction
    ColorTokens.PressedOverlay to Ink780,

    // Text
    ColorTokens.TextPrimary to Chalk100,
    ColorTokens.TextSecondary to Chalk300,
    ColorTokens.TextTertiary to Chalk500,
    ColorTokens.TextPrimaryInverse to Ink900,
    ColorTokens.TextSecondaryInverse to Ink600,

    // Accent
    ColorTokens.Accent to Green350,
    ColorTokens.AccentTint to Green900,
    ColorTokens.AccentForeground to Green250,

    // Warning
    ColorTokens.Warning to Amber300,
    ColorTokens.WarningTint to Amber800,
    ColorTokens.WarningForeground to Amber300,

    // Danger
    ColorTokens.Danger to Red400,
    ColorTokens.DangerTint to Red800,
    ColorTokens.DangerForeground to Red50,

    // Success
    ColorTokens.SuccessTint to Green910,
    ColorTokens.SuccessForeground to Green300,

    // Neutral
    ColorTokens.NeutralTint to Ink800,
)

/**
 * Maps semantic [ColorTokens] to palette colors for the light theme.
 *
 * Include every token because [getThemedColor] requires a corresponding entry. See
 * [darkThemeTokensMap] for the dark theme.
 */
fun lightThemeTokensMap(): Map<ColorTokens, Color> = mapOf(
    // Shared colors
    ColorTokens.Background to Paper0,
    ColorTokens.Surface to Paper7,
    ColorTokens.SurfaceInverse to Ink900,
    ColorTokens.Divider to Paper5,

    // Interaction
    ColorTokens.PressedOverlay to Shade12,

    // Text
    ColorTokens.TextPrimary to Ink900,
    ColorTokens.TextSecondary to Ink600,
    ColorTokens.TextTertiary to Ink400,
    ColorTokens.TextPrimaryInverse to Chalk100,
    ColorTokens.TextSecondaryInverse to Chalk300,

    // Accent
    ColorTokens.Accent to Green600,
    ColorTokens.AccentTint to Green230,
    ColorTokens.AccentForeground to Green700,

    // Warning
    ColorTokens.Warning to Amber400,
    ColorTokens.WarningTint to Amber380,
    ColorTokens.WarningForeground to Amber750,

    // Danger
    ColorTokens.Danger to Red600,
    ColorTokens.DangerTint to Red90,
    ColorTokens.DangerForeground to Red700,

    // Success
    ColorTokens.SuccessTint to Green100,
    ColorTokens.SuccessForeground to Green700,

    // Neutral
    ColorTokens.NeutralTint to Paper25,
)
