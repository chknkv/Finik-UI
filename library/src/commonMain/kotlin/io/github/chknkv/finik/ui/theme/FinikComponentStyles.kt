package io.github.chknkv.finik.ui.theme

import androidx.compose.runtime.Composable
import androidx.compose.runtime.Immutable
import io.github.chknkv.finik.ui.cells.cell.FinikCellStyle
import io.github.chknkv.finik.ui.cells.cellgroup.FinikCellGroupStyle
import io.github.chknkv.finik.ui.controls.segmentedcontrol.FinikSegmentedControlStyle
import io.github.chknkv.finik.ui.datadisplay.label.FinikLabelStyle
import io.github.chknkv.finik.ui.foundation.divider.FinikDividerStyle
import io.github.chknkv.finik.ui.foundation.icon.FinikIconStyle
import io.github.chknkv.finik.ui.foundation.surface.FinikSurfaceStyle
import io.github.chknkv.finik.ui.loading.loader.FinikLoaderStyle
import io.github.chknkv.finik.ui.overlays.infobubble.FinikInfoBubbleStyle
import io.github.chknkv.finik.ui.overlays.snackbar.FinikSnackbarStyle
import io.github.chknkv.finik.ui.overlays.snackbarhost.FinikSnackbarHostStyle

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
 * @property surface Transforms each surface style after parent customizations.
 * The default preserves its fill, outline, shape and padding.
 * @property divider Transforms each divider style after parent customizations.
 * The default preserves the resolved line color and thickness.
 * @property icon Transforms the resolved icon style after parent customizations.
 * The default preserves the image tint, size and background appearance.
 * @property snackbar Transforms each message after parent customizations. Defaults to identity.
 * @property snackbarHost Transforms host placement and the resolved snackbar style after parent
 * customizations. The default preserves both.
 * @property loader Transforms each loader style after parent customizations.
 * The default preserves the resolved ring and caption appearance.
 */
@Immutable
class FinikComponentStyles(
    val label: @Composable (FinikLabelStyle) -> FinikLabelStyle = { it },
    val infoBubble: @Composable (FinikInfoBubbleStyle) -> FinikInfoBubbleStyle = { it },
    val segmentedControl: @Composable (FinikSegmentedControlStyle) -> FinikSegmentedControlStyle = { it },
    val cell: @Composable (FinikCellStyle) -> FinikCellStyle = { it },
    val cellGroup: @Composable (FinikCellGroupStyle) -> FinikCellGroupStyle = { it },
    val surface: @Composable (FinikSurfaceStyle) -> FinikSurfaceStyle = { it },
    val divider: @Composable (FinikDividerStyle) -> FinikDividerStyle = { it },
    val icon: @Composable (FinikIconStyle) -> FinikIconStyle = { it },
    val snackbar: @Composable (FinikSnackbarStyle) -> FinikSnackbarStyle = { it },
    val snackbarHost: @Composable (FinikSnackbarHostStyle) -> FinikSnackbarHostStyle = { it },
    val loader: @Composable (FinikLoaderStyle) -> FinikLoaderStyle = { it },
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
            surface = { defaults -> overrides.surface(surface(defaults)) },
            divider = { defaults -> overrides.divider(divider(defaults)) },
            icon = { defaults -> overrides.icon(icon(defaults)) },
            snackbar = { defaults -> overrides.snackbar(snackbar(defaults)) },
            snackbarHost = { defaults -> overrides.snackbarHost(snackbarHost(defaults)) },
            loader = { defaults -> overrides.loader(loader(defaults)) },
        )
}
