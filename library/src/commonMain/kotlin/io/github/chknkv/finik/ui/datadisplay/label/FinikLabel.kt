package io.github.chknkv.finik.ui.datadisplay.label

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.layout.wrapContentWidth
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.text.BasicText
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.style.TextAlign

/**
 * Displays a non-interactive status indicator, tag, or counter.
 *
 * A label with text uses a single line and a pill-shaped container by default. A null text
 * renders a standalone dot in the selected tone. Use [modifier] to provide an accessible
 * description when a standalone dot conveys information.
 *
 * Use the current theme's defaults or copy the resolved style to customize one label.
 *
 * ```kotlin
 * import androidx.compose.runtime.Composable
 * import androidx.compose.ui.unit.dp
 * import io.github.chknkv.finik.ui.datadisplay.label.FinikLabel
 * import io.github.chknkv.finik.ui.datadisplay.label.FinikLabelConfig
 * import io.github.chknkv.finik.ui.datadisplay.label.FinikLabelDefaults
 *
 * @Composable
 * fun ReadyLabel() {
 *     val config = FinikLabelConfig(text = "Ready", tone = FinikLabelConfig.Tone.ACCENT, dot = true)
 *     FinikLabel(config = config)
 * }
 *
 * @Composable
 * fun ReadyLabelWithLargeDot() {
 *     val config = FinikLabelConfig(text = "Ready", tone = FinikLabelConfig.Tone.ACCENT, dot = true)
 *     FinikLabel(
 *         config = config,
 *         style = FinikLabelDefaults.style(config.tone).copy(dotSize = 7.dp),
 *     )
 * }
 * ```
 *
 * @param config Content, tone, variant, and optional dot or counter behavior.
 * @param modifier Applied to the label container or to the standalone dot when the text is null.
 * @param style Complete appearance of the label. Defaults to [FinikLabelDefaults.style] for
 * the configured tone and current theme. An explicit style is used as supplied.
 */
@Composable
fun FinikLabel(
    config: FinikLabelConfig,
    modifier: Modifier = Modifier,
    style: FinikLabelStyle = FinikLabelDefaults.style(config.tone),
) {
    val text = config.text
    if (text == null) {
        Box(
            modifier = modifier
                .size(style.dotOnlySize)
                .background(style.dotColor, CircleShape),
        )
        return
    }

    val decoration = when (config.variant) {
        FinikLabelConfig.Variant.TINTED -> Modifier.background(
            color = style.backgroundColor,
            shape = style.shape,
        )
        FinikLabelConfig.Variant.OUTLINE -> Modifier.border(
            width = style.outlineWidth,
            color = style.outlineColor,
            shape = style.shape,
        )
    }

    Box(
        modifier = modifier
            .wrapContentWidth()
            .clip(style.shape)
            .then(decoration)
            .padding(
                horizontal = style.horizontalPadding,
                vertical = style.verticalPadding,
            ),
        contentAlignment = Alignment.Center,
    ) {
        Row(
            horizontalArrangement = Arrangement.spacedBy(style.dotGap),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            if (config.dot) {
                Box(
                    modifier = Modifier
                        .size(style.dotSize)
                        .background(style.dotColor, CircleShape),
                )
            }

            BasicText(
                text = text,
                modifier = if (config.isCounter) {
                    Modifier.widthIn(min = style.counterMinWidth)
                } else {
                    Modifier
                },
                style = style.textStyle.copy(
                    color = style.textColor,
                    textAlign = if (config.isCounter) TextAlign.Center else style.textStyle.textAlign,
                ),
                maxLines = 1,
            )
        }
    }
}
