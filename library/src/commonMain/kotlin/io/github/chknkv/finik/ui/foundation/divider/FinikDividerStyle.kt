package io.github.chknkv.finik.ui.foundation.divider

import androidx.compose.runtime.Immutable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.Dp

/**
 * Complete appearance of a [FinikDivider]. Copy [FinikDividerDefaults.style] to customize
 * a single instance.
 *
 * @property color Solid color of the line.
 * @property thickness Height of the line. Zero collapses the line.
 * @throws IllegalArgumentException If [thickness] is negative, unspecified or infinite.
 */
@Immutable
data class FinikDividerStyle(
    val color: Color,
    val thickness: Dp,
) {
    init {
        require(thickness.value.isFinite() && thickness.value >= 0f) {
            "thickness must be finite and non-negative."
        }
    }
}
