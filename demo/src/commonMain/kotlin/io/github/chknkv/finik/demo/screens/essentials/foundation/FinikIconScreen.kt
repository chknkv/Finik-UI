package io.github.chknkv.finik.demo.screens.essentials.foundation

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicText
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.graphics.vector.rememberVectorPainter
import androidx.compose.ui.unit.dp
import io.github.chknkv.finik.demo.CatalogText
import io.github.chknkv.finik.demo.screens.NextSection
import io.github.chknkv.finik.demo.screens.SampleCaption
import io.github.chknkv.finik.demo.screens.SampleColumn
import io.github.chknkv.finik.ui.foundation.icon.FinikIcon
import io.github.chknkv.finik.ui.foundation.icon.FinikIconConfig
import io.github.chknkv.finik.ui.foundation.icon.FinikIconDefaults
import io.github.chknkv.finik.ui.theme.FinikComponentStyles
import io.github.chknkv.finik.ui.theme.FinikTheme
import io.github.chknkv.finik.ui.theme.config.ColorTokens
import io.github.chknkv.finik.ui.theme.config.SizeTokens
import io.github.chknkv.finik.ui.theme.config.TextStyles
import io.github.chknkv.finik.ui.theme.config.getSize
import io.github.chknkv.finik.ui.theme.config.getTextStyle
import io.github.chknkv.finik.ui.theme.config.getThemedColor

/** Shows size, tint, aspect ratio and background overrides for caller-owned images. */
@Composable
internal fun FinikIconScreen() {
    val primary = ColorTokens.TextPrimary.getThemedColor()
    val gap = SizeTokens.Spacing12.getSize()
    val heart = rememberVectorPainter(remember { heartIcon() })
    val bookmark = FinikIconConfig(painter = rememberVectorPainter(bookmarkIcon()))
    SampleColumn {
        FinikIcon(
            config = FinikIconConfig(painter = heart, contentDescription = CatalogText.heart),
        )
        NextSection(CatalogText.variants)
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
                    config = FinikIconConfig(painter = heart, size = size, tone = tone),
                )
            }
        }
        Row(
            horizontalArrangement = Arrangement.spacedBy(gap),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            FinikIcon(config = bookmark)
            BasicText(text = CatalogText.bookmarks, style = TextStyles.BodySmall.getTextStyle().copy(color = primary))
        }
        SampleCaption(CatalogText.tones)
        FlowRow(
            horizontalArrangement = Arrangement.spacedBy(gap),
            verticalArrangement = Arrangement.spacedBy(gap),
        ) {
            FinikIconConfig.Tone.entries.forEach { tone ->
                FinikIcon(config = bookmark.copy(showBackground = true, tone = tone))
            }
        }
        SampleCaption(CatalogText.shapes)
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
        NextSection(CatalogText.overrides)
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
                    contentDescription = CatalogText.battery,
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
internal fun bookmarkIcon(): ImageVector {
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
