package io.github.chknkv.finik.ui.cells.cell

import androidx.compose.runtime.Immutable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.unit.Dp

/**
 * Complete appearance of a [FinikCell]. Copy [FinikCellDefaults.style] to change individual values.
 *
 * @property titleColor Foreground color applied over [titleTextStyle].
 * @property titleTextStyle Typography for the primary text.
 * @property subtitleColor Foreground color applied over [subtitleTextStyle].
 * @property subtitleTextStyle Typography for the supporting text.
 * @property minTouchSize Minimum row width and height, 48 dp by default.
 * @property horizontalPadding Space at the start and end of the row.
 * @property verticalPadding Space above and below the content, excluding the divider.
 * @property slotGap Horizontal space between the visible icon, text block, label and chevron.
 * @property textGap Vertical space between the title and subtitle.
 * @property iconEndPadding Additional space after the leading badge.
 * @property iconBackgroundColor Fill of the badge behind the leading icon.
 * @property iconShape Shape of the badge.
 * @property iconBadgeSize Side of the square badge, 34 dp by default.
 * @property iconTint Tint of the leading icon. Use [Color.Unspecified] to retain the painter's colors.
 * @property iconSize Side of the icon inside the badge, 19 dp by default. Bounded by [iconBadgeSize].
 * @property chevronColor Color of the trailing arrow.
 * @property chevronSize Side of the square containing the trailing arrow.
 * @property dividerColor Color of the bottom divider.
 * @property dividerThickness Height reserved for a visible divider.
 * @property focusRingColor Outline color when an interactive row has keyboard focus.
 * @property focusRingWidth Thickness of the focus outline.
 * @property focusRingInset Space between the row bounds and the outside of the outline.
 * @property focusRingRadius Outer corner radius of the focus outline.
 */
@Immutable
data class FinikCellStyle(
    val titleColor: Color,
    val titleTextStyle: TextStyle,
    val subtitleColor: Color,
    val subtitleTextStyle: TextStyle,
    val minTouchSize: Dp,
    val horizontalPadding: Dp,
    val verticalPadding: Dp,
    val slotGap: Dp,
    val textGap: Dp,
    val iconEndPadding: Dp,
    val iconBackgroundColor: Color,
    val iconShape: Shape,
    val iconBadgeSize: Dp,
    val iconTint: Color,
    val iconSize: Dp,
    val chevronColor: Color,
    val chevronSize: Dp,
    val dividerColor: Color,
    val dividerThickness: Dp,
    val focusRingColor: Color,
    val focusRingWidth: Dp,
    val focusRingInset: Dp,
    val focusRingRadius: Dp,
)
