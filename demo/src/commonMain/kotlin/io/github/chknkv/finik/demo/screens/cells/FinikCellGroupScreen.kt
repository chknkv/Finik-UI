package io.github.chknkv.finik.demo.screens.cells

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.addPathNodes
import androidx.compose.ui.graphics.vector.rememberVectorPainter
import androidx.compose.ui.unit.dp
import io.github.chknkv.finik.demo.CatalogText
import io.github.chknkv.finik.demo.screens.NextSection
import io.github.chknkv.finik.demo.screens.SampleCaption
import io.github.chknkv.finik.demo.screens.SampleColumn
import io.github.chknkv.finik.ui.cells.cell.FinikCellConfig
import io.github.chknkv.finik.ui.cells.cellgroup.FinikCellGroup
import io.github.chknkv.finik.ui.cells.cellgroup.FinikCellGroupConfig
import io.github.chknkv.finik.ui.cells.cellgroup.FinikCellGroupConfig.Item
import io.github.chknkv.finik.ui.cells.cellgroup.FinikCellGroupDefaults
import io.github.chknkv.finik.ui.datadisplay.label.FinikLabelConfig
import io.github.chknkv.finik.ui.theme.config.ColorTokens
import io.github.chknkv.finik.ui.theme.config.SizeTokens
import io.github.chknkv.finik.ui.theme.config.getSize
import io.github.chknkv.finik.ui.theme.config.getThemedColor

/** Compares interactive rows, different group sizes and a local icon tint override. */
@Composable
internal fun FinikCellGroupScreen() {
    var offline by rememberSaveable { mutableStateOf(false) }
    var notifications by rememberSaveable { mutableStateOf(false) }
    SampleColumn {
        FinikCellGroup(
            config = FinikCellGroupConfig(
                items = listOf(
                    Item(
                        id = 1,
                        config = FinikCellConfig(
                            title = CatalogText.saved,
                            subtitle = if (offline) CatalogText.offline else CatalogText.online,
                            icon = RowIcon.Bookmark.painter(),
                        ),
                        onClick = { offline = !offline },
                    ),
                    Item(
                        id = 2,
                        config = FinikCellConfig(
                            title = CatalogText.notifications,
                            subtitle = if (notifications) CatalogText.on else CatalogText.off,
                            icon = RowIcon.Bell.painter(),
                        ),
                        onClick = { notifications = !notifications },
                    ),
                    Item(
                        id = 3,
                        config = FinikCellConfig(
                            title = CatalogText.version,
                            subtitle = CatalogText.versionNumber,
                            icon = RowIcon.Info.painter(),
                        ),
                    ),
                ),
            ),
        )
        NextSection(CatalogText.variants)
        GroupVariants()
        EventGroup()
        PreviewGroup()
        NextSection(CatalogText.overrides)
        OfflineReadingGroup()
    }
}

@Composable
private fun GroupVariants() {
    var expanded by rememberSaveable { mutableStateOf(false) }
    GroupExample(
        Item(
            id = 1,
            config = FinikCellConfig(
                title = CatalogText.favorites,
                subtitle = if (expanded) CatalogText.count else null,
                icon = RowIcon.Heart.painter(),
                showChevron = true,
            ),
            onClick = { expanded = !expanded },
        ),
    )
    GroupExample(
        Item(
            id = 1,
            config = FinikCellConfig(
                title = CatalogText.unfinished,
                titleMaxLines = 3,
                subtitle = CatalogText.readingTime,
                icon = RowIcon.Book.painter(),
            ),
        ),
        Item(
            id = 2,
            config = FinikCellConfig(
                title = CatalogText.history,
                subtitle = CatalogText.historyDescription,
                icon = RowIcon.Clock.painter(),
            ),
        ),
    )
    GroupExample(
        Item(
            id = 1,
            config = FinikCellConfig(
                title = CatalogText.storage,
                subtitle = CatalogText.capacity,
                icon = RowIcon.Drive.painter(),
            ),
        ),
        Item(
            id = 2,
            config = FinikCellConfig(
                title = CatalogText.backups,
                icon = RowIcon.Cloud.painter(),
                label = FinikLabelConfig(text = CatalogText.on, tone = FinikLabelConfig.Tone.ACCENT, dot = true),
            ),
        ),
        Item(
            id = 3,
            config = FinikCellConfig(
                title = CatalogText.automaticDownloads,
                titleMaxLines = 3,
                subtitle = CatalogText.downloadDescription,
                icon = RowIcon.Download.painter(),
            ),
        ),
    )
}

@Composable
private fun EventGroup() {
    GroupExample(
        eventRow(
            id = 1,
            title = CatalogText.readingClub,
            details = CatalogText.readingClubDetails,
            icon = RowIcon.Book,
            label = FinikLabelConfig(CatalogText.new, tone = FinikLabelConfig.Tone.ACCENT, dot = true),
        ),
        eventRow(
            id = 2,
            title = CatalogText.designNight,
            details = CatalogText.designNightDetails,
            icon = RowIcon.Clock,
            label = FinikLabelConfig(CatalogText.spotsLeft, tone = FinikLabelConfig.Tone.WARNING),
        ),
        eventRow(
            id = 3,
            title = CatalogText.bookSwap,
            details = CatalogText.bookSwapDetails,
            icon = RowIcon.Heart,
            label = FinikLabelConfig(CatalogText.waitlist, variant = FinikLabelConfig.Variant.OUTLINE),
        ),
        caption = CatalogText.events,
    )
}

@Composable
private fun eventRow(id: Int, title: String, details: String, icon: RowIcon, label: FinikLabelConfig): Item {
    var saved by rememberSaveable { mutableStateOf(false) }
    return Item(
        id = id,
        config = FinikCellConfig(
            title = title,
            titleMaxLines = 3,
            subtitle = details,
            subtitleMaxLines = 5,
            icon = icon.painter(),
            label = if (saved) FinikLabelConfig(CatalogText.savedEvent, tone = FinikLabelConfig.Tone.ACCENT) else label,
            showChevron = true,
        ),
        onClick = { saved = !saved },
    )
}

@Composable
private fun PreviewGroup() {
    GroupExample(
        previewRow(1, CatalogText.syncTitle, CatalogText.syncPreview, RowIcon.Cloud),
        previewRow(2, CatalogText.highlightsTitle, CatalogText.highlightsPreview, RowIcon.Bookmark),
        previewRow(3, CatalogText.remindersTitle, CatalogText.remindersPreview, RowIcon.Bell),
        previewRow(4, CatalogText.downloadsTitle, CatalogText.downloadsPreview, RowIcon.Download),
        previewRow(5, CatalogText.restoreTitle, CatalogText.restorePreview, RowIcon.Drive),
        caption = CatalogText.previews,
    )
}

@Composable
private fun previewRow(id: Int, title: String, subtitle: String, icon: RowIcon): Item {
    var expanded by rememberSaveable { mutableStateOf(false) }
    val lines = if (expanded) Int.MAX_VALUE else 1
    return Item(
        id = id,
        config = FinikCellConfig(
            title = title,
            titleMaxLines = lines,
            subtitle = subtitle,
            subtitleMaxLines = lines,
            icon = icon.painter(),
            showChevron = true,
        ),
        onClick = { expanded = !expanded },
    )
}

@Composable
private fun GroupExample(vararg rows: Item, caption: String = CatalogText.cellCount(rows.size)) {
    Column(verticalArrangement = Arrangement.spacedBy(SizeTokens.Spacing7.getSize())) {
        SampleCaption(caption)
        FinikCellGroup(config = FinikCellGroupConfig(items = rows.toList()))
    }
}

@Composable
private fun OfflineReadingGroup() {
    val defaults = FinikCellGroupDefaults.style()
    val reading = FinikCellConfig(
        title = CatalogText.offlineReading,
        subtitle = CatalogText.offlineDescription,
        subtitleMaxLines = 10,
        icon = RowIcon.Book.painter(),
    )
    FinikCellGroup(
        config = FinikCellGroupConfig(items = listOf(Item(1, reading))),
        style = defaults.copy(
            cellStyle = defaults.cellStyle.copy(iconTint = ColorTokens.AccentForeground.getThemedColor()),
        ),
    )
}

/** Decorative 24-unit outlines. The group supplies the tint for every row. */
private enum class RowIcon(path: String) {
    Bookmark("M5 21V5Q5 3 7 3H17Q19 3 19 5V21L12 16Z"),
    Bell("M4 17H20L18 14V10A6 6 0 0 0 6 10V14ZM10 20Q12 22 14 20M12 2V4"),
    Info("M12 3A9 9 0 1 1 12 21A9 9 0 1 1 12 3ZM12 11V16M12 7.5V8"),
    Heart("M12 21L4 13C-2 7 6 -1 12 6C18 -1 26 7 20 13Z"),
    Book("M12 6Q7 3 2 5V19Q7 17 12 20Q17 17 22 19V5Q17 3 12 6V20"),
    Clock("M12 3A9 9 0 1 1 12 21A9 9 0 1 1 12 3ZM12 7V12L16 14"),
    Drive("M2 14L5 5H19L22 14V19H2ZM2 14H22M6 16.5H7"),
    Cloud("M7 19A5 5 0 0 1 6 9A7 7 0 0 1 19 10A4.5 4.5 0 0 1 18 19Z"),
    Download("M12 3V15M7 10L12 15L17 10M4 15V20H20V15"),
    ;

    private val vector = ImageVector.Builder(name, 24.dp, 24.dp, 24f, 24f)
        .addPath(
            pathData = addPathNodes(path),
            stroke = SolidColor(Color.Black),
            strokeLineWidth = 1.9f,
            strokeLineCap = StrokeCap.Round,
            strokeLineJoin = StrokeJoin.Round,
        )
        .build()

    @Composable
    fun painter() = rememberVectorPainter(vector)
}
