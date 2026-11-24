package io.github.chknkv.finik.ui.theme

import androidx.compose.runtime.Composable
import androidx.compose.runtime.Immutable
import io.github.chknkv.finik.ui.cell.FinikCellStyle
import io.github.chknkv.finik.ui.cellgroup.FinikCellGroupStyle
import io.github.chknkv.finik.ui.infobubble.FinikInfoBubbleStyle
import io.github.chknkv.finik.ui.label.FinikLabelStyle
import io.github.chknkv.finik.ui.segmentedcontrol.FinikSegmentedControlStyle

/**
 * Customizes component styles within a [FinikTheme] subtree.
 *
 * @property label Transforms each label's resolved style after parent customizations.
 * Return a copy with the properties to change. Token lookups inside the transform use the
 * label's nearest theme. The default transform leaves the style unchanged.
 * @property infoBubble Transforms the resolved bubble style after parent customizations.
 * The default keeps the current colors, typography, and geometry.
 * @property segmentedControl Transforms the segmented control style after parent
 * customizations. The default preserves the resolved style.
 * @property cell Transforms standalone and grouped rows after parent customizations.
 * The default preserves the resolved row style.
 * @property cellGroup Transforms the group surface and its resolved row style after parent
 * customizations. The default preserves both.
 */
@Immutable
class FinikComponentStyles(
    val label: @Composable (FinikLabelStyle) -> FinikLabelStyle = { it },
    val infoBubble: @Composable (FinikInfoBubbleStyle) -> FinikInfoBubbleStyle = { it },
    val segmentedControl: @Composable (FinikSegmentedControlStyle) -> FinikSegmentedControlStyle = { it },
    val cell: @Composable (FinikCellStyle) -> FinikCellStyle = { it },
    val cellGroup: @Composable (FinikCellGroupStyle) -> FinikCellGroupStyle = { it },
) {
    /**
     * Combines the transforms of two nested themes.
     *
     * @param overrides Child theme transforms to apply after this theme's transforms.
     */
    internal fun merge(overrides: FinikComponentStyles): FinikComponentStyles =
        FinikComponentStyles(
            label = { defaults -> overrides.label(label(defaults)) },
            infoBubble = { defaults -> overrides.infoBubble(infoBubble(defaults)) },
            segmentedControl = { defaults -> overrides.segmentedControl(segmentedControl(defaults)) },
            cell = { defaults -> overrides.cell(cell(defaults)) },
            cellGroup = { defaults -> overrides.cellGroup(cellGroup(defaults)) },
        )
}
