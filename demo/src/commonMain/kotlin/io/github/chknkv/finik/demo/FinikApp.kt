package io.github.chknkv.finik.demo

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.selection.selectableGroup
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicText
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.graphics.vector.rememberVectorPainter
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import io.github.chknkv.finik.demo.session.AppSession
import io.github.chknkv.finik.demo.session.AppTheme
import io.github.chknkv.finik.ui.cells.cell.FinikCell
import io.github.chknkv.finik.ui.cells.cell.FinikCellConfig
import io.github.chknkv.finik.ui.cells.cell.FinikCellDefaults
import io.github.chknkv.finik.ui.cells.cellgroup.FinikCellGroup
import io.github.chknkv.finik.ui.cells.cellgroup.FinikCellGroupConfig
import io.github.chknkv.finik.ui.cells.cellgroup.FinikCellGroupConfig.Item
import io.github.chknkv.finik.ui.cells.cellgroup.FinikCellGroupDefaults
import io.github.chknkv.finik.ui.controls.segmentedcontrol.FinikSegmentedControl
import io.github.chknkv.finik.ui.controls.segmentedcontrol.FinikSegmentedControlConfig
import io.github.chknkv.finik.ui.controls.segmentedcontrol.FinikSegmentedControlConfig.Option
import io.github.chknkv.finik.ui.controls.segmentedcontrol.FinikSegmentedControlDefaults
import io.github.chknkv.finik.ui.datadisplay.label.FinikLabel
import io.github.chknkv.finik.ui.datadisplay.label.FinikLabelConfig
import io.github.chknkv.finik.ui.datadisplay.label.FinikLabelDefaults
import io.github.chknkv.finik.ui.foundation.divider.FinikDivider
import io.github.chknkv.finik.ui.foundation.divider.FinikDividerConfig
import io.github.chknkv.finik.ui.foundation.divider.FinikDividerDefaults
import io.github.chknkv.finik.ui.foundation.icon.FinikIcon
import io.github.chknkv.finik.ui.foundation.icon.FinikIconConfig
import io.github.chknkv.finik.ui.foundation.icon.FinikIconDefaults
import io.github.chknkv.finik.ui.foundation.surface.FinikSurface
import io.github.chknkv.finik.ui.foundation.surface.FinikSurfaceConfig
import io.github.chknkv.finik.ui.foundation.surface.FinikSurfaceDefaults
import io.github.chknkv.finik.ui.overlays.infobubble.FinikInfoBubble
import io.github.chknkv.finik.ui.overlays.infobubble.FinikInfoBubbleConfig
import io.github.chknkv.finik.ui.overlays.infobubble.FinikInfoBubbleConfig.Align
import io.github.chknkv.finik.ui.overlays.infobubble.FinikInfoBubbleConfig.Side
import io.github.chknkv.finik.ui.overlays.infobubble.FinikInfoBubbleDefaults
import io.github.chknkv.finik.ui.theme.FinikComponentStyles
import io.github.chknkv.finik.ui.theme.FinikTheme
import io.github.chknkv.finik.ui.theme.config.ColorTokens
import io.github.chknkv.finik.ui.theme.config.SizeTokens
import io.github.chknkv.finik.ui.theme.config.TextStyles
import io.github.chknkv.finik.ui.theme.config.getSize
import io.github.chknkv.finik.ui.theme.config.getTextStyle
import io.github.chknkv.finik.ui.theme.config.getThemedColor

/** Hosts the Catalog and applies the saved appearance preference. */
@Composable
fun FinikApp() {
    val appTheme by AppSession.theme.collectAsState()

    FinikTheme(darkTheme = appTheme.toDarkThemeFlag()) {
        val contentColor = ColorTokens.TextPrimary.getThemedColor()
        val sectionGap = SizeTokens.ScreenSectionGap.getSize()

        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(ColorTokens.Background.getThemedColor())
                .safeDrawingPadding()
                .padding(horizontal = SizeTokens.ScreenPaddingHorizontal.getSize())
                .padding(top = sectionGap),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(sectionGap),
        ) {
            ThemePicker(
                selectedTheme = appTheme,
                contentColor = contentColor,
                onThemeSelected = AppSession::setTheme,
            )
            ComponentGallery(
                modifier = Modifier
                    .weight(1f)
                    .widthIn(max = 480.dp)
                    .fillMaxWidth()
                    .verticalScroll(rememberScrollState())
                    .padding(bottom = sectionGap),
            )
        }
    }
}

@Composable
private fun ComponentGallery(modifier: Modifier = Modifier) {
    val primaryColor = ColorTokens.TextPrimary.getThemedColor()
    val secondaryColor = ColorTokens.TextSecondary.getThemedColor()
    val sectionTitle = TextStyles.Title.getTextStyle().copy(color = primaryColor)
    val caption = TextStyles.Label.getTextStyle().copy(color = secondaryColor)
    val sampleGap = SizeTokens.Spacing8.getSize()

    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(SizeTokens.Spacing24.getSize()),
    ) {
        SegmentedControlSamples()
        InfoBubbleSamples()
        CellSamples()
        CellGroupSamples()
        SurfaceSamples()
        DividerSamples()
        IconSamples()

        BasicText(
            text = "FinikLabel",
            modifier = Modifier.semantics { heading() },
            style = TextStyles.Headline1.getTextStyle().copy(color = primaryColor),
        )

        FinikLabelConfig.Tone.entries.forEach { tone ->
            Column(verticalArrangement = Arrangement.spacedBy(sampleGap)) {
                BasicText(
                    text = tone.name.lowercase().replaceFirstChar { it.uppercase() },
                    modifier = Modifier.semantics { heading() },
                    style = sectionTitle,
                )
                Row(
                    horizontalArrangement = Arrangement.spacedBy(sampleGap),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    BasicText(text = "Dot only", style = caption)
                    FinikLabel(config = FinikLabelConfig(tone = tone))
                }

                FinikLabelConfig.Variant.entries.forEach { variant ->
                    BasicText(
                        text = variant.name.lowercase().replaceFirstChar { it.uppercase() },
                        style = caption,
                    )
                    FlowRow(
                        horizontalArrangement = Arrangement.spacedBy(sampleGap),
                        verticalArrangement = Arrangement.spacedBy(sampleGap),
                    ) {
                        val label = FinikLabelConfig(text = "Label", tone = tone, variant = variant)
                        val counter = label.copy(text = "12", isCounter = true)
                        FinikLabel(config = label)
                        FinikLabel(config = label.copy(dot = true))
                        FinikLabel(config = counter)
                        FinikLabel(config = counter.copy(dot = true))
                    }
                }
            }
        }

        Column(verticalArrangement = Arrangement.spacedBy(sampleGap)) {
            BasicText(
                text = "Style overrides",
                modifier = Modifier.semantics { heading() },
                style = sectionTitle,
            )
            LabelStyleSamples()
        }
    }
}

/** Shows custom dividers, a label before a chevron and a painter with its original colors. */
@Composable
private fun CellSamples() {
    var expanded by remember { mutableStateOf(false) }
    val bookmark = rememberVectorPainter(bookmarkIcon())
    Column {
        BasicText(
            text = "FinikCell",
            modifier = Modifier.semantics { heading() },
            style = TextStyles.Headline1.getTextStyle().copy(color = ColorTokens.TextPrimary.getThemedColor()),
        )
        FinikCell(config = FinikCellConfig(title = "Library"))
        FinikCell(
            config = FinikCellConfig(title = "Family plan"),
            style = FinikCellDefaults.style().copy(
                dividerColor = ColorTokens.Accent.getThemedColor(),
                dividerThickness = 2.dp,
            ),
        )
        FinikCell(
            config = FinikCellConfig(
                title = "Bookmarks",
                subtitle = if (expanded) "Design systems, Typography, Accessibility" else "3 saved articles",
                icon = bookmark,
                label = FinikLabelConfig(text = "New", tone = FinikLabelConfig.Tone.ACCENT),
                showChevron = true,
            ),
            onClick = { expanded = !expanded },
        )
        FinikCell(
            config = FinikCellConfig(
                title = "Original colors",
                subtitle = "A larger icon with the same badge size",
                icon = bookmark,
                divider = false,
            ),
            style = FinikCellDefaults.style().copy(iconSize = 24.dp, iconTint = Color.Unspecified),
        )
    }
}

/** Shows independent actions, a themed single row and a group with custom dividers. */
@Composable
private fun CellGroupSamples() {
    var offline by remember { mutableStateOf(false) }
    var notifications by remember { mutableStateOf(false) }
    val saved = FinikCellConfig(
        title = "Saved articles",
        subtitle = if (offline) "Available offline" else "Online only",
        icon = rememberVectorPainter(bookmarkIcon()),
        divider = false,
    )
    Column(verticalArrangement = Arrangement.spacedBy(SizeTokens.Spacing12.getSize())) {
        BasicText(
            text = "FinikCellGroup",
            modifier = Modifier.semantics { heading() },
            style = TextStyles.Headline1.getTextStyle().copy(color = ColorTokens.TextPrimary.getThemedColor()),
        )
        FinikCellGroup(
            config = FinikCellGroupConfig(
                items = listOf(
                    Item(1, saved, onClick = { offline = !offline }),
                    Item(
                        id = 2,
                        config = FinikCellConfig(
                            title = "Notifications",
                            subtitle = if (notifications) "On" else "Off",
                        ),
                        onClick = { notifications = !notifications },
                    ),
                    Item(3, FinikCellConfig(title = "Version", subtitle = "1.0")),
                ),
            ),
        )
        BasicText(
            text = "Style overrides",
            modifier = Modifier.semantics { heading() },
            style = TextStyles.Title.getTextStyle().copy(color = ColorTokens.TextPrimary.getThemedColor()),
        )
        FinikTheme(
            colors = mapOf(ColorTokens.NeutralTint to ColorTokens.AccentTint.getThemedColor()),
            components = FinikComponentStyles(
                cell = { it.copy(iconTint = ColorTokens.AccentForeground.getThemedColor()) },
                cellGroup = { it.copy(outlineColor = ColorTokens.Accent.getThemedColor()) },
            ),
        ) {
            FinikTheme(
                components = FinikComponentStyles(
                    cell = { it.copy(verticalPadding = SizeTokens.Spacing16.getSize()) },
                    cellGroup = { it.copy(shape = RoundedCornerShape(12.dp)) },
                ),
            ) {
                FinikCellGroup(
                    config = FinikCellGroupConfig(items = listOf(Item(1, saved))),
                    style = FinikCellGroupDefaults.style().copy(outlineWidth = 2.dp),
                )
            }
        }
        val defaults = FinikCellGroupDefaults.style()
        FinikCellGroup(
            config = FinikCellGroupConfig(
                items = listOf(
                    Item(1, FinikCellConfig(title = "Storage", subtitle = "2 GB")),
                    Item(
                        id = 2,
                        config = FinikCellConfig(
                            title = "Backups",
                            label = FinikLabelConfig(text = "On", tone = FinikLabelConfig.Tone.ACCENT, dot = true),
                        ),
                    ),
                ),
            ),
            style = defaults.copy(
                outlineWidth = 2.dp,
                cellStyle = defaults.cellStyle.copy(dividerThickness = 2.dp),
            ),
        )
    }
}

/** Compares a compact surface with a full-width card whose action reaches the bottom edge. */
@Composable
private fun SurfaceSamples() {
    val primary = ColorTokens.TextPrimary.getThemedColor()
    val title = TextStyles.Title.getTextStyle().copy(color = primary)
    Column(verticalArrangement = Arrangement.spacedBy(SizeTokens.Spacing12.getSize())) {
        BasicText(
            text = "FinikSurface",
            modifier = Modifier.semantics { heading() },
            style = TextStyles.Headline1.getTextStyle().copy(color = primary),
        )
        FinikSurface {
            BasicText(text = "Rest day", style = title)
        }
        BasicText(
            text = "Style overrides",
            modifier = Modifier.semantics { heading() },
            style = title,
        )
        FinikTheme(
            colors = mapOf(ColorTokens.Surface to ColorTokens.AccentTint.getThemedColor()),
            components = FinikComponentStyles(
                surface = { it.copy(outlineColor = ColorTokens.Accent.getThemedColor()) },
            ),
        ) {
            FinikTheme(
                components = FinikComponentStyles(
                    surface = { it.copy(shape = RoundedCornerShape(16.dp)) },
                ),
            ) {
                val noPadding = SizeTokens.Spacing0.getSize()
                FinikSurface(
                    modifier = Modifier.fillMaxWidth(),
                    style = FinikSurfaceDefaults.style().copy(
                        horizontalPadding = noPadding,
                        verticalPadding = noPadding,
                        outlineWidth = 2.dp,
                    ),
                ) {
                    WeeklyGoal()
                }
            }
        }
    }
}

/** Keeps the progress and the button action local to the sample. */
@Composable
private fun WeeklyGoal() {
    var workouts by remember { mutableIntStateOf(5) }
    val goal = 7
    val padding = SizeTokens.Spacing16.getSize()
    Column {
        Column(
            modifier = Modifier.padding(padding),
            verticalArrangement = Arrangement.spacedBy(SizeTokens.Spacing8.getSize()),
        ) {
            BasicText(
                text = "Weekly goal",
                style = TextStyles.Title.getTextStyle().copy(color = ColorTokens.TextPrimary.getThemedColor()),
            )
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(SizeTokens.Spacing8.getSize())
                    .clip(RoundedCornerShape(50))
                    .background(ColorTokens.Divider.getThemedColor()),
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth(workouts.toFloat() / goal)
                        .height(SizeTokens.Spacing8.getSize())
                        .background(ColorTokens.Accent.getThemedColor()),
                )
            }
            BasicText(
                text = "$workouts of $goal workouts",
                style = TextStyles.BodySmall.getTextStyle().copy(color = ColorTokens.TextSecondary.getThemedColor()),
            )
        }
        BasicText(
            text = if (workouts == goal) "Reset week" else "Log workout",
            modifier = Modifier
                .fillMaxWidth()
                .background(ColorTokens.Background.getThemedColor())
                .clickable(role = Role.Button) { workouts = if (workouts == goal) 0 else workouts + 1 }
                .padding(padding),
            style = TextStyles.ButtonSmall.getTextStyle().copy(
                color = ColorTokens.AccentForeground.getThemedColor(),
                textAlign = TextAlign.Center,
            ),
        )
    }
}

/** Compares full-width and text-aligned separators with three shorter lines. */
@Composable
private fun DividerSamples() {
    val primary = ColorTokens.TextPrimary.getThemedColor()
    val bookmark = rememberVectorPainter(bookmarkIcon())
    val cellStyle = FinikCellDefaults.style().copy(horizontalPadding = SizeTokens.Spacing0.getSize())
    val textInset = cellStyle.iconBadgeSize + cellStyle.iconEndPadding + cellStyle.slotGap
    Column(verticalArrangement = Arrangement.spacedBy(SizeTokens.Spacing12.getSize())) {
        BasicText(
            text = "FinikDivider",
            modifier = Modifier.semantics { heading() },
            style = TextStyles.Headline1.getTextStyle().copy(color = primary),
        )
        FinikSurface(
            config = FinikSurfaceConfig(showOutline = false),
            style = FinikSurfaceDefaults.style().copy(verticalPadding = SizeTokens.Spacing4.getSize()),
        ) {
            Column {
                FinikCell(config = FinikCellConfig(title = "Library", divider = false), style = cellStyle)
                FinikDivider()
                FinikCell(
                    config = FinikCellConfig(title = "Reading list", icon = bookmark, divider = false),
                    style = cellStyle,
                )
                FinikDivider(modifier = Modifier.padding(start = textInset))
                FinikCell(
                    config = FinikCellConfig(title = "Favorites", icon = bookmark, divider = false),
                    style = cellStyle,
                )
            }
        }
        BasicText(
            text = "Style overrides",
            modifier = Modifier.semantics { heading() },
            style = TextStyles.Title.getTextStyle().copy(color = primary),
        )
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

/** Shows size, tint, aspect ratio and background overrides for caller-owned images. */
@Composable
private fun IconSamples() {
    val primary = ColorTokens.TextPrimary.getThemedColor()
    val gap = SizeTokens.Spacing12.getSize()
    val heart = remember { heartIcon() }
    val bookmark = FinikIconConfig(painter = rememberVectorPainter(bookmarkIcon()))
    Column(verticalArrangement = Arrangement.spacedBy(gap)) {
        BasicText(
            text = "FinikIcon",
            modifier = Modifier.semantics { heading() },
            style = TextStyles.Headline1.getTextStyle().copy(color = primary),
        )
        FlowRow(
            horizontalArrangement = Arrangement.spacedBy(gap),
            verticalArrangement = Arrangement.spacedBy(gap),
            itemVerticalAlignment = Alignment.CenterVertically,
        ) {
            listOf(
                FinikIconConfig.Size.EXTRA_SMALL to FinikIconConfig.Tone.SECONDARY,
                FinikIconConfig.Size.SMALL to FinikIconConfig.Tone.PRIMARY,
                FinikIconConfig.Size.MEDIUM to FinikIconConfig.Tone.ACCENT,
                FinikIconConfig.Size.LARGE to FinikIconConfig.Tone.WARNING,
                FinikIconConfig.Size.EXTRA_LARGE to FinikIconConfig.Tone.DANGER,
            ).forEach { (size, tone) ->
                FinikIcon(
                    config = FinikIconConfig(painter = rememberVectorPainter(heart), size = size, tone = tone),
                )
            }
        }
        Row(
            horizontalArrangement = Arrangement.spacedBy(gap),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            FinikIcon(config = bookmark)
            BasicText(text = "Bookmarks", style = TextStyles.BodySmall.getTextStyle().copy(color = primary))
        }
        val title = TextStyles.Title.getTextStyle().copy(color = primary)
        BasicText(text = "Tones", modifier = Modifier.semantics { heading() }, style = title)
        FlowRow(
            horizontalArrangement = Arrangement.spacedBy(gap),
            verticalArrangement = Arrangement.spacedBy(gap),
        ) {
            FinikIconConfig.Tone.entries.forEach { tone ->
                FinikIcon(config = bookmark.copy(showBackground = true, tone = tone))
            }
        }
        BasicText(text = "Background shapes", modifier = Modifier.semantics { heading() }, style = title)
        FlowRow(
            horizontalArrangement = Arrangement.spacedBy(gap),
            verticalArrangement = Arrangement.spacedBy(gap),
        ) {
            FinikIconConfig.BackgroundShape.entries.forEach { shape ->
                FinikIcon(
                    config = bookmark.copy(
                        showBackground = true,
                        tone = FinikIconConfig.Tone.SUCCESS,
                        backgroundShape = shape,
                    ),
                )
            }
        }
        BasicText(
            text = "Style overrides",
            modifier = Modifier.semantics { heading() },
            style = title,
        )
        FlowRow(
            horizontalArrangement = Arrangement.spacedBy(gap),
            verticalArrangement = Arrangement.spacedBy(gap),
            itemVerticalAlignment = Alignment.CenterVertically,
        ) {
            FinikIcon(config = bookmark.copy(showBackground = true))
            FinikTheme(
                colors = mapOf(ColorTokens.NeutralTint to ColorTokens.AccentTint.getThemedColor()),
                components = FinikComponentStyles(icon = { it.copy(backgroundShape = RoundedCornerShape(12.dp)) }),
            ) {
                FinikTheme(components = FinikComponentStyles(icon = { it.copy(backgroundSize = 48.dp) })) {
                    FinikIcon(config = bookmark.copy(showBackground = true))
                    FinikIcon(
                        config = bookmark.copy(showBackground = true),
                        style = FinikIconDefaults.style().copy(tint = Color.Unspecified),
                    )
                }
            }
            FinikIcon(
                config = FinikIconConfig(
                    painter = rememberVectorPainter(remember { batteryIcon() }),
                    contentDescription = "Battery full",
                    size = FinikIconConfig.Size.EXTRA_LARGE,
                ),
            )
        }
    }
}

/** Square outline used to compare icon sizes and tints. */
private fun heartIcon(): ImageVector =
    ImageVector.Builder("Heart", 24.dp, 24.dp, 24f, 24f).apply {
        path(stroke = SolidColor(Color.Black), strokeLineWidth = 2f) {
            moveTo(12f, 21f)
            lineTo(3.5f, 12.5f)
            curveTo(-2f, 6f, 6f, -1f, 12f, 6f)
            curveTo(18f, -1f, 26f, 6f, 20.5f, 12.5f)
            close()
        }
    }.build()

/** A wide image for checking that a square icon slot preserves proportions. */
private fun batteryIcon(): ImageVector =
    ImageVector.Builder("Battery", 24.dp, 12.dp, 24f, 12f).apply {
        path(fill = SolidColor(Color.Black)) {
            moveTo(0f, 0f)
            lineTo(21f, 0f)
            lineTo(21f, 4f)
            lineTo(24f, 4f)
            lineTo(24f, 8f)
            lineTo(21f, 8f)
            lineTo(21f, 12f)
            lineTo(0f, 12f)
            close()
        }
    }.build()

/** Builds a two-tone sample image from the current palette. */
@Composable
private fun bookmarkIcon(): ImageVector {
    val primary = ColorTokens.AccentForeground.getThemedColor()
    val secondary = ColorTokens.WarningForeground.getThemedColor()
    return remember(primary, secondary) {
        ImageVector.Builder("Bookmark", 24.dp, 24.dp, 24f, 24f).apply {
            path(fill = SolidColor(primary)) {
                moveTo(5f, 2f)
                lineTo(19f, 2f)
                lineTo(19f, 22f)
                lineTo(12f, 17f)
                lineTo(5f, 22f)
                close()
            }
            path(fill = SolidColor(secondary)) {
                moveTo(5f, 2f)
                lineTo(19f, 2f)
                lineTo(19f, 7f)
                lineTo(5f, 7f)
                close()
            }
        }.build()
    }
}

/** Demonstrates independent selections with default and nested style overrides. */
@Composable
private fun SegmentedControlSamples() {
    var language by remember { mutableIntStateOf(1) }
    var period by remember { mutableIntStateOf(7) }
    val languages = remember {
        FinikSegmentedControlConfig("Language", listOf(Option(1, "English"), Option(2, "Русский")))
    }
    val periods = remember {
        FinikSegmentedControlConfig("Period", listOf(Option(1, "Day"), Option(7, "Week"), Option(30, "Month")))
    }

    Column(verticalArrangement = Arrangement.spacedBy(SizeTokens.Spacing12.getSize())) {
        BasicText(
            text = "FinikSegmentedControl",
            modifier = Modifier.semantics { heading() },
            style = TextStyles.Headline1.getTextStyle().copy(color = ColorTokens.TextPrimary.getThemedColor()),
        )
        FinikSegmentedControl(
            config = languages,
            selectedId = language,
            onSelectedChange = { language = it },
        )
        BasicText(
            text = "Style overrides",
            modifier = Modifier.semantics { heading() },
            style = TextStyles.Title.getTextStyle().copy(color = ColorTokens.TextPrimary.getThemedColor()),
        )
        FinikTheme(
            colors = mapOf(
                ColorTokens.AccentTint to ColorTokens.WarningTint.getThemedColor(),
                ColorTokens.AccentForeground to ColorTokens.WarningForeground.getThemedColor(),
            ),
            components = FinikComponentStyles(
                segmentedControl = { it.copy(segmentInset = 3.dp) },
            ),
        ) {
            FinikTheme(
                components = FinikComponentStyles(
                    segmentedControl = { style ->
                        val radius = 16.dp
                        style.copy(
                            shape = RoundedCornerShape(radius),
                            segmentShape = RoundedCornerShape(radius - style.segmentInset),
                        )
                    },
                ),
            ) {
                FinikSegmentedControl(
                    config = periods,
                    selectedId = period,
                    onSelectedChange = { period = it },
                    style = FinikSegmentedControlDefaults.style().copy(minHeight = 48.dp),
                )
            }
        }
    }
}

/** Keeps one active hint while letting outside taps open a different sample. */
@Composable
private fun InfoBubbleSamples() {
    var active by remember { mutableStateOf<String?>(null) }
    val gap = SizeTokens.Spacing8.getSize()
    val rowGap = SizeTokens.Spacing24.getSize()
    Column(verticalArrangement = Arrangement.spacedBy(rowGap)) {
        BasicText(
            text = "FinikInfoBubble",
            modifier = Modifier.semantics { heading() },
            style = TextStyles.Headline1.getTextStyle().copy(color = ColorTokens.TextPrimary.getThemedColor()),
        )
        Row(horizontalArrangement = Arrangement.spacedBy(gap)) {
            FinikInfoBubble(
                config = FinikInfoBubbleConfig(
                    title = "Export unavailable",
                    subtitle = "Select at least one file to export.",
                    dismissActionLabel = "Close hint",
                    align = Align.START,
                ),
                visible = active == "Export",
                onDismiss = { if (active == "Export") active = null },
                modifier = Modifier.weight(1f),
            ) {
                BubbleTrigger("Export") { active = "Export" }
            }
            FinikTheme(
                components = FinikComponentStyles(
                    infoBubble = { it.copy(shape = RoundedCornerShape(SizeTokens.Spacing8.getSize())) },
                ),
            ) {
                FinikInfoBubble(
                    config = FinikInfoBubbleConfig(
                        title = "Custom style",
                        subtitle = "The theme sets the shape. This hint overrides its padding.",
                        dismissActionLabel = "Close hint",
                        align = Align.END,
                    ),
                    visible = active == "Custom",
                    onDismiss = { if (active == "Custom") active = null },
                    modifier = Modifier.weight(1f),
                    style = FinikInfoBubbleDefaults.style().copy(horizontalPadding = SizeTokens.Spacing24.getSize()),
                ) {
                    BubbleTrigger("Custom style") { active = "Custom" }
                }
            }
        }
        BasicText(
            text = "Preferred side",
            style = TextStyles.Label.getTextStyle().copy(color = ColorTokens.TextSecondary.getThemedColor()),
        )
        Row(horizontalArrangement = Arrangement.spacedBy(gap)) {
            // Keep horizontal anchors away from the edge they point toward.
            listOf(Side.TOP, Side.RIGHT, Side.LEFT, Side.BOTTOM).forEach { side ->
                val name = side.name.lowercase().replaceFirstChar { it.uppercase() }
                FinikInfoBubble(
                    config = FinikInfoBubbleConfig(
                        title = "Hint",
                        subtitle = "Tap to close",
                        dismissActionLabel = "Close hint",
                        side = side,
                    ),
                    visible = active == name,
                    onDismiss = { if (active == name) active = null },
                    modifier = Modifier.weight(1f),
                ) {
                    BubbleTrigger(name) { active = name }
                }
            }
        }
    }
}

@Composable
private fun BubbleTrigger(text: String, onClick: () -> Unit) {
    val shape = RoundedCornerShape(SizeTokens.Spacing12.getSize())
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .clip(shape)
            .background(ColorTokens.Surface.getThemedColor())
            .border(SizeTokens.StrokeWidthThin.getSize(), ColorTokens.Divider.getThemedColor(), shape)
            .clickable(role = Role.Button, onClick = onClick)
            .padding(horizontal = SizeTokens.Spacing4.getSize(), vertical = SizeTokens.Spacing16.getSize()),
        contentAlignment = Alignment.Center,
    ) {
        BasicText(
            text = text,
            style = TextStyles.ButtonSmall.getTextStyle().copy(color = ColorTokens.TextPrimary.getThemedColor()),
        )
    }
}

@Composable
private fun LabelStyleSamples() {
    val label = FinikLabelConfig(text = "Default", tone = FinikLabelConfig.Tone.ACCENT, dot = true)
    val gap = SizeTokens.Spacing8.getSize()
    FlowRow(
        horizontalArrangement = Arrangement.spacedBy(gap),
        verticalArrangement = Arrangement.spacedBy(gap),
    ) {
        FinikLabel(config = label)
        FinikTheme(
            colors = mapOf(
                ColorTokens.Accent to ColorTokens.Warning.getThemedColor(),
                ColorTokens.AccentTint to ColorTokens.WarningTint.getThemedColor(),
                ColorTokens.AccentForeground to ColorTokens.WarningForeground.getThemedColor(),
            ),
            sizes = mapOf(SizeTokens.Spacing9 to SizeTokens.Spacing12.getSize()),
            textStyles = mapOf(TextStyles.StatusLabel to TextStyles.Label.getTextStyle()),
        ) {
            FinikLabel(config = label.copy(text = "Tokens"))
            FinikTheme(
                components = FinikComponentStyles(
                    label = { style ->
                        style.copy(
                            shape = RoundedCornerShape(SizeTokens.Spacing4.getSize()),
                            horizontalPadding = SizeTokens.Spacing16.getSize(),
                        )
                    },
                ),
            ) {
                FinikLabel(config = label.copy(text = "Component"))
                FinikLabel(
                    config = label.copy(text = "Instance"),
                    style = FinikLabelDefaults.style(label.tone).copy(
                        horizontalPadding = SizeTokens.Spacing6.getSize(),
                    ),
                )
            }
        }
    }
}

@Composable
private fun ThemePicker(
    selectedTheme: AppTheme,
    contentColor: Color,
    onThemeSelected: (AppTheme) -> Unit,
) {
    val shape = RoundedCornerShape(12.dp)
    val surface = ColorTokens.Surface.getThemedColor()
    val divider = ColorTokens.Divider.getThemedColor()

    Column(
        modifier = Modifier.widthIn(max = 360.dp).fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(SizeTokens.ScreenSectionGap.getSize()),
    ) {
        BasicText(
            text = "Appearance",
            style = TextStyle(color = contentColor, fontSize = 20.sp, fontWeight = FontWeight.SemiBold),
        )
        Row(
            modifier = Modifier.fillMaxWidth().selectableGroup(),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            AppTheme.entries.forEach { option ->
                val selected = option == selectedTheme
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .clip(shape)
                        .background(surface)
                        .border(1.dp, if (selected) contentColor else divider, shape)
                        .selectable(
                            selected = selected,
                            role = Role.RadioButton,
                            onClick = { onThemeSelected(option) },
                        )
                        .heightIn(min = 48.dp)
                        .padding(vertical = 8.dp, horizontal = 4.dp),
                    contentAlignment = Alignment.Center,
                ) {
                    BasicText(
                        text = option.appearanceLabel,
                        style = TextStyle(color = contentColor, fontSize = 14.sp, textAlign = TextAlign.Center),
                    )
                }
            }
        }
    }
}

private val AppTheme.appearanceLabel: String
    get() = when (this) {
        AppTheme.SYSTEM -> "System"
        AppTheme.LIGHT -> "Light"
        AppTheme.DARK -> "Dark"
    }

/** Maps the Catalog's appearance preference to the Compose and iOS theme override. */
internal fun AppTheme.toDarkThemeFlag(): Boolean? = when (this) {
    AppTheme.SYSTEM -> null
    AppTheme.LIGHT -> false
    AppTheme.DARK -> true
}
