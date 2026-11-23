package io.github.chknkv.finik.ui.foundation.surface

import androidx.compose.runtime.Immutable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.unit.Dp

/**
 * Complete appearance of a [FinikSurface]. Copy [FinikSurfaceDefaults.style] to customize
 * a single instance.
 *
 * @property backgroundColor Fill behind the content.
 * @property outlineColor Color of the border around the surface.
 * @property outlineWidth Border thickness. Zero disables the outline even when
 * [FinikSurfaceConfig.showOutline] is true.
 * @property shape Outline and clipping shape for the background, content and press feedback.
 * @property horizontalPadding Space inside the outline on the start and end edges.
 * @property verticalPadding Space inside the outline on the top and bottom edges.
 */
@Immutable
data class FinikSurfaceStyle(
    val backgroundColor: Color,
    val outlineColor: Color,
    val outlineWidth: Dp,
    val shape: Shape,
    val horizontalPadding: Dp,
    val verticalPadding: Dp,
)
