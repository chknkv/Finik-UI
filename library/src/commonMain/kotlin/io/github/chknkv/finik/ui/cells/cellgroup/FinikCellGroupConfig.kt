package io.github.chknkv.finik.ui.cells.cellgroup

import androidx.compose.runtime.Immutable
import io.github.chknkv.finik.ui.cells.cell.FinikCellConfig

/**
 * Defines the rows of a [FinikCellGroup].
 *
 * @property items Rows in display order. An empty list displays nothing. Treat this list as
 * immutable and supply a new config when the rows change.
 * @throws IllegalArgumentException If two rows share an ID.
 */
@Immutable
data class FinikCellGroupConfig(
    val items: List<Item>,
) {
    init {
        require(items.distinctBy { it.id }.size == items.size) { "Cell group item IDs must be unique." }
    }

    /**
     * A row with a stable identity and an optional action.
     *
     * @property id Unique identifier within this group. Keep it stable when reordering rows.
     * @property config Row content and display options. The group overrides [FinikCellConfig.divider]
     * to place dividers only between adjacent rows.
     * @property onClick Action invoked when the row is activated. Defaults to null for a static row.
     */
    @Immutable
    data class Item(
        val id: Int,
        val config: FinikCellConfig,
        val onClick: (() -> Unit)? = null,
    )
}
