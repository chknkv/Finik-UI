package io.github.chknkv.finik.ui.cells.cellgroup

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.dp
import io.github.chknkv.finik.ui.cells.cell.FinikCellDefaults
import io.github.chknkv.finik.ui.theme.FinikTheme
import io.github.chknkv.finik.ui.theme.config.ColorTokens
import io.github.chknkv.finik.ui.theme.config.SizeTokens
import io.github.chknkv.finik.ui.theme.config.getSize
import io.github.chknkv.finik.ui.theme.config.getThemedColor

/** Creates styles for [FinikCellGroup] and its rows. */
object FinikCellGroupDefaults {

    /**
     * Resolves surface tokens and [FinikCellDefaults.style] in the current theme, then applies
     * group transforms from the outermost [FinikTheme] to the nearest one.
     *
     * @return A complete group style with the cell transforms already applied.
     */
    @Composable
    fun style(): FinikCellGroupStyle {
        val defaults = FinikCellGroupStyle(
            backgroundColor = ColorTokens.Surface.getThemedColor(),
            outlineColor = ColorTokens.Divider.getThemedColor(),
            outlineWidth = SizeTokens.StrokeWidthThin.getSize(),
            shape = RoundedCornerShape(22.dp),
            cellStyle = FinikCellDefaults.style(),
        )
        return FinikTheme.components.cellGroup(defaults)
    }
}
