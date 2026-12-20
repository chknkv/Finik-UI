package io.github.chknkv.finik.ui.foundation.icon

import androidx.compose.runtime.Immutable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.unit.Dp

/**
 * Resolved appearance of a [FinikIcon].
 *
 * @property iconSize Side of the square the image fits into, preserving its aspect ratio.
 * @property tint Image color. Use [Color.Unspecified] to keep the painter's original colors.
 * @property backgroundSize Side of the background when [FinikIconConfig.showBackground]
 * is true. A smaller background constrains the image to fit inside its bounds.
 * @property backgroundColor Fill of the optional background.
 * @property backgroundShape Shape of the fill. It does not clip the image.
 */
@Immutable
data class FinikIconStyle(
    val iconSize: Dp,
    val tint: Color,
    val backgroundSize: Dp,
    val backgroundColor: Color,
    val backgroundShape: Shape,
)
