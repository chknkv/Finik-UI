package io.github.chknkv.finik.ui.overlays.snackbarhost

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.tween
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.key
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.platform.LocalAccessibilityManager
import androidx.compose.ui.semantics.dismiss
import androidx.compose.ui.semantics.semantics
import io.github.chknkv.finik.ui.overlays.snackbar.FinikSnackbar
import io.github.chknkv.finik.ui.overlays.snackbar.FinikSnackbarConfig.Duration
import kotlinx.coroutines.delay

/**
 * Shows one queued snackbar at a time at the bottom of the available area.
 * Place the host last in a screen-sized Box, outside scrolling content. Leaving composition
 * dismisses both the current message and pending requests. Taps outside the message pass through.
 *
 * ```kotlin
 * import androidx.compose.runtime.Composable
 * import androidx.compose.runtime.LaunchedEffect
 * import androidx.compose.runtime.remember
 * import androidx.compose.ui.unit.dp
 * import io.github.chknkv.finik.ui.overlays.snackbar.FinikSnackbarConfig
 * import io.github.chknkv.finik.ui.overlays.snackbarhost.FinikSnackbarHost
 * import io.github.chknkv.finik.ui.overlays.snackbarhost.FinikSnackbarHostDefaults
 * import io.github.chknkv.finik.ui.overlays.snackbarhost.FinikSnackbarHostState
 * import io.github.chknkv.finik.ui.overlays.snackbarhost.FinikSnackbarResult
 *
 * @Composable
 * fun SavedNotification() {
 *     val state = remember { FinikSnackbarHostState() }
 *     FinikSnackbarHost(hostState = state)
 *     LaunchedEffect(state) { state.show(FinikSnackbarConfig(title = "Saved")) }
 * }
 *
 * @Composable
 * fun RemovedNotification(undo: () -> Unit) {
 *     val state = remember { FinikSnackbarHostState() }
 *     FinikSnackbarHost(
 *         hostState = state,
 *         style = FinikSnackbarHostDefaults.style().copy(bottomMargin = 32.dp),
 *     )
 *     LaunchedEffect(state) {
 *         val message = FinikSnackbarConfig(title = "Bookmark removed", actionLabel = "Undo")
 *         if (state.show(message) == FinikSnackbarResult.ACTION_PERFORMED) undo()
 *     }
 * }
 * ```
 *
 * @param modifier Applied to the overlay root.
 * @param hostState Caller-owned queue. Attach it to a single host at a time.
 * @param config Controls safe area handling.
 * @param style Placement and message appearance from [FinikSnackbarHostDefaults.style] by default.
 */
@Composable
fun FinikSnackbarHost(
    modifier: Modifier = Modifier,
    hostState: FinikSnackbarHostState,
    config: FinikSnackbarHostConfig = FinikSnackbarHostConfig(),
    style: FinikSnackbarHostStyle = FinikSnackbarHostDefaults.style(),
) {
    DisposableEffect(hostState) {
        onDispose { hostState.clear() }
    }
    val entry = hostState.current ?: return
    val insets = if (config.applyWindowInsets) Modifier.windowInsetsPadding(WindowInsets.safeDrawing) else Modifier
    Box(
        modifier = modifier.fillMaxSize().then(insets)
            .padding(horizontal = style.horizontalMargin)
            .padding(bottom = style.bottomMargin),
        contentAlignment = Alignment.BottomCenter,
    ) {
        key(entry) { HostedSnackbar(entry, style) }
    }
}

/**
 * Runs the timer after entry and finishes exit before the queue advances.
 *
 * @param entry Current request, used as the composition key.
 * @param style Resolved host placement, motion and default message style.
 */
@Composable
private fun HostedSnackbar(entry: SnackbarEntry, style: FinikSnackbarHostStyle) {
    val progress = remember { Animatable(0f) }
    val accessibility = LocalAccessibilityManager.current
    val result = entry.result
    val config = entry.config
    LaunchedEffect(result) {
        if (result == null) {
            progress.animateTo(1f, tween(200))
            val duration = when (config.duration) {
                Duration.SHORT -> 4_000L
                Duration.LONG -> 10_000L
            }
            val timeout = accessibility?.calculateRecommendedTimeoutMillis(
                originalTimeoutMillis = duration,
                containsIcons = config.icon != null,
                containsText = true,
                containsControls = config.actionLabel != null || config.closeContentDescription != null,
            )
            delay(timeout ?: duration)
            entry.finish(FinikSnackbarResult.TIMEOUT)
        } else {
            progress.animateTo(0f, tween(150))
            entry.completion.complete(result)
        }
    }
    FinikSnackbar(
        config = config,
        modifier = Modifier.widthIn(max = style.maxWidth)
            .graphicsLayer {
                alpha = progress.value
                translationY = (1f - progress.value) * style.slideDistance.toPx()
            }
            .semantics {
                dismiss {
                    entry.finish(FinikSnackbarResult.DISMISSED)
                    true
                }
            },
        style = entry.style ?: style.snackbarStyle,
        onAction = { entry.finish(FinikSnackbarResult.ACTION_PERFORMED) },
        onDismiss = { entry.finish(FinikSnackbarResult.DISMISSED) },
    )
}
