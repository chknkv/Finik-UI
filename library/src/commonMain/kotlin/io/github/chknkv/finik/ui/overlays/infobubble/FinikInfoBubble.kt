package io.github.chknkv.finik.ui.overlays.infobubble

import androidx.compose.animation.core.updateTransition
import androidx.compose.foundation.gestures.awaitEachGesture
import androidx.compose.foundation.gestures.awaitFirstDown
import androidx.compose.foundation.layout.Box
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.input.pointer.PointerEventPass
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.window.Popup
import androidx.compose.ui.window.PopupProperties
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.compose.LifecycleEventEffect

/**
 * Shows a non-modal explanation next to [anchor]. Two dots point toward the anchor.
 * The popup can flip sides or slide along the window edge. If neither side fits, it may
 * overlap the anchor. A press outside also reaches the underlying control, except that a
 * repeat press on the anchor only closes the bubble. The popup does not consume Back.
 *
 * Keep the anchor composed and change [visible] to play the exit animation. The caller
 * decides when to show the bubble and which one is visible when there are several anchors.
 * An unavailable action still needs a clickable explanation trigger.
 *
 * ```kotlin
 * import androidx.compose.foundation.clickable
 * import androidx.compose.foundation.text.BasicText
 * import androidx.compose.runtime.Composable
 * import androidx.compose.runtime.getValue
 * import androidx.compose.runtime.mutableStateOf
 * import androidx.compose.runtime.remember
 * import androidx.compose.runtime.setValue
 * import androidx.compose.ui.Modifier
 * import androidx.compose.ui.unit.dp
 * import io.github.chknkv.finik.ui.overlays.infobubble.FinikInfoBubble
 * import io.github.chknkv.finik.ui.overlays.infobubble.FinikInfoBubbleConfig
 * import io.github.chknkv.finik.ui.overlays.infobubble.FinikInfoBubbleDefaults
 *
 * @Composable
 * fun ExportHint() {
 *     var visible by remember { mutableStateOf(false) }
 *     FinikInfoBubble(
 *         config = FinikInfoBubbleConfig("Export unavailable", "Select a file first.", "Close"),
 *         visible = visible,
 *         onDismiss = { visible = false },
 *     ) {
 *         BasicText("Export", modifier = Modifier.clickable { visible = true })
 *     }
 * }
 *
 * @Composable
 * fun CompactHint() {
 *     var visible by remember { mutableStateOf(false) }
 *     FinikInfoBubble(
 *         config = FinikInfoBubbleConfig(
 *             title = "Sharing is off",
 *             subtitle = "Only the owner can share this file.",
 *             dismissActionLabel = "Close",
 *             side = FinikInfoBubbleConfig.Side.BOTTOM,
 *         ),
 *         visible = visible,
 *         onDismiss = { visible = false },
 *         style = FinikInfoBubbleDefaults.style().copy(maxWidth = 200.dp),
 *     ) {
 *         BasicText("Share", modifier = Modifier.clickable { visible = true })
 *     }
 * }
 * ```
 *
 * @param config Localized text, preferred side, and tail alignment.
 * @param visible Whether to show the popup. The anchor is always present.
 * @param onDismiss Set [visible] to false here. Called at most once per showing on a press,
 * accessibility dismissal, lifecycle stop, or removal of a visible anchor.
 * @param modifier Applied to the box whose bounds position the popup.
 * @param style Complete bubble appearance. Defaults to [FinikInfoBubbleDefaults.style].
 * @param anchor Content the bubble points to. Handle the opening action in this slot.
 */
@Composable
fun FinikInfoBubble(
    config: FinikInfoBubbleConfig,
    visible: Boolean,
    onDismiss: () -> Unit,
    modifier: Modifier = Modifier,
    style: FinikInfoBubbleStyle = FinikInfoBubbleDefaults.style(),
    anchor: @Composable () -> Unit,
) {
    var placement by remember(config.side, config.align) { mutableStateOf<BubblePlacement?>(null) }
    // Wait for the first measurement so the reveal never starts on the wrong side.
    val transition = updateTransition(visible && placement != null, label = "FinikInfoBubble")
    val showPopup = visible || transition.currentState || transition.targetState
    LaunchedEffect(showPopup) {
        if (!showPopup) placement = null
    }

    var dismissed by remember(visible) { mutableStateOf(false) }
    val dismiss by rememberUpdatedState {
        if (visible && !dismissed) {
            dismissed = true
            onDismiss()
        }
    }
    val popupPresent by rememberUpdatedState(showPopup)
    if (visible) {
        LifecycleEventEffect(Lifecycle.Event.ON_STOP) { dismiss() }
    }
    DisposableEffect(Unit) {
        onDispose { dismiss() }
    }

    Box(
        modifier = modifier.pointerInput(Unit) {
            // Consume the closing gesture before the anchor's click handler can reopen the popup.
            awaitEachGesture {
                val down = awaitFirstDown(requireUnconsumed = false, pass = PointerEventPass.Initial)
                if (popupPresent) {
                    dismiss()
                    down.consume()
                    do {
                        val event = awaitPointerEvent(PointerEventPass.Initial)
                        event.changes.forEach { it.consume() }
                    } while (event.changes.any { it.pressed })
                }
            }
        },
    ) {
        anchor()
        if (showPopup) {
            val density = LocalDensity.current
            val position = remember(density, config.side, config.align, style) {
                with(density) {
                    InfoBubblePositionProvider(
                        side = config.side,
                        align = config.align,
                        gap = style.anchorGap.roundToPx(),
                        margin = style.screenMargin.roundToPx(),
                        inset = style.tailInset.roundToPx(),
                        onPlaced = { placement = it },
                    )
                }
            }
            Popup(
                popupPositionProvider = position,
                onDismissRequest = dismiss,
                properties = PopupProperties(
                    focusable = false,
                    dismissOnBackPress = false,
                    dismissOnClickOutside = true,
                    clippingEnabled = false,
                ),
            ) {
                InfoBubbleContent(
                    config = config,
                    style = style,
                    placement = placement,
                    transition = transition,
                    onDismiss = dismiss,
                )
            }
        }
    }
}
