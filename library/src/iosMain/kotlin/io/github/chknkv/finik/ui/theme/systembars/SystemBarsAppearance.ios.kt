package io.github.chknkv.finik.ui.theme.systembars

import androidx.compose.runtime.Composable

/**
 * Leaves status bar appearance to the UIKit host. UIKit determines the icon style from the
 * window and view controller appearance. The home indicator adapts to the underlying content.
 *
 * @param isDark The active Finik theme. UIKit handles the system appearance independently.
 */
@Composable
actual fun SystemBarsAppearance(isDark: Boolean) = Unit
