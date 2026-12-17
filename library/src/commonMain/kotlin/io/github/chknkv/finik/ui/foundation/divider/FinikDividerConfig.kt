package io.github.chknkv.finik.ui.foundation.divider

import androidx.compose.runtime.Immutable
import androidx.compose.ui.Alignment

/**
 * Controls the length and placement of a [FinikDivider].
 *
 * @property widthFraction Fraction of the available width after padding, from 0f to 1f.
 * Defaults to full width. Zero keeps the line's height but draws no color.
 * @property alignment Positions a shorter line within the available width. [Alignment.Start]
 * and [Alignment.End] follow the layout direction. Defaults to [Alignment.Start].
 * @throws IllegalArgumentException If [widthFraction] is outside the inclusive range 0f to 1f.
 */
@Immutable
data class FinikDividerConfig(
    val widthFraction: Float = 1f,
    val alignment: Alignment.Horizontal = Alignment.Start,
) {
    init {
        require(widthFraction in 0f..1f) { "widthFraction must be between 0 and 1." }
    }
}
