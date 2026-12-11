package io.github.chknkv.finik.ui.label

import androidx.compose.runtime.Immutable
import io.github.chknkv.finik.ui.theme.config.ComponentColorsTokens

/**
 * Configures the content and appearance of a [FinikLabel].
 *
 * @param text The label text. Pass `null` to render a standalone dot in the selected [tone].
 * @param tone The color treatment for the fill, outline, text, and dot.
 * @param variant The container treatment when [text] is present.
 * @param dot Whether to display a dot before the text.
 * @param isCounter Whether to center the text and give it a minimum width.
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

internal data class LabelColors(
    val indicator: ComponentColorsTokens,
    val fill: ComponentColorsTokens,
    val foreground: ComponentColorsTokens,
)
