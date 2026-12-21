package io.github.chknkv.finik.demo.screens.overlays

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicText
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.semantics.Role
import io.github.chknkv.finik.demo.CatalogText
import io.github.chknkv.finik.demo.screens.NextSection
import io.github.chknkv.finik.demo.screens.SampleCaption
import io.github.chknkv.finik.demo.screens.SampleColumn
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

/** A committed pop hides the popup while its anchor is still on screen. */
@Composable
internal fun FinikInfoBubbleScreen(visible: Boolean) {
    var active by remember { mutableStateOf<Hint?>(null) }
    val gap = SizeTokens.Spacing8.getSize()
    SampleColumn {
        FinikInfoBubble(
            config = FinikInfoBubbleConfig(CatalogText.unavailable, CatalogText.selectFile, CatalogText.closeHint),
            visible = visible && active == Hint.EXPORT,
            onDismiss = { if (active == Hint.EXPORT) active = null },
        ) {
            OverlayTrigger(CatalogText.export) { active = Hint.EXPORT }
        }
        NextSection(CatalogText.variants)
        SampleCaption(CatalogText.preferredSide)
        // Keep horizontal anchors away from the edge they point toward.
        for (pair in listOf(listOf(Hint.TOP, Hint.BOTTOM), listOf(Hint.RIGHT, Hint.LEFT))) {
            Row(horizontalArrangement = Arrangement.spacedBy(gap)) {
                pair.forEach { hint ->
                    val side = requireNotNull(hint.side)
                    FinikInfoBubble(
                        config = FinikInfoBubbleConfig(
                            title = CatalogText.hint,
                            subtitle = CatalogText.tapToClose,
                            dismissActionLabel = CatalogText.closeHint,
                            side = side,
                        ),
                        visible = visible && active == hint,
                        onDismiss = { if (active == hint) active = null },
                        modifier = Modifier.weight(1f),
                    ) {
                        OverlayTrigger(CatalogText.option(side)) { active = hint }
                    }
                }
            }
        }
        NextSection(CatalogText.overrides)
        FinikTheme(
            components = FinikComponentStyles(
                infoBubble = { it.copy(shape = RoundedCornerShape(SizeTokens.Spacing8.getSize())) },
            ),
        ) {
            FinikInfoBubble(
                config = FinikInfoBubbleConfig(
                    title = CatalogText.custom,
                    subtitle = CatalogText.customHint,
                    dismissActionLabel = CatalogText.closeHint,
                    align = Align.END,
                ),
                visible = visible && active == Hint.CUSTOM,
                onDismiss = { if (active == Hint.CUSTOM) active = null },
                style = FinikInfoBubbleDefaults.style().copy(horizontalPadding = SizeTokens.Spacing24.getSize()),
            ) {
                OverlayTrigger(CatalogText.custom) { active = Hint.CUSTOM }
            }
        }
    }
}

private enum class Hint(val side: Side? = null) {
    EXPORT, TOP(Side.TOP), BOTTOM(Side.BOTTOM), LEFT(Side.LEFT), RIGHT(Side.RIGHT), CUSTOM,
}

@Composable
internal fun OverlayTrigger(text: String, onClick: () -> Unit) {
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
