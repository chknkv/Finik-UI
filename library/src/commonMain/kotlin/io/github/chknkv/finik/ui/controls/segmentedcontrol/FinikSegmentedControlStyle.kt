package io.github.chknkv.finik.ui.controls.segmentedcontrol

import androidx.compose.runtime.Immutable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

/**
 * Resolved appearance of a [FinikSegmentedControl]. Copy the result of
 * [FinikSegmentedControlDefaults.style] to override individual values.
 *
 * @property labelColor Color of the label above the group.
 * @property labelTextStyle Typography of the group label.
 * @property labelGap Space between the label and the control.
 * @property outlineColor Color of the border around the group.
 * @property outlineWidth Thickness of the group border.
 * @property shape Outer shape of the control.
 * @property minHeight Minimum height of the control, excluding the group label.
 * @property segmentInset Space inside the outline around the row of segments.
 * @property segmentShape Shape of each segment's fill and press indication.
 * @property segmentVerticalPadding Space above and below each option's text.
 * @property segmentTextStyle Typography shared by all options.
 * @property textColor Text color of unselected options.
 * @property selectedTextColor Text color of the selected option.
 * @property selectedBackgroundColor Fill behind the selected option.
 * @property segmentHorizontalPadding Space on each side of the option text, inside the
 * selectable area. The theme supplies 8 dp by default. Direct constructor calls that omit
 * this value keep the previous edge-to-edge layout.
 */
@Immutable
data class FinikSegmentedControlStyle(
    val labelColor: Color,
    val labelTextStyle: TextStyle,
    val labelGap: Dp,
    val outlineColor: Color,
    val outlineWidth: Dp,
    val shape: Shape,
    val minHeight: Dp,
    val segmentInset: Dp,
    val segmentShape: Shape,
    val segmentVerticalPadding: Dp,
    val segmentTextStyle: TextStyle,
    val textColor: Color,
    val selectedTextColor: Color,
    val selectedBackgroundColor: Color,
    val segmentHorizontalPadding: Dp = 0.dp,
)
