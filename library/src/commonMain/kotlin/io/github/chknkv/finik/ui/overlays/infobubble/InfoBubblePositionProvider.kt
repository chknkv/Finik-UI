package io.github.chknkv.finik.ui.overlays.infobubble

import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.IntRect
import androidx.compose.ui.unit.IntSize
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.window.PopupPositionProvider
import io.github.chknkv.finik.ui.overlays.infobubble.FinikInfoBubbleConfig.Align
import io.github.chknkv.finik.ui.overlays.infobubble.FinikInfoBubbleConfig.Side

/**
 * Final geometry shared by the popup and its drawing code.
 *
 * @property side Physical side after checking the available space.
 * @property tailOffset Distance in pixels from the left or top edge to the tail axis.
 */
internal data class BubblePlacement(val side: Side, val tailOffset: Int)

/**
 * Positions the popup using its measured size, which already includes the two dots. Flipping
 * the tail to the other end of the same axis leaves the popup size unchanged.
 *
 * @property side Preferred side of the anchor.
 * @property align Preferred tail position on the edge facing the anchor.
 * @property gap Clearance between the anchor and the popup in pixels.
 * @property margin Preferred window clearance in pixels.
 * @property inset Minimum tail clearance from a body corner in pixels.
 * @property onPlaced Receives the side and tail offset for drawing.
 */
internal class InfoBubblePositionProvider(
    private val side: Side,
    private val align: Align,
    private val gap: Int,
    private val margin: Int,
    private val inset: Int,
    private val onPlaced: (BubblePlacement) -> Unit,
) : PopupPositionProvider {

    /**
     * Keeps the preferred side if possible, then slides the popup along the window edge.
     *
     * @param anchorBounds Anchor rectangle in window pixels.
     * @param windowSize Available window size in pixels.
     * @param layoutDirection Determines the leading edge for horizontal tail alignment.
     * @param popupContentSize Measured size of the body and tail together.
     * @return Popup origin in window coordinates.
     */
    override fun calculatePosition(
        anchorBounds: IntRect,
        windowSize: IntSize,
        layoutDirection: LayoutDirection,
        popupContentSize: IntSize,
    ): IntOffset {
        val vertical = side == Side.TOP || side == Side.BOTTOM
        val before = if (vertical) anchorBounds.top else anchorBounds.left
        val after = if (vertical) anchorBounds.bottom else anchorBounds.right
        val windowLength = if (vertical) windowSize.height else windowSize.width
        val length = if (vertical) popupContentSize.height else popupContentSize.width
        val fitsBefore = before - gap - length >= margin
        val fitsAfter = after + gap + length <= windowLength - margin
        val placeBefore = when {
            fitsBefore != fitsAfter -> fitsBefore
            else -> side == Side.TOP || side == Side.LEFT
        }
        val resolvedSide = when {
            vertical && placeBefore -> Side.TOP
            vertical -> Side.BOTTOM
            placeBefore -> Side.LEFT
            else -> Side.RIGHT
        }
        val start = if (placeBefore) before - gap - length else after + gap
        val main = clampToWindow(start, length, windowLength)

        val edge = if (vertical) popupContentSize.width else popupContentSize.height
        val crossWindow = if (vertical) windowSize.width else windowSize.height
        val center = if (vertical) anchorBounds.center.x else anchorBounds.center.y
        val clearance = inset.coerceIn(0, edge / 2)
        val fromStart = when (align) {
            Align.START -> clearance
            Align.CENTER -> edge / 2
            Align.END -> edge - clearance
        }
        val mirrored = vertical && layoutDirection == LayoutDirection.Rtl
        val preferredOffset = if (mirrored) edge - fromStart else fromStart
        val cross = clampToWindow(center - preferredOffset, edge, crossWindow)
        val tailOffset = (center - cross).coerceIn(clearance, edge - clearance)
        onPlaced(BubblePlacement(resolvedSide, tailOffset))
        return if (vertical) IntOffset(cross, main) else IntOffset(main, cross)
    }

    /**
     * Reduces the margin when the window is too small for both margins and the content.
     *
     * @param start Requested coordinate in pixels.
     * @param length Popup extent on this axis in pixels.
     * @param window Available extent on this axis in pixels.
     */
    private fun clampToWindow(start: Int, length: Int, window: Int): Int {
        val space = (window - length).coerceAtLeast(0)
        val padding = margin.coerceIn(0, space / 2)
        return start.coerceIn(padding, space - padding)
    }
}
