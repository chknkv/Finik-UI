package io.github.chknkv.finik.ui.overlays.snackbarhost

import androidx.compose.runtime.Immutable

/**
 * Placement behavior of a [FinikSnackbarHost].
 *
 * @property applyWindowInsets Respect unconsumed safe drawing insets, including the keyboard.
 * Disable when the parent already positions its content inside the safe area manually.
 */
@Immutable
data class FinikSnackbarHostConfig(
    val applyWindowInsets: Boolean = true,
)
