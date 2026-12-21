package io.github.chknkv.finik.demo.screens.cells

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.unit.dp
import io.github.chknkv.finik.demo.CatalogText
import io.github.chknkv.finik.demo.screens.NextSection
import io.github.chknkv.finik.demo.screens.SampleColumn
import io.github.chknkv.finik.ui.cells.cell.FinikCell
import io.github.chknkv.finik.ui.cells.cell.FinikCellConfig
import io.github.chknkv.finik.ui.cells.cell.FinikCellDefaults
import io.github.chknkv.finik.ui.datadisplay.label.FinikLabelConfig
import io.github.chknkv.finik.ui.theme.config.ColorTokens
import io.github.chknkv.finik.ui.theme.config.getThemedColor

/** Shows custom dividers, a label before a chevron and an expandable subtitle. */
@Composable
internal fun FinikCellScreen() {
    var expanded by rememberSaveable { mutableStateOf(false) }
    SampleColumn {
        FinikCell(config = FinikCellConfig(title = CatalogText.library))
        NextSection(CatalogText.variants)
        FinikCell(
            config = FinikCellConfig(
                title = CatalogText.bookmarks,
                subtitle = if (expanded) CatalogText.topics else CatalogText.count,
                label = FinikLabelConfig(text = CatalogText.new, tone = FinikLabelConfig.Tone.ACCENT),
                showChevron = true,
            ),
            onClick = { expanded = !expanded },
        )
        NextSection(CatalogText.overrides)
        FinikCell(
            config = FinikCellConfig(title = CatalogText.familyPlan),
            style = FinikCellDefaults.style().copy(
                dividerColor = ColorTokens.Accent.getThemedColor(),
                dividerThickness = 2.dp,
            ),
        )
        FinikCell(
            config = FinikCellConfig(
                title = CatalogText.saved,
                subtitle = CatalogText.count,
                divider = false,
            ),
        )
    }
}
