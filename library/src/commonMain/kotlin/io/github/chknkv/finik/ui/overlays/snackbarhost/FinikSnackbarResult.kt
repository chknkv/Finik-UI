package io.github.chknkv.finik.ui.overlays.snackbarhost

/** Reason a call to [FinikSnackbarHostState.show] finished. */
enum class FinikSnackbarResult {
    /** The user selected the message action. */
    ACTION_PERFORMED,

    /** The message was closed or the host left the composition. */
    DISMISSED,

    /** The recommended display time elapsed. */
    TIMEOUT,
}
