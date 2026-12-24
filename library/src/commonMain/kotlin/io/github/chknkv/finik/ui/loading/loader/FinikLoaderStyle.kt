package io.github.chknkv.finik.ui.loading.loader

import androidx.compose.runtime.Immutable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.unit.Dp

/**
 * The resolved appearance of a [FinikLoader].
 *
 * @property indicatorColor Color of the rotating arc.
 * @property trackColor Color of the stationary ring.
 * @property diameter Outer diameter of the ring.
 * @property strokeWidth Thickness of the ring and arc.
 * @property textColor Color of the optional caption.
 * @property textStyle Typography of the optional caption. [textColor] controls its color.
 * @property textGap Vertical space between the ring and the caption when present.
 */
@Immutable
data class FinikLoaderStyle(
    val indicatorColor: Color,
    val trackColor: Color,
    val diameter: Dp,
    val strokeWidth: Dp,
    val textColor: Color,
    val textStyle: TextStyle,
    val textGap: Dp,
)
