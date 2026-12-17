package io.github.chknkv.finik.ui.cells.cell

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.LocalIndication
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsFocusedAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.text.BasicText
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawWithContent
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.isSpecified
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import androidx.compose.ui.layout.layout
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.LayoutDirection
import io.github.chknkv.finik.ui.datadisplay.label.FinikLabel
import io.github.chknkv.finik.ui.foundation.divider.FinikDivider
import io.github.chknkv.finik.ui.foundation.divider.FinikDividerStyle

/**
 * Displays a full-width information or action row. The text and optional leading badge
 * share a top inset. The chevron points toward the end of the row in either layout direction.
 *
 * ```kotlin
 * import androidx.compose.runtime.Composable
 * import io.github.chknkv.finik.ui.cells.cell.FinikCell
 * import io.github.chknkv.finik.ui.cells.cell.FinikCellConfig
 * import io.github.chknkv.finik.ui.datadisplay.label.FinikLabelConfig
 *
 * @Composable
 * fun AccountRow(openAccount: () -> Unit) {
 *     FinikCell(
 *         config = FinikCellConfig(
 *             title = "Account",
 *             subtitle = "Profile and security",
 *             label = FinikLabelConfig(text = "Pro", tone = FinikLabelConfig.Tone.ACCENT),
 *             showChevron = true,
 *         ),
 *         onClick = openAccount,
 *     )
 * }
 * ```
 *
 * Customize the divider for one row without changing other rows.
 *
 * ```kotlin
 * import androidx.compose.runtime.Composable
 * import androidx.compose.ui.unit.dp
 * import io.github.chknkv.finik.ui.cells.cell.FinikCell
 * import io.github.chknkv.finik.ui.cells.cell.FinikCellConfig
 * import io.github.chknkv.finik.ui.cells.cell.FinikCellDefaults
 * import io.github.chknkv.finik.ui.theme.config.ColorTokens
 * import io.github.chknkv.finik.ui.theme.config.getThemedColor
 *
 * @Composable
 * fun PlanRow() {
 *     FinikCell(
 *         config = FinikCellConfig(title = "Family plan"),
 *         style = FinikCellDefaults.style().copy(
 *             dividerColor = ColorTokens.Accent.getThemedColor(),
 *             dividerThickness = 2.dp,
 *         ),
 *     )
 * }
 * ```
 *
 * @param config Text, optional leading image and label, line limits, chevron and divider visibility.
 * @param modifier Applied to the root of the row.
 * @param style Complete appearance. Defaults to [FinikCellDefaults.style] in the current theme.
 * @param onClick Action invoked when the row is activated. The default null value makes the
 * row static, even when the chevron is visible.
 */
@Composable
fun FinikCell(
    config: FinikCellConfig,
    modifier: Modifier = Modifier,
    style: FinikCellStyle = FinikCellDefaults.style(),
    onClick: (() -> Unit)? = null,
) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .widthIn(min = style.minTouchSize)
            .then(cellInteraction(style, onClick)),
    ) {
        val bottomPadding = if (config.divider) {
            style.verticalPadding + style.dividerThickness
        } else {
            style.verticalPadding
        }
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .heightIn(min = style.minTouchSize)
                .padding(
                    start = style.horizontalPadding,
                    end = style.horizontalPadding,
                    top = style.verticalPadding,
                    bottom = bottomPadding,
                ),
            horizontalArrangement = Arrangement.spacedBy(style.slotGap),
            verticalAlignment = if (config.icon == null) Alignment.CenterVertically else Alignment.Top,
        ) {
            config.icon?.let { CellIcon(it, style) }
            CellText(config, style, Modifier.weight(1f))
            config.label?.let { label ->
                FinikLabel(
                    config = label,
                    modifier = Modifier.align(Alignment.CenterVertically).layout { measurable, constraints ->
                        val limit = if (constraints.hasBoundedWidth) constraints.maxWidth / 2 else constraints.maxWidth
                        val placeable = measurable.measure(constraints.copy(maxWidth = limit))
                        layout(placeable.width, placeable.height) { placeable.placeRelative(0, 0) }
                    },
                )
            }
            if (config.showChevron) {
                CellChevron(style, Modifier.align(Alignment.CenterVertically))
            }
        }
        if (config.divider) {
            FinikDivider(
                modifier = Modifier.align(Alignment.BottomCenter),
                style = FinikDividerStyle(color = style.dividerColor, thickness = style.dividerThickness),
            )
        }
    }
}

/**
 * Displays the title and optional supporting text with independent line limits.
 *
 * @param config Content and line limits for both text blocks.
 * @param style Resolved text colors, typography and spacing.
 * @param modifier Allocates the remaining row width to the text.
 */
@Composable
private fun CellText(config: FinikCellConfig, style: FinikCellStyle, modifier: Modifier) {
    Column(modifier = modifier, verticalArrangement = Arrangement.spacedBy(style.textGap)) {
        BasicText(
            text = config.title,
            style = style.titleTextStyle.copy(color = style.titleColor),
            maxLines = config.titleMaxLines,
            overflow = TextOverflow.Ellipsis,
        )
        config.subtitle?.let { subtitle ->
            BasicText(
                text = subtitle,
                style = style.subtitleTextStyle.copy(color = style.subtitleColor),
                maxLines = config.subtitleMaxLines,
                overflow = TextOverflow.Ellipsis,
            )
        }
    }
}

/**
 * Centers the decorative leading image in its badge.
 *
 * @param icon Caller-provided painter.
 * @param style Badge appearance, image size, tint and trailing space.
 */
@Composable
private fun CellIcon(icon: Painter, style: FinikCellStyle) {
    Box(
        modifier = Modifier
            .padding(end = style.iconEndPadding)
            .size(style.iconBadgeSize)
            .background(style.iconBackgroundColor, style.iconShape),
        contentAlignment = Alignment.Center,
    ) {
        Image(
            painter = icon,
            contentDescription = null,
            modifier = Modifier.size(style.iconSize),
            colorFilter = if (style.iconTint.isSpecified) ColorFilter.tint(style.iconTint) else null,
        )
    }
}

/**
 * Draws a decorative chevron that mirrors in right-to-left layouts.
 *
 * @param style Resolved color and size of the chevron.
 * @param modifier Positions the chevron within the row.
 */
@Composable
private fun CellChevron(style: FinikCellStyle, modifier: Modifier) {
    Canvas(modifier = modifier.size(style.chevronSize)) {
        val direction = if (layoutDirection == LayoutDirection.Rtl) -1f else 1f
        val dx = direction * size.width / 8
        val dy = size.height / 4
        val tip = Offset(center.x + dx, center.y)
        val stroke = size.minDimension * 0.075f
        drawLine(style.chevronColor, Offset(center.x - dx, center.y - dy), tip, stroke, StrokeCap.Round)
        drawLine(style.chevronColor, Offset(center.x - dx, center.y + dy), tip, stroke, StrokeCap.Round)
    }
}

/**
 * Merges static content or adds button semantics, press feedback and a keyboard focus ring.
 *
 * @param style Resolved focus ring geometry and color.
 * @param onClick Action to perform after haptic feedback, or null for a static row.
 */
@Composable
private fun cellInteraction(style: FinikCellStyle, onClick: (() -> Unit)?): Modifier {
    if (onClick == null) return Modifier.semantics(mergeDescendants = true) {}

    val interactions = remember { MutableInteractionSource() }
    val focused by interactions.collectIsFocusedAsState()
    val haptics = LocalHapticFeedback.current
    return Modifier
        .drawWithContent {
            drawContent()
            if (!focused) return@drawWithContent

            val stroke = style.focusRingWidth.toPx()
            val inset = style.focusRingInset.toPx() + stroke / 2
            val width = size.width - 2 * inset
            val height = size.height - 2 * inset
            if (width > 0f && height > 0f) {
                drawRoundRect(
                    color = style.focusRingColor,
                    topLeft = Offset(inset, inset),
                    size = Size(width, height),
                    cornerRadius = CornerRadius((style.focusRingRadius.toPx() - stroke / 2).coerceAtLeast(0f)),
                    style = Stroke(stroke),
                )
            }
        }
        .clickable(
            interactionSource = interactions,
            indication = LocalIndication.current,
            role = Role.Button,
            onClick = {
                haptics.performHapticFeedback(HapticFeedbackType.VirtualKey)
                onClick()
            },
        )
}
