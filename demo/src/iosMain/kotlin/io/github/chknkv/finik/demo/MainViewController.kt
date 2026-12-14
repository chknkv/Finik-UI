package io.github.chknkv.finik.demo

import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.window.ComposeUIViewController
import io.github.chknkv.finik.demo.session.AppSession

/**
 * Hosts the Catalog in Compose and forwards its appearance preference to SwiftUI.
 *
 * @param onThemeChange Receives null for system appearance, true for dark, or false for light.
 */
fun MainViewController(onThemeChange: (Boolean?) -> Unit) = ComposeUIViewController {
    LaunchedEffect(onThemeChange) {
        AppSession.theme.collect { onThemeChange(it.toDarkThemeFlag()) }
    }
    FinikApp()
}
