package io.github.chknkv.finik.ui.overlays.snackbarhost

import androidx.compose.runtime.Stable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import io.github.chknkv.finik.ui.overlays.snackbar.FinikSnackbarConfig
import io.github.chknkv.finik.ui.overlays.snackbar.FinikSnackbarStyle
import kotlinx.coroutines.CompletableDeferred

/**
 * A first-in, first-out message queue for one [FinikSnackbarHost].
 * Remember one instance per host. Call its methods on the UI thread.
 */
@Stable
class FinikSnackbarHostState {
    private val queue = mutableStateListOf<SnackbarEntry>()

    /** The first request, including its exit animation, or null when idle. */
    internal val current: SnackbarEntry? get() = queue.firstOrNull()

    /**
     * Enqueues a message and suspends until its exit animation finishes. Without a composed
     * host the request waits for one. Cancelling the caller removes only its own request.
     *
     * @param config Message and preferred duration.
     * @param style Optional instance override. Null uses the host's current snackbar style.
     * @return The first result accepted for this request.
     */
    suspend fun show(config: FinikSnackbarConfig, style: FinikSnackbarStyle? = null): FinikSnackbarResult {
        val entry = SnackbarEntry(config, style)
        queue.add(entry)
        try {
            return entry.completion.await()
        } finally {
            queue.remove(entry)
        }
    }

    /** Closes the visible message without affecting pending requests. Does nothing when idle. */
    fun dismiss() {
        current?.finish(FinikSnackbarResult.DISMISSED)
    }

    /** Releases all waiting callers when the host leaves, preserving any accepted action. */
    internal fun clear() {
        val pending = queue.toList()
        queue.clear()
        pending.forEach { it.completion.complete(it.result ?: FinikSnackbarResult.DISMISSED) }
    }
}

/**
 * One request with its own identity, even when two messages have identical content.
 *
 * @property config Content and duration for this request.
 * @property style Optional appearance supplied by the caller.
 */
internal class SnackbarEntry(val config: FinikSnackbarConfig, val style: FinikSnackbarStyle?) {
    /** Resumes the caller after exit or disposal. */
    val completion = CompletableDeferred<FinikSnackbarResult>()

    /** The first accepted outcome, or null while the message is active. */
    var result: FinikSnackbarResult? by mutableStateOf(null)
        private set

    /**
     * Starts exit once. Late clicks and timer events cannot replace an accepted outcome.
     *
     * @param outcome Reason to close this message.
     */
    fun finish(outcome: FinikSnackbarResult) {
        if (result == null) result = outcome
    }
}
