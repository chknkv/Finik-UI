package io.github.chknkv.finik.ui.foundation.surface

import androidx.compose.runtime.Immutable

/**
 * Controls the outline of a [FinikSurface].
 *
 * @property showOutline Draws the outline when its width is positive. Defaults to true.
 * @property reserveOutlineSpace Insets the content by the visible outline width by default.
 * Set to false to draw the outline over the content without changing the surface size.
 * This has no effect when the outline is hidden.
 */
@Immutable
data class FinikSurfaceConfig(
    val showOutline: Boolean = true,
    val reserveOutlineSpace: Boolean = true,
)
