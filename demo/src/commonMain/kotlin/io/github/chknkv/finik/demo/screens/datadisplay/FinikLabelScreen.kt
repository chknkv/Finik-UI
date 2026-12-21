package io.github.chknkv.finik.demo.screens.datadisplay

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicText
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import io.github.chknkv.finik.demo.CatalogText
import io.github.chknkv.finik.demo.Page
import io.github.chknkv.finik.demo.screens.NextSection
import io.github.chknkv.finik.demo.screens.SampleCaption
import io.github.chknkv.finik.demo.screens.SampleColumn
import io.github.chknkv.finik.ui.datadisplay.label.FinikLabel
import io.github.chknkv.finik.ui.datadisplay.label.FinikLabelConfig
import io.github.chknkv.finik.ui.datadisplay.label.FinikLabelDefaults
import io.github.chknkv.finik.ui.theme.FinikComponentStyles
import io.github.chknkv.finik.ui.theme.FinikTheme
import io.github.chknkv.finik.ui.theme.config.ColorTokens
import io.github.chknkv.finik.ui.theme.config.SizeTokens
import io.github.chknkv.finik.ui.theme.config.TextStyles
import io.github.chknkv.finik.ui.theme.config.getSize
import io.github.chknkv.finik.ui.theme.config.getTextStyle
import io.github.chknkv.finik.ui.theme.config.getThemedColor

@Composable
internal fun FinikLabelScreen() {
    val secondaryColor = ColorTokens.TextSecondary.getThemedColor()
    val caption = TextStyles.Label.getTextStyle().copy(color = secondaryColor)
    val sampleGap = SizeTokens.Spacing8.getSize()

    SampleColumn {
        FinikLabel(config = FinikLabelConfig(text = CatalogText.label))
        NextSection(CatalogText.variants)
        Column(verticalArrangement = Arrangement.spacedBy(SizeTokens.Spacing24.getSize())) {
            FinikLabelConfig.Tone.entries.forEach { tone ->
                Column(verticalArrangement = Arrangement.spacedBy(sampleGap)) {
                    SampleCaption(CatalogText.option(tone), TextStyles.TitleSmall)
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(sampleGap),
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        BasicText(text = CatalogText.dot, style = caption)
                        FinikLabel(config = FinikLabelConfig(tone = tone))
                    }

                    FinikLabelConfig.Variant.entries.forEach { variant ->
                        BasicText(
                            text = CatalogText.option(variant),
                            style = caption,
                        )
                        FlowRow(
                            horizontalArrangement = Arrangement.spacedBy(sampleGap),
                            verticalArrangement = Arrangement.spacedBy(sampleGap),
                        ) {
                            val label = FinikLabelConfig(text = CatalogText.label, tone = tone, variant = variant)
                            val counter = label.copy(text = CatalogText.counter, isCounter = true)
                            FinikLabel(config = label)
                            FinikLabel(config = label.copy(dot = true))
                            FinikLabel(config = counter)
                            FinikLabel(config = counter.copy(dot = true))
                        }
                    }
                }
            }
        }

        NextSection(CatalogText.overrides)
        LabelStyleSamples()
    }
}

@Composable
private fun LabelStyleSamples() {
    val label = FinikLabelConfig(text = CatalogText.default, tone = FinikLabelConfig.Tone.ACCENT, dot = true)
    val gap = SizeTokens.Spacing8.getSize()
    FlowRow(
        horizontalArrangement = Arrangement.spacedBy(gap),
        verticalArrangement = Arrangement.spacedBy(gap),
        maxItemsInEachRow = 2,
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
            FinikLabel(config = label.copy(text = Page.TOKENS.title))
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
                FinikLabel(config = label.copy(text = CatalogText.component))
                FinikLabel(
                    config = label.copy(text = CatalogText.instance),
                    style = FinikLabelDefaults.style(label.tone).copy(
                        horizontalPadding = SizeTokens.Spacing6.getSize(),
                    ),
                )
            }
        }
    }
}
