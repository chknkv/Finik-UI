package io.github.chknkv.finik.ui.datadisplay.label

import androidx.compose.runtime.Immutable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.unit.Dp

/**
 * The complete appearance of a [FinikLabel]. Start with [FinikLabelDefaults.style] for the
 * label's tone and use [copy] to keep inherited values for everything you leave unchanged.
 *
 * @property backgroundColor Fill of a [FinikLabelConfig.Variant.TINTED] label.
 * @property outlineColor Border color of a [FinikLabelConfig.Variant.OUTLINE] label.
 * @property dotColor Color of both the inline dot and the standalone dot.
 * @property textColor Foreground color for text and counters. Overrides the color in [textStyle].
 * @property textStyle Typography for the single line of text. Counters always use centered alignment.
 * @property shape Shape of the fill, border, and clipping area. Dots remain circular.
 * @property horizontalPadding Space on each side of the text and optional inline dot.
 * @property verticalPadding Space above and below the text and optional inline dot.
 * @property outlineWidth Border thickness for outlined labels.
 * @property dotSize Diameter of the dot before the text. Defaults to 5 dp.
 * @property dotOnlySize Diameter of the standalone dot when [FinikLabelConfig.text] is null.
 * Defaults to 8 dp.
 * @property dotGap Space between the inline dot and the text. Applies only when both are visible.
 * @property counterMinWidth Minimum width reserved for centered counter text, excluding padding
 * and the optional dot. Defaults to 18 dp.
 */
@Immutable
data class FinikLabelStyle(
    val backgroundColor: Color,
    val outlineColor: Color,
    val dotColor: Color,
    val textColor: Color,
    val textStyle: TextStyle,
    val shape: Shape,
    val horizontalPadding: Dp,
    val verticalPadding: Dp,
    val outlineWidth: Dp,
    val dotSize: Dp,
    val dotOnlySize: Dp,
    val dotGap: Dp,
    val counterMinWidth: Dp,
)
