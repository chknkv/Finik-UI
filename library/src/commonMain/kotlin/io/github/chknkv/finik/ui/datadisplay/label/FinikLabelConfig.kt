package io.github.chknkv.finik.ui.datadisplay.label

import androidx.compose.runtime.Immutable

/**
 * Configures the content and appearance of a [FinikLabel].
 *
 * @property text Single-line label content. A null value displays only a dot, regardless of
 * [variant], [dot], or [isCounter].
 * @property tone Selects the default colors for the fill, outline, text, and dot.
 * @property variant Chooses a tinted fill or an outline when [text] is present.
 * @property dot Whether to show a dot before the text.
 * @property isCounter Whether to center the text and reserve [FinikLabelStyle.counterMinWidth].
 */
@Immutable
data class FinikLabelConfig(
    val text: String? = null,
    val tone: Tone = Tone.NEUTRAL,
    val variant: Variant = Variant.TINTED,
    val dot: Boolean = false,
    val isCounter: Boolean = false,
) {

    /** The semantic color treatment of the label. */
    enum class Tone {
        /** Highlights an item using the brand accent. */
        ACCENT,

        /** Indicates a warning or intermediate state. */
        WARNING,

        /** Indicates an error or negative state. */
        DANGER,

        /** Uses neutral colors for a general-purpose label. */
        NEUTRAL,
    }

    /** The container treatment of a text label. */
    enum class Variant {
        /** Uses a subtle fill based on the selected [Tone]. */
        TINTED,

        /** Uses an outline based on the selected [Tone] over a transparent background. */
        OUTLINE,
    }
}
