package io.github.chknkv.finik.ui.theme.config

import androidx.compose.ui.graphics.Color
import io.github.chknkv.finik.ui.Coal800
import io.github.chknkv.finik.ui.Coal900
import io.github.chknkv.finik.ui.Ink700
import io.github.chknkv.finik.ui.Paper0
import io.github.chknkv.finik.ui.Paper1
import io.github.chknkv.finik.ui.Paper5

/**
 * Maps semantic [ComponentColorsTokens] to palette colors for the dark theme.
 *
 * Include every token because [getThemedColor] requires a corresponding entry. See
 * [lightThemeTokensMap] for the light theme.
 */
fun darkThemeTokensMap(): Map<ComponentColorsTokens, Color> = mapOf(
    ComponentColorsTokens.Background to Coal900,
    ComponentColorsTokens.Surface to Coal800,
    ComponentColorsTokens.Divider to Ink700,
)

/**
 * Maps semantic [ComponentColorsTokens] to palette colors for the light theme.
 *
 * Include every token because [getThemedColor] requires a corresponding entry. See
 * [darkThemeTokensMap] for the dark theme.
 */
fun lightThemeTokensMap(): Map<ComponentColorsTokens, Color> = mapOf(
    ComponentColorsTokens.Background to Paper0,
    ComponentColorsTokens.Surface to Paper1,
    ComponentColorsTokens.Divider to Paper5,
)
