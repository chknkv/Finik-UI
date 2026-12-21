package io.github.chknkv.finik.demo

import androidx.compose.animation.core.animate
import androidx.compose.animation.core.tween
import androidx.compose.foundation.ScrollState
import androidx.compose.foundation.focusGroup
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.rememberScrollState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.key
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.input.pointer.PointerEventPass
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.semantics.clearAndSetSemantics
import androidx.navigationevent.NavigationEventInfo
import androidx.navigationevent.NavigationEventTransitionState.InProgress
import androidx.navigationevent.compose.NavigationBackHandler
import androidx.navigationevent.compose.rememberNavigationEventState
import kotlinx.coroutines.launch
import kotlin.math.abs
import kotlin.math.roundToInt

private const val TransitionMillis = 450

/** Each destination has exactly one parent. Only the current path owns scroll state. */
@Composable
internal fun CatalogNavigation(
    content: @Composable (Page, ScrollState, Boolean, (Page) -> Unit, () -> Boolean) -> Unit,
) {
    var currentId by rememberSaveable { mutableIntStateOf(Page.HOME.id) }
    val routeId = currentId
    val current = if (routeId == 118) Page.SNACKBAR else Page.entries.first { it.id == routeId }
    val path = remember(current) { generateSequence(current) { it.parent }.toList().asReversed() }
    val events = rememberNavigationEventState(NavigationEventInfo.None)
    val gesture = events.transitionState as? InProgress
    val scope = rememberCoroutineScope()
    var animating by remember { mutableStateOf(false) }
    var leaving by remember { mutableStateOf(false) }
    // The top page is at rest at 0 and fully off the right edge at 1.
    var offset by remember { mutableFloatStateOf(0f) }
    if (!animating && gesture != null) {
        SideEffect { offset = gesture.latestEvent.progress.coerceIn(0f, 1f) }
    }

    fun settle(pop: Boolean) {
        animating = true
        leaving = pop
        val end = if (pop) 1f else 0f
        val duration = (TransitionMillis * abs(end - offset)).roundToInt()
        scope.launch {
            animate(offset, end, animationSpec = tween(duration)) { value, _ -> offset = value }
            if (pop) currentId = requireNotNull(current.parent).id
            offset = 0f
            leaving = false
            animating = false
        }
    }

    fun back(): Boolean {
        if (current.parent == null || animating || currentId != routeId) return false
        settle(pop = true)
        return true
    }

    NavigationBackHandler(
        state = events,
        isBackEnabled = current.parent != null,
        onBackCancelled = { if (!animating) settle(pop = false) },
        onBackCompleted = { back() },
    )

    val moving = animating || gesture != null
    Box(Modifier.fillMaxSize()) {
        path.forEach { page ->
            key(page.id) {
                val scroll = rememberScrollState()
                val focus = remember { FocusRequester() }
                var restoreFocus by remember { mutableStateOf(false) }
                val top = page == current
                val active = top && !moving
                LaunchedEffect(active) {
                    if (active && restoreFocus) {
                        focus.restoreFocusedChild()
                        restoreFocus = false
                    }
                }
                // Retain the group's focused-child key, but compose the parent only during a slide.
                Box(
                    Modifier.fillMaxSize()
                        .graphicsLayer { translationX = size.width * (if (top) offset else offset - 1f) }
                        .then(if (top) Modifier else Modifier.clearAndSetSemantics { })
                        .focusRequester(focus)
                        .focusGroup(),
                ) {
                    if (top || (page == current.parent && moving)) {
                        content(page, scroll, top && !leaving, { next ->
                            if (active && !animating && currentId == page.id && next.parent == page) {
                                restoreFocus = focus.saveFocusedChild()
                                currentId = next.id
                                offset = 1f
                                settle(pop = false)
                            }
                        }, ::back)
                    }
                }
            }
        }
        if (moving) {
            Box(
                Modifier.fillMaxSize().pointerInput(Unit) {
                    awaitPointerEventScope {
                        while (true) awaitPointerEvent(PointerEventPass.Initial).changes.forEach { it.consume() }
                    }
                },
            )
        }
    }
}
