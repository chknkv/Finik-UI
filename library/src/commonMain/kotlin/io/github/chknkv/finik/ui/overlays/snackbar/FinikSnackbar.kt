
package io.github.chknkv.finik.ui.overlays.snackbar

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.sizeIn
import androidx.compose.foundation.text.BasicText
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.layout.Layout
import androidx.compose.ui.semantics.LiveRegionMode
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.liveRegion
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.constrainHeight
import androidx.compose.ui.unit.constrainWidth
import io.github.chknkv.finik.ui.foundation.icon.FinikIcon
import io.github.chknkv.finik.ui.foundation.icon.FinikIconConfig
import io.github.chknkv.finik.ui.foundation.surface.FinikSurface
import io.github.chknkv.finik.ui.foundation.surface.FinikSurfaceConfig

/**
 * Displays one message. The caller owns visibility and handles each button. Use
 * [io.github.chknkv.finik.ui.overlays.snackbarhost.FinikSnackbarHost] for timed messages.
 * Controls move below the message when there is too little space beside it.
 *
 * ```kotlin
 * import androidx.compose.runtime.Composable
 * import androidx.compose.ui.unit.dp
 * import io.github.chknkv.finik.ui.overlays.snackbar.FinikSnackbar
 * import io.github.chknkv.finik.ui.overlays.snackbar.FinikSnackbarConfig
 * import io.github.chknkv.finik.ui.overlays.snackbar.FinikSnackbarDefaults
 *
 * @Composable
 * fun SavedMessage() {
 *     FinikSnackbar(config = FinikSnackbarConfig(title = "Saved"))
 * }
 *
 * @Composable
 * fun RemovedMessage(undo: () -> Unit) {
 *     FinikSnackbar(
 *         config = FinikSnackbarConfig(title = "Bookmark removed", actionLabel = "Undo"),
 *         style = FinikSnackbarDefaults.style().copy(contentGap = 16.dp),
 *         onAction = undo,
 *     )
 * }
 * ```
 *
 * @param config Content and optional control labels.
 * @param modifier Applied to the surface root.
 * @param style Resolved appearance. Defaults to [FinikSnackbarDefaults.style].
 * @param onAction Required when [FinikSnackbarConfig.actionLabel] is present.
 * @param onDismiss Required when [FinikSnackbarConfig.closeContentDescription] is present.
 */
@Composable
fun FinikSnackbar(
    config: FinikSnackbarConfig,
    modifier: Modifier = Modifier,
    style: FinikSnackbarStyle = FinikSnackbarDefaults.style(),
    onAction: (() -> Unit)? = null,
    onDismiss: (() -> Unit)? = null,
) {
    FinikSurface(
        config = FinikSurfaceConfig(showOutline = false),
        modifier = modifier,
        style = style.surfaceStyle,
    ) {
        Layout(
            modifier = Modifier.fillMaxWidth(),
            content = {
                Message(config, style)
                Row(verticalAlignment = Alignment.CenterVertically) {
                    if (config.actionLabel != null) {
                        Box(
                            modifier = Modifier.weight(1f, fill = false)
                                .sizeIn(minWidth = style.controlSize, minHeight = style.controlSize)
                                .clickable(
                                    interactionSource = null,
                                    indication = null,
                                    role = Role.Button,
                                    onClick = requireNotNull(onAction),
                                ),
                            contentAlignment = Alignment.Center,
                        ) {
                            BasicText(config.actionLabel, style = style.actionStyle)
                        }
                    }
                    if (config.closeContentDescription != null) {
                        CloseButton(config.closeContentDescription, style, requireNotNull(onDismiss))
                    }
                }
            },
        ) { children, constraints ->
            val loose = constraints.copy(minWidth = 0, minHeight = 0)
            val controls = children[1].measure(loose)
            val gap = style.contentGap.roundToPx()
            val reserved = if (controls.width == 0) 0 else controls.width + gap
            val leading = if (config.icon == null) 0 else style.iconStyle.iconSize.roundToPx() + gap
            val minText = (style.minMessageWidth * fontScale.coerceAtLeast(1f)).roundToPx()
            val stacked = reserved > 0 && constraints.maxWidth - reserved - leading < minText
            val message = children[0].measure(
                when {
                    stacked && loose.hasBoundedHeight -> loose.copy(maxHeight = loose.maxHeight - controls.height)
                    !stacked && loose.hasBoundedWidth -> loose.copy(maxWidth = loose.maxWidth - reserved)
                    else -> loose
                },
            )
            val width = constraints.constrainWidth(
                if (stacked) maxOf(message.width, controls.width) else message.width + reserved,
            )
            val height = constraints.constrainHeight(
                if (stacked) message.height + controls.height else maxOf(message.height, controls.height),
            )
            layout(width, height) {
                message.placeRelative(0, if (stacked) 0 else (height - message.height) / 2)
                val controlsY = if (stacked) message.height else (height - controls.height) / 2
                controls.placeRelative(width - controls.width, controlsY)
            }
        }
    }
}

/**
 * Groups the text as one accessible message, separate from its controls.
 *
 * @param config Localized message and optional image.
 * @param style Resolved image, typography and spacing.
 */
@Composable
private fun Message(config: FinikSnackbarConfig, style: FinikSnackbarStyle) {
    Row(
        modifier = Modifier.padding(vertical = style.textPadding)
            .semantics(mergeDescendants = true) { liveRegion = LiveRegionMode.Polite },
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(style.contentGap),
    ) {
        if (config.icon != null) {
            FinikIcon(config = FinikIconConfig(painter = config.icon), style = style.iconStyle)
        }
        Column(verticalArrangement = Arrangement.spacedBy(style.textGap)) {
            BasicText(config.title, style = style.titleStyle)
            if (!config.subtitle.isNullOrBlank()) {
                BasicText(config.subtitle, style = style.subtitleStyle)
            }
        }
    }
}

/**
 * Draws a decorative cross inside a labeled touch target.
 *
 * @param label Localized accessibility label.
 * @param style Resolved dimensions and stroke color.
 * @param onDismiss Called when the user closes the message.
 */
@Composable
private fun CloseButton(label: String, style: FinikSnackbarStyle, onDismiss: () -> Unit) {
    Box(
        modifier = Modifier.size(style.controlSize)
            .semantics { contentDescription = label }
            .clickable(
                interactionSource = null,
                indication = null,
                role = Role.Button,
                onClick = onDismiss,
            ),
        contentAlignment = Alignment.Center,
    ) {
        Canvas(Modifier.size(style.closeSize)) {
            val stroke = style.closeStrokeWidth.toPx()
            drawLine(style.closeColor, Offset.Zero, Offset(size.width, size.height), stroke, StrokeCap.Round)
            drawLine(style.closeColor, Offset(size.width, 0f), Offset(0f, size.height), stroke, StrokeCap.Round)
        }
    }
}
