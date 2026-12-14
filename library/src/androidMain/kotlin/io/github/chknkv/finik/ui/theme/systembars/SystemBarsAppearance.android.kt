package io.github.chknkv.finik.ui.theme.systembars

import android.app.Activity
import android.content.ContextWrapper
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowInsetsControllerCompat

/**
 * Updates status and navigation bar icon contrast through the host Activity's window.
 *
 * [SideEffect] applies the update after each successful composition. Previews and views without
 * an Activity host skip the update. In edge-to-edge layouts, app content draws the bar background.
 *
 * @param isDark Pass `true` for light icons or `false` for dark icons.
 */
@Composable
actual fun SystemBarsAppearance(isDark: Boolean) {
    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val activity = generateSequence(view.context) { (it as? ContextWrapper)?.baseContext }
                .filterIsInstance<Activity>()
                .firstOrNull()
                ?: return@SideEffect

            WindowInsetsControllerCompat(activity.window, view).apply {
                isAppearanceLightStatusBars = !isDark
                isAppearanceLightNavigationBars = !isDark
            }
        }
    }
}
