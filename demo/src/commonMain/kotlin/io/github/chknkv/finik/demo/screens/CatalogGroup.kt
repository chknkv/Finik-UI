package io.github.chknkv.finik.demo.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.text.BasicText
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import io.github.chknkv.finik.demo.CatalogText
import io.github.chknkv.finik.demo.Page
import io.github.chknkv.finik.ui.cells.cell.FinikCellConfig
import io.github.chknkv.finik.ui.cells.cellgroup.FinikCellGroup
import io.github.chknkv.finik.ui.cells.cellgroup.FinikCellGroupConfig
import io.github.chknkv.finik.ui.controls.segmentedcontrol.FinikSegmentedControlDefaults
import io.github.chknkv.finik.ui.datadisplay.label.FinikLabelConfig

/** A navigation group with the same label typography and spacing as Appearance. */
@Composable
internal fun CatalogGroup(
    title: String,
    pages: List<Page>,
    open: (Page) -> Unit,
    titleModifier: Modifier = Modifier,
) {
    val control = FinikSegmentedControlDefaults.style()
    Column(verticalArrangement = Arrangement.spacedBy(control.labelGap)) {
        BasicText(
            text = title,
            modifier = titleModifier.semantics { heading() },
            style = control.labelTextStyle.copy(color = control.labelColor),
        )
        val rows = pages.map { page ->
            FinikCellGroupConfig.Item(
                id = page.id,
                config = FinikCellConfig(
                    title = page.title,
                    subtitle = page.description,
                    titleMaxLines = Int.MAX_VALUE,
                    subtitleMaxLines = Int.MAX_VALUE,
                    label = when {
                        page.task != null -> FinikLabelConfig(CatalogText.todo, FinikLabelConfig.Tone.DANGER)
                        page.needsWork -> FinikLabelConfig(CatalogText.needWork, FinikLabelConfig.Tone.WARNING)
                        page == Page.BUBBLE || page == Page.SNACKBAR ->
                            FinikLabelConfig(CatalogText.changeButtons, FinikLabelConfig.Tone.NEUTRAL)
                        else -> null
                    },
                    showChevron = true,
                ),
                onClick = { open(page) },
            )
        }
        FinikCellGroup(config = FinikCellGroupConfig(rows))
    }
}
