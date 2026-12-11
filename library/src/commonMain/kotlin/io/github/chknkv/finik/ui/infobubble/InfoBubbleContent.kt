package io.github.chknkv.finik.ui.infobubble

import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.Transition
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.awaitEachGesture
import androidx.compose.foundation.gestures.awaitFirstDown
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.absolutePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.text.BasicText
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.MotionDurationScale
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.TransformOrigin
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.LocalWindowInfo
import androidx.compose.ui.semantics.LiveRegionMode
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.liveRegion
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.style.TextOverflow
import io.github.chknkv.finik.ui.infobubble.FinikInfoBubbleConfig.Side

private const val ENTER_MILLIS = 180
private const val EXIT_MILLIS = 120
private const val STAGGER_MILLIS = 40
private const val INITIAL_SCALE = 0.9f

/**
 * Draws the tail in the padding on the anchor side of the popup. The two dots and the body
 * share one transition, so hiding the popup fades all three together.
 *
 * @param config Text and accessible dismissal label.
 * @param style Resolved appearance and dimensions.
 * @param placement Measured side and tail axis, initially null while the popup is invisible.
 * @param transition Visibility transition owned by the anchor.
 * @param onDismiss Called on a press anywhere inside the popup or an accessibility click.
 */
@Composable
internal fun InfoBubbleContent(
    config: FinikInfoBubbleConfig,
    style: FinikInfoBubbleStyle,
    placement: BubblePlacement?,
    transition: Transition<Boolean>,
    onDismiss: () -> Unit,
) {
    val side = placement?.side ?: config.side
    val vertical = side == Side.TOP || side == Side.BOTTOM
    val tail = style.tailGap + style.largeDotSize + style.dotGap + style.smallDotSize
    val tailPadding = when (side) {
        Side.TOP -> Modifier.absolutePadding(bottom = tail)
        Side.BOTTOM -> Modifier.absolutePadding(top = tail)
        Side.LEFT -> Modifier.absolutePadding(right = tail)
        Side.RIGHT -> Modifier.absolutePadding(left = tail)
    }
    val windowWidth = LocalWindowInfo.current.containerSize.width
    val maxWidth = with(LocalDensity.current) {
        val available = windowWidth.toDp() - style.screenMargin * 2
        val limit = if (vertical) available else available - tail
        if (windowWidth > 0 && limit.value > 0) minOf(style.maxWidth, limit) else style.maxWidth
    }
    val small by transition.reveal(0)
    val large by transition.reveal(1)
    val body by transition.reveal(2)
    var reduceMotion by remember { mutableStateOf(false) }
    LaunchedEffect(Unit) {
        reduceMotion = coroutineContext[MotionDurationScale]?.scaleFactor == 0f
    }
    val dismiss by rememberUpdatedState(onDismiss)

    Box(
        modifier = Modifier
            .pointerInput(Unit) {
                awaitEachGesture {
                    awaitFirstDown(requireUnconsumed = false)
                    dismiss()
                }
            }
            .drawBehind {
                val axis = placement?.tailOffset?.toFloat() ?: return@drawBehind
                val largeRadius = style.largeDotSize.toPx() / 2
                val smallRadius = style.smallDotSize.toPx() / 2
                val largeDistance = style.smallDotSize.toPx() + style.dotGap.toPx() + largeRadius
                val scale = transition.targetState && !reduceMotion
                drawCircle(
                    color = style.backgroundColor,
                    radius = largeRadius * revealScale(large, scale),
                    center = dotCenter(side, axis, largeDistance, size.width, size.height),
                    alpha = large,
                )
                drawCircle(
                    color = style.backgroundColor,
                    radius = smallRadius * revealScale(small, scale),
                    center = dotCenter(side, axis, smallRadius, size.width, size.height),
                    alpha = small,
                )
            }
            .then(tailPadding),
    ) {
        Column(
            modifier = Modifier
                .widthIn(min = minOf(style.minWidth, maxWidth), max = maxWidth)
                .graphicsLayer {
                    alpha = body
                    val scale = revealScale(body, transition.targetState && !reduceMotion)
                    scaleX = scale
                    scaleY = scale
                    val edge = if (vertical) size.width else size.height
                    val pivot = (placement?.tailOffset ?: 0) / edge.coerceAtLeast(1f)
                    transformOrigin = when (side) {
                        Side.TOP -> TransformOrigin(pivot, 1f)
                        Side.BOTTOM -> TransformOrigin(pivot, 0f)
                        Side.LEFT -> TransformOrigin(1f, pivot)
                        Side.RIGHT -> TransformOrigin(0f, pivot)
                    }
                }
                .clip(style.shape)
                .background(style.backgroundColor)
                .clickable(
                    interactionSource = null,
                    indication = null,
                    role = Role.Button,
                    onClickLabel = config.dismissActionLabel,
                    onClick = onDismiss,
                )
                .semantics(mergeDescendants = true) { liveRegion = LiveRegionMode.Polite }
                .padding(horizontal = style.horizontalPadding, vertical = style.verticalPadding),
            verticalArrangement = Arrangement.spacedBy(style.textGap),
        ) {
            BasicText(
                text = config.title,
                style = style.titleStyle.copy(color = style.titleColor),
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
            )
            BasicText(
                text = config.subtitle,
                style = style.subtitleStyle.copy(color = style.subtitleColor),
                maxLines = 3,
                overflow = TextOverflow.Ellipsis,
            )
        }
    }
}

/**
 * Locates a tail dot relative to the outer edge of the popup.
 *
 * @param side Bubble side relative to the anchor.
 * @param axis Tail axis from the top or left of the popup in pixels.
 * @param distance Distance inward from the edge facing the anchor in pixels.
 * @param width Popup width in pixels.
 * @param height Popup height in pixels.
 */
private fun dotCenter(side: Side, axis: Float, distance: Float, width: Float, height: Float): Offset =
    when (side) {
        Side.TOP -> Offset(axis, height - distance)
        Side.BOTTOM -> Offset(axis, distance)
        Side.LEFT -> Offset(width - distance, axis)
        Side.RIGHT -> Offset(distance, axis)
    }

/**
 * Animates one element from transparent to opaque, staggering only the entrance.
 *
 * @receiver Transition shared by the popup's three elements.
 * @param order Zero for the small dot, one for the large dot and two for the body.
 */
@Composable
private fun Transition<Boolean>.reveal(order: Int) = animateFloat(
    transitionSpec = {
        if (targetState) {
            tween(ENTER_MILLIS, delayMillis = order * STAGGER_MILLIS, easing = FastOutSlowInEasing)
        } else {
            tween(EXIT_MILLIS, easing = LinearEasing)
        }
    },
    label = "InfoBubble reveal $order",
) { shown -> if (shown) 1f else 0f }

/**
 * Scales an element during its entrance.
 *
 * @param progress Animated visibility from zero to one.
 * @param enabled Whether the entrance should include motion.
 */
private fun revealScale(progress: Float, enabled: Boolean): Float =
    if (enabled) INITIAL_SCALE + (1f - INITIAL_SCALE) * progress else 1f
