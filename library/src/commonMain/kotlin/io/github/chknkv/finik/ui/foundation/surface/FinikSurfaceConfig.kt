package io.github.chknkv.finik.ui.foundation.surface

import androidx.compose.runtime.Immutable

/**
 * Controls the outline of a [FinikSurface].
 *
 * @property showOutline Whether to draw the outline and reserve space for it. Defaults to true.
 */
@Immutable
data class FinikSurfaceConfig(
    val showOutline: Boolean = true,
)
