package io.github.chknkv.finik.ui.overlays.snackbar

import androidx.compose.runtime.Immutable
import androidx.compose.ui.graphics.painter.Painter

/**
 * Localized content and behavior of a [FinikSnackbar].
 *
 * @property title Required message. Wraps across lines when necessary.
 * @property subtitle Supporting text below the title. Null or blank hides it.
 * @property icon Decorative leading image. Null omits the image and its gap.
 * @property actionLabel Non-blank text for an optional action such as Undo. Null hides it.
 * @property closeContentDescription Localized label for the close button. Null hides the button.
 * @property duration Preferred display time when shown by a host. Standalone messages have no timer.
 * @throws IllegalArgumentException If the title or a supplied control label is blank.
 */
@Immutable
data class FinikSnackbarConfig(
    val title: String,
    val subtitle: String? = null,
    val icon: Painter? = null,
    val actionLabel: String? = null,
    val closeContentDescription: String? = null,
    val duration: Duration = Duration.SHORT,
) {
    init {
        require(title.isNotBlank()) { "Snackbar title must not be blank." }
        require(actionLabel == null || actionLabel.isNotBlank()) { "Action label must not be blank." }
        require(closeContentDescription == null || closeContentDescription.isNotBlank()) {
            "Close button description must not be blank."
        }
    }

    /** Preferred time on screen after entry, before accessibility adjustments. */
    enum class Duration {
        /** Four seconds for brief feedback. */
        SHORT,

        /** Ten seconds for a longer message or an action. */
        LONG,
    }
}
