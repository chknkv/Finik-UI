package io.github.chknkv.finik.ui.theme

import androidx.compose.runtime.Composable
import io.github.chknkv.finik.ui.theme.config.ComponentColorsTokens

/**
 * Adjusts the contrast of status and navigation bar icons to match the active theme.
 *
 * In an edge-to-edge layout, the app content draws behind the bars using a color such as
 * [ComponentColorsTokens.Background]. This composable controls the icon appearance.
 *
 * [FinikTheme] calls this automatically by default. To set a different contrast for a screen,
 * such as a full-screen photo, turn off theme-managed bar appearance and call this on that screen.
 * Android updates both bars. On iOS, the host controls the status bar appearance.
 *
 * @param isDark Pass `true` for light icons on a dark background or `false` for dark icons on
 * a light background.
 */
@Composable
expect fun SystemBarsAppearance(isDark: Boolean)
