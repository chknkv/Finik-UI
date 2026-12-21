package io.github.chknkv.finik.demo.screens.overlays

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicText
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.rememberVectorPainter
import io.github.chknkv.finik.demo.CatalogText
import io.github.chknkv.finik.demo.screens.NextSection
import io.github.chknkv.finik.demo.screens.SampleCaption
import io.github.chknkv.finik.demo.screens.SampleColumn
import io.github.chknkv.finik.demo.screens.essentials.foundation.bookmarkIcon
import io.github.chknkv.finik.ui.overlays.snackbar.FinikSnackbarConfig
import io.github.chknkv.finik.ui.overlays.snackbar.FinikSnackbarDefaults
import io.github.chknkv.finik.ui.overlays.snackbar.FinikSnackbarStyle
import io.github.chknkv.finik.ui.overlays.snackbarhost.FinikSnackbarHost
import io.github.chknkv.finik.ui.overlays.snackbarhost.FinikSnackbarHostDefaults
import io.github.chknkv.finik.ui.overlays.snackbarhost.FinikSnackbarHostState
import io.github.chknkv.finik.ui.overlays.snackbarhost.FinikSnackbarResult
import io.github.chknkv.finik.ui.theme.FinikComponentStyles
import io.github.chknkv.finik.ui.theme.FinikTheme
import io.github.chknkv.finik.ui.theme.config.ColorTokens
import io.github.chknkv.finik.ui.theme.config.SizeTokens
import io.github.chknkv.finik.ui.theme.config.TextStyles
import io.github.chknkv.finik.ui.theme.config.getSize
import io.github.chknkv.finik.ui.theme.config.getTextStyle
import io.github.chknkv.finik.ui.theme.config.getThemedColor
import kotlinx.coroutines.launch

/** Keeps one queue above the scrolling samples until navigation commits to leaving this page. */
@Composable
internal fun FinikSnackbarScreen(visible: Boolean, samples: Modifier, title: @Composable () -> Unit) {
    val state = remember { FinikSnackbarHostState() }
    val scope = rememberCoroutineScope()
    val bookmark = rememberVectorPainter(bookmarkIcon())
    var outcome by remember { mutableStateOf<String?>(null) }

    fun show(message: FinikSnackbarConfig, style: FinikSnackbarStyle? = null) {
        scope.launch {
            outcome = when (state.show(message, style)) {
                FinikSnackbarResult.ACTION_PERFORMED -> CatalogText.restored
                FinikSnackbarResult.DISMISSED -> CatalogText.closed
                FinikSnackbarResult.TIMEOUT -> CatalogText.expired
            }
        }
    }

    Column(
        modifier = samples,
        verticalArrangement = Arrangement.spacedBy(SizeTokens.ScreenControlContentGap.getSize()),
    ) {
        title()
        SampleColumn {
            OverlayTrigger(CatalogText.shortMessage) {
                show(FinikSnackbarConfig(title = CatalogText.savedEvent))
            }

            NextSection(CatalogText.variants)
            val removable = FinikSnackbarConfig(
                title = CatalogText.removedLong,
                actionLabel = CatalogText.undo,
                duration = FinikSnackbarConfig.Duration.LONG,
            )
            OverlayTrigger(CatalogText.longMessage) { show(removable) }
            OverlayTrigger(CatalogText.fullMessage) {
                show(
                    removable.copy(
                        title = CatalogText.removed,
                        subtitle = CatalogText.removedDetails,
                        icon = bookmark,
                        closeContentDescription = CatalogText.closeMessage,
                    ),
                )
            }
            OverlayTrigger(CatalogText.queueMessages) {
                show(removable.copy(title = CatalogText.queueStart))
                show(FinikSnackbarConfig(title = CatalogText.queueMiddle))
                show(FinikSnackbarConfig(title = CatalogText.queueEnd, closeContentDescription = CatalogText.closeMessage))
            }
            SampleCaption(CatalogText.queueHint)
            outcome?.let {
                BasicText(
                    text = it,
                    style = TextStyles.BodyCompact.getTextStyle().copy(color = ColorTokens.TextPrimary.getThemedColor()),
                )
            }

            NextSection(CatalogText.overrides)
            FinikTheme(
                colors = mapOf(
                    ColorTokens.SurfaceInverse to ColorTokens.SuccessTint.getThemedColor(),
                    ColorTokens.TextPrimaryInverse to ColorTokens.SuccessForeground.getThemedColor(),
                ),
                components = FinikComponentStyles(
                    snackbar = { style ->
                        val shape = RoundedCornerShape(SizeTokens.Spacing8.getSize())
                        style.copy(surfaceStyle = style.surfaceStyle.copy(shape = shape))
                    },
                ),
            ) {
                val custom = FinikSnackbarDefaults.style().copy(textPadding = SizeTokens.Spacing16.getSize())
                OverlayTrigger(CatalogText.customMessage) {
                    show(FinikSnackbarConfig(title = CatalogText.savedEvent, icon = bookmark), custom)
                }
            }
        }
    }
    if (visible) {
        // The Catalog already supplies horizontal screen padding.
        FinikSnackbarHost(
            hostState = state,
            style = FinikSnackbarHostDefaults.style().copy(horizontalMargin = SizeTokens.Spacing0.getSize()),
        )
    }
}
