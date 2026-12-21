package io.github.chknkv.finik.ui.overlays.snackbarhost

import androidx.compose.runtime.Immutable
import androidx.compose.ui.unit.Dp
import io.github.chknkv.finik.ui.overlays.snackbar.FinikSnackbarStyle

/**
 * Resolved placement and default message appearance of a [FinikSnackbarHost].
 *
 * @property snackbarStyle Style for messages without an individual override.
 * @property horizontalMargin Minimum space at the start and end of the safe area.
 * @property bottomMargin Space above the bottom safe edge or keyboard.
 * @property maxWidth Maximum message width on large screens.
 * @property slideDistance Vertical travel during entry and exit.
 */
@Immutable
data class FinikSnackbarHostStyle(
    val snackbarStyle: FinikSnackbarStyle,
    val horizontalMargin: Dp,
    val bottomMargin: Dp,
    val maxWidth: Dp,
    val slideDistance: Dp,
)
