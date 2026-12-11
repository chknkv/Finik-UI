package io.github.chknkv.finik.ui.label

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
import io.github.chknkv.finik.ui.theme.config.ComponentColorsTokens
import io.github.chknkv.finik.ui.theme.config.ComponentSizeTokens
import io.github.chknkv.finik.ui.theme.config.TextStyles
import io.github.chknkv.finik.ui.theme.config.getSize
import io.github.chknkv.finik.ui.theme.config.getTextStyle
import io.github.chknkv.finik.ui.theme.config.getThemedColor

/**
 * Displays a non-interactive status indicator, tag, or counter.
 *
 * A label with text uses a single line and a pill-shaped container. A label with a null text
 * renders a standalone dot in the selected tone. Use [modifier] to provide an accessible
 * description when a standalone dot conveys information.
 *
 * @param config The content, tone, and appearance of the label.
 * @param modifier The modifier applied to the entire label.
 */
@Composable
fun FinikLabel(
    config: FinikLabelConfig,
    modifier: Modifier = Modifier,
) {
    val colors = when (config.tone) {
        FinikLabelConfig.Tone.ACCENT -> LabelColors(
            indicator = ComponentColorsTokens.Accent,
            fill = ComponentColorsTokens.AccentTint,
            foreground = ComponentColorsTokens.AccentForeground,
        )
        FinikLabelConfig.Tone.WARNING -> LabelColors(
            indicator = ComponentColorsTokens.Warning,
            fill = ComponentColorsTokens.WarningTint,
            foreground = ComponentColorsTokens.WarningForeground,
        )
        FinikLabelConfig.Tone.DANGER -> LabelColors(
            indicator = ComponentColorsTokens.Danger,
            fill = ComponentColorsTokens.DangerTint,
            foreground = ComponentColorsTokens.DangerForeground,
        )
        FinikLabelConfig.Tone.NEUTRAL -> LabelColors(
            indicator = ComponentColorsTokens.Divider,
            fill = ComponentColorsTokens.NeutralTint,
            foreground = ComponentColorsTokens.TextSecondary,
        )
    }

    val text = config.text
    if (text == null) {
        Box(
            modifier = modifier
                .size(ComponentSizeTokens.FinikLabelDotOnlySize.getSize())
                .background(colors.indicator.getThemedColor(), CircleShape),
        )
        return
    }

    val decoration = when (config.variant) {
        FinikLabelConfig.Variant.TINTED -> Modifier.background(colors.fill.getThemedColor(), CircleShape)
        FinikLabelConfig.Variant.OUTLINE -> Modifier.border(
            width = ComponentSizeTokens.StrokeWidthThin.getSize(),
            color = colors.indicator.getThemedColor(),
            shape = CircleShape,
        )
    }

    Box(
        modifier = modifier
            .wrapContentWidth()
            .clip(CircleShape)
            .then(decoration)
            .padding(
                horizontal = ComponentSizeTokens.Spacing9.getSize(),
                vertical = ComponentSizeTokens.Spacing3.getSize(),
            ),
        contentAlignment = Alignment.Center,
    ) {
        Row(
            horizontalArrangement = Arrangement.spacedBy(ComponentSizeTokens.Spacing5.getSize()),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            if (config.dot) {
                Box(
                    modifier = Modifier
                        .size(ComponentSizeTokens.FinikLabelDotSize.getSize())
                        .background(colors.indicator.getThemedColor(), CircleShape),
                )
            }

            val textStyle = TextStyles.StatusLabel.getTextStyle()
            BasicText(
                text = text,
                modifier = if (config.isCounter) {
                    Modifier.widthIn(min = ComponentSizeTokens.FinikLabelCounterMinWidth.getSize())
                } else {
                    Modifier
                },
                style = textStyle.copy(
                    color = colors.foreground.getThemedColor(),
                    textAlign = if (config.isCounter) TextAlign.Center else textStyle.textAlign,
                ),
                maxLines = 1,
            )
        }
    }
}
