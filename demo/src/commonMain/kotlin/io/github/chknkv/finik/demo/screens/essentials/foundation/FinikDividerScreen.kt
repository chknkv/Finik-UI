package io.github.chknkv.finik.demo.screens.essentials.foundation

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import io.github.chknkv.finik.demo.CatalogText
import io.github.chknkv.finik.demo.screens.NextSection
import io.github.chknkv.finik.demo.screens.SampleColumn
import io.github.chknkv.finik.ui.cells.cell.FinikCell
import io.github.chknkv.finik.ui.cells.cell.FinikCellConfig
import io.github.chknkv.finik.ui.cells.cell.FinikCellDefaults
import io.github.chknkv.finik.ui.foundation.divider.FinikDivider
import io.github.chknkv.finik.ui.foundation.divider.FinikDividerConfig
import io.github.chknkv.finik.ui.foundation.divider.FinikDividerDefaults
import io.github.chknkv.finik.ui.foundation.surface.FinikSurface
import io.github.chknkv.finik.ui.foundation.surface.FinikSurfaceConfig
import io.github.chknkv.finik.ui.foundation.surface.FinikSurfaceDefaults
import io.github.chknkv.finik.ui.theme.FinikComponentStyles
import io.github.chknkv.finik.ui.theme.FinikTheme
import io.github.chknkv.finik.ui.theme.config.ColorTokens
import io.github.chknkv.finik.ui.theme.config.SizeTokens
import io.github.chknkv.finik.ui.theme.config.getSize
import io.github.chknkv.finik.ui.theme.config.getThemedColor

/** Compares full-width and text-aligned separators with three shorter lines. */
@Composable
internal fun FinikDividerScreen() {
    val cellStyle = FinikCellDefaults.style()
    SampleColumn {
        FinikDivider()
        NextSection(CatalogText.variants)
        FinikSurface(
            config = FinikSurfaceConfig(showOutline = false),
            style = FinikSurfaceDefaults.style().copy(
                horizontalPadding = SizeTokens.Spacing0.getSize(),
                verticalPadding = SizeTokens.Spacing4.getSize(),
            ),
        ) {
            Column {
                FinikCell(config = FinikCellConfig(title = CatalogText.library, divider = false), style = cellStyle)
                FinikDivider()
                FinikCell(
                    config = FinikCellConfig(title = CatalogText.readingList, divider = false),
                    style = cellStyle,
                )
                FinikDivider(modifier = Modifier.padding(start = cellStyle.horizontalPadding))
                FinikCell(
                    config = FinikCellConfig(title = CatalogText.favorites, divider = false),
                    style = cellStyle,
                )
            }
        }
        NextSection(CatalogText.overrides)
        val line = FinikDividerConfig(widthFraction = 0.75f)
        FinikTheme(
            colors = mapOf(ColorTokens.Divider to ColorTokens.Accent.getThemedColor()),
            components = FinikComponentStyles(divider = { it.copy(thickness = 2.dp) }),
        ) {
            FinikDivider(config = line)
            FinikTheme(
                components = FinikComponentStyles(
                    divider = { it.copy(color = ColorTokens.Warning.getThemedColor()) },
                ),
            ) {
                FinikDivider(config = line.copy(alignment = Alignment.CenterHorizontally))
                FinikDivider(
                    config = line.copy(alignment = Alignment.End),
                    style = FinikDividerDefaults.style().copy(thickness = 4.dp),
                )
            }
        }
    }
}
