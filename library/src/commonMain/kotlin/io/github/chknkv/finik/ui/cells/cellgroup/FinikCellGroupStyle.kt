package io.github.chknkv.finik.ui.cells.cellgroup

import androidx.compose.runtime.Immutable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import io.github.chknkv.finik.ui.cells.cell.FinikCellStyle
import io.github.chknkv.finik.ui.foundation.surface.FinikSurfaceStyle

/**
 * Complete appearance of a [FinikCellGroup]. Copy [FinikCellGroupDefaults.style] to
 * customize the surface or its rows for a single group.
 *
 * @property backgroundColor Fill behind the rows.
 * @property outlineColor Color of the outer border, independent of the row dividers.
 * @property outlineWidth Thickness of the border drawn over the rows. Zero hides the border.
 * @property shape Shape of the surface, border and clipping area for press feedback.
 * @property cellStyle Resolved style shared by the rows, including the dividers between them.
 */
@Immutable
data class FinikCellGroupStyle(
    val backgroundColor: Color,
    val outlineColor: Color,
    val outlineWidth: Dp,
    val shape: Shape,
    val cellStyle: FinikCellStyle,
) {
    /** The rows provide all content padding inside the shared surface. */
    internal val surfaceStyle: FinikSurfaceStyle
        get() = FinikSurfaceStyle(
            backgroundColor = backgroundColor,
            outlineColor = outlineColor,
            outlineWidth = outlineWidth,
            shape = shape,
            horizontalPadding = 0.dp,
            verticalPadding = 0.dp,
        )
}
