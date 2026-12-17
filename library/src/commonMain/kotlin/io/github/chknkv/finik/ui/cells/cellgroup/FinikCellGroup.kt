package io.github.chknkv.finik.ui.cells.cellgroup

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.runtime.Composable
import androidx.compose.runtime.key
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.isTraversalGroup
import androidx.compose.ui.semantics.semantics
import io.github.chknkv.finik.ui.cells.cell.FinikCell
import io.github.chknkv.finik.ui.foundation.surface.FinikSurface
import io.github.chknkv.finik.ui.foundation.surface.FinikSurfaceConfig

/**
 * Groups [FinikCell] rows on one full-width [FinikSurface]. The border overlays the rows
 * without adding padding. Dividers appear only between rows, regardless of each row's
 * divider flag. A single row retains the outer border. An empty group occupies no space.
 *
 * ```kotlin
 * import androidx.compose.runtime.Composable
 * import io.github.chknkv.finik.ui.cells.cell.FinikCellConfig
 * import io.github.chknkv.finik.ui.cells.cellgroup.FinikCellGroup
 * import io.github.chknkv.finik.ui.cells.cellgroup.FinikCellGroupConfig
 * import io.github.chknkv.finik.ui.cells.cellgroup.FinikCellGroupConfig.Item
 *
 * @Composable
 * fun AccountGroup(openProfile: () -> Unit) {
 *     FinikCellGroup(
 *         config = FinikCellGroupConfig(
 *             items = listOf(
 *                 Item(1, FinikCellConfig(title = "Profile", showChevron = true), onClick = openProfile),
 *                 Item(2, FinikCellConfig(title = "Plan", subtitle = "Family")),
 *             ),
 *         ),
 *     )
 * }
 * ```
 *
 * Customize the border and the dividers between rows for one group.
 *
 * ```kotlin
 * import androidx.compose.runtime.Composable
 * import androidx.compose.ui.unit.dp
 * import io.github.chknkv.finik.ui.cells.cell.FinikCellConfig
 * import io.github.chknkv.finik.ui.cells.cellgroup.FinikCellGroup
 * import io.github.chknkv.finik.ui.cells.cellgroup.FinikCellGroupConfig
 * import io.github.chknkv.finik.ui.cells.cellgroup.FinikCellGroupConfig.Item
 * import io.github.chknkv.finik.ui.cells.cellgroup.FinikCellGroupDefaults
 *
 * @Composable
 * fun StorageGroup() {
 *     val defaults = FinikCellGroupDefaults.style()
 *     FinikCellGroup(
 *         config = FinikCellGroupConfig(
 *             items = listOf(
 *                 Item(1, FinikCellConfig(title = "Storage", subtitle = "2 GB")),
 *                 Item(2, FinikCellConfig(title = "Backups")),
 *             ),
 *         ),
 *         style = defaults.copy(
 *             outlineWidth = 2.dp,
 *             cellStyle = defaults.cellStyle.copy(dividerThickness = 2.dp),
 *         ),
 *     )
 * }
 * ```
 *
 * @param config Ordered rows and their individual actions.
 * @param modifier Applied to the group container when at least one row is present.
 * @param style Complete surface and row appearance. Defaults to [FinikCellGroupDefaults.style]
 * in the current theme. Rows use [FinikCellGroupStyle.cellStyle] directly.
 */
@Composable
fun FinikCellGroup(
    config: FinikCellGroupConfig,
    modifier: Modifier = Modifier,
    style: FinikCellGroupStyle = FinikCellGroupDefaults.style(),
) {
    if (config.items.isEmpty()) return

    FinikSurface(
        modifier = modifier.fillMaxWidth().semantics { isTraversalGroup = true },
        config = FinikSurfaceConfig(reserveOutlineSpace = false),
        style = style.surfaceStyle,
    ) {
        Column {
            config.items.forEachIndexed { index, item ->
                key(item.id) {
                    FinikCell(
                        config = item.config.copy(divider = index < config.items.lastIndex),
                        style = style.cellStyle,
                        onClick = item.onClick,
                    )
                }
            }
        }
    }
}
