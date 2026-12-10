package io.github.chknkv.finik.ui.theme.config

import androidx.compose.ui.graphics.Color
import io.github.chknkv.finik.ui.Amber300
import io.github.chknkv.finik.ui.Amber400
import io.github.chknkv.finik.ui.Amber50
import io.github.chknkv.finik.ui.Amber700
import io.github.chknkv.finik.ui.Amber800
import io.github.chknkv.finik.ui.Chalk100
import io.github.chknkv.finik.ui.Chalk300
import io.github.chknkv.finik.ui.Chalk500
import io.github.chknkv.finik.ui.Coal800
import io.github.chknkv.finik.ui.Coal900
import io.github.chknkv.finik.ui.Green250
import io.github.chknkv.finik.ui.Green350
import io.github.chknkv.finik.ui.Green50
import io.github.chknkv.finik.ui.Green600
import io.github.chknkv.finik.ui.Green700
import io.github.chknkv.finik.ui.Green900
import io.github.chknkv.finik.ui.Ink400
import io.github.chknkv.finik.ui.Ink600
import io.github.chknkv.finik.ui.Ink700
import io.github.chknkv.finik.ui.Ink800
import io.github.chknkv.finik.ui.Ink900
import io.github.chknkv.finik.ui.Paper0
import io.github.chknkv.finik.ui.Paper1
import io.github.chknkv.finik.ui.Paper2
import io.github.chknkv.finik.ui.Paper5
import io.github.chknkv.finik.ui.Red400
import io.github.chknkv.finik.ui.Red50
import io.github.chknkv.finik.ui.Red600
import io.github.chknkv.finik.ui.Red700
import io.github.chknkv.finik.ui.Red800

/**
 * Maps semantic [ComponentColorsTokens] to palette colors for the dark theme.
 *
 * Include every token because [getThemedColor] requires a corresponding entry. See
 * [lightThemeTokensMap] for the light theme.
 */
fun darkThemeTokensMap(): Map<ComponentColorsTokens, Color> = mapOf(
    // Shared colors
    ComponentColorsTokens.Background to Coal900,
    ComponentColorsTokens.Surface to Coal800,
    ComponentColorsTokens.Divider to Ink700,

    // Text
    ComponentColorsTokens.TextPrimary to Chalk100,
    ComponentColorsTokens.TextSecondary to Chalk300,
    ComponentColorsTokens.TextTertiary to Chalk500,
    ComponentColorsTokens.TextPrimaryInverse to Ink900,
    ComponentColorsTokens.TextSecondaryInverse to Ink600,

    // Accent
    ComponentColorsTokens.Accent to Green350,
    ComponentColorsTokens.AccentTint to Green900,
    ComponentColorsTokens.AccentForeground to Green250,

    // Warning
    ComponentColorsTokens.Warning to Amber300,
    ComponentColorsTokens.WarningTint to Amber800,
    ComponentColorsTokens.WarningForeground to Amber300,

    // Danger
    ComponentColorsTokens.Danger to Red400,
    ComponentColorsTokens.DangerTint to Red800,
    ComponentColorsTokens.DangerForeground to Red50,

    // Neutral
    ComponentColorsTokens.NeutralTint to Ink800,
)

/**
 * Maps semantic [ComponentColorsTokens] to palette colors for the light theme.
 *
 * Include every token because [getThemedColor] requires a corresponding entry. See
 * [darkThemeTokensMap] for the dark theme.
 */
fun lightThemeTokensMap(): Map<ComponentColorsTokens, Color> = mapOf(
    // Shared colors
    ComponentColorsTokens.Background to Paper0,
    ComponentColorsTokens.Surface to Paper1,
    ComponentColorsTokens.Divider to Paper5,

    // Text
    ComponentColorsTokens.TextPrimary to Ink900,
    ComponentColorsTokens.TextSecondary to Ink600,
    ComponentColorsTokens.TextTertiary to Ink400,
    ComponentColorsTokens.TextPrimaryInverse to Chalk100,
    ComponentColorsTokens.TextSecondaryInverse to Chalk300,

    // Accent
    ComponentColorsTokens.Accent to Green600,
    ComponentColorsTokens.AccentTint to Green50,
    ComponentColorsTokens.AccentForeground to Green700,

    // Warning
    ComponentColorsTokens.Warning to Amber400,
    ComponentColorsTokens.WarningTint to Amber50,
    ComponentColorsTokens.WarningForeground to Amber700,

    // Danger
    ComponentColorsTokens.Danger to Red600,
    ComponentColorsTokens.DangerTint to Red50,
    ComponentColorsTokens.DangerForeground to Red700,

    // Neutral
    ComponentColorsTokens.NeutralTint to Paper2,
)
