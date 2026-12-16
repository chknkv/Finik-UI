package io.github.chknkv.finik.ui.overlays.infobubble

import androidx.compose.runtime.Immutable

/**
 * Content and placement of a [FinikInfoBubble]. Supply all strings in the user's language.
 *
 * @property title Heading limited to one line with an ellipsis.
 * @property subtitle Explanation limited to three lines with an ellipsis.
 * @property dismissActionLabel Accessible name of the action that closes the bubble.
 * @property side Preferred side of the anchor. The bubble flips when only the opposite side fits.
 * @property align Preferred position of the two dots along the edge facing the anchor.
 */
@Immutable
data class FinikInfoBubbleConfig(
    val title: String,
    val subtitle: String,
    val dismissActionLabel: String,
    val side: Side = Side.TOP,
    val align: Align = Align.CENTER,
) {
    /** Physical side of the anchor where the bubble should appear. */
    enum class Side {
        /** Above the anchor. */
        TOP,

        /** Below the anchor. */
        BOTTOM,

        /** To the left of the anchor. */
        LEFT,

        /** To the right of the anchor. */
        RIGHT,
    }

    /** Tail alignment along the horizontal edge for top and bottom, or vertical edge otherwise. */
    enum class Align {
        /** Near the leading edge horizontally or the top vertically. */
        START,

        /** At the midpoint of the edge. */
        CENTER,

        /** Near the trailing edge horizontally or the bottom vertically. */
        END,
    }
}
