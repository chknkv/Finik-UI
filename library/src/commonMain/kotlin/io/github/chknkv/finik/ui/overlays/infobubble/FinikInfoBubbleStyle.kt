package io.github.chknkv.finik.ui.overlays.infobubble

import androidx.compose.runtime.Immutable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.unit.Dp

/**
 * Resolved appearance and geometry of a [FinikInfoBubble]. Start with
 * [FinikInfoBubbleDefaults.style] and copy only the properties that should change.
 *
 * @property backgroundColor Fill of the body and both tail dots.
 * @property titleColor Heading color, overriding the color in [titleStyle].
 * @property subtitleColor Explanation color, overriding the color in [subtitleStyle].
 * @property titleStyle Typography for the single-line heading.
 * @property subtitleStyle Typography for the explanation below the heading.
 * @property shape Shape of the body. Both tail dots remain circular.
 * @property minWidth Preferred minimum body width, including horizontal padding.
 * @property maxWidth Maximum body width. Available window space may limit it further.
 * @property horizontalPadding Space between the text and each horizontal end of the body.
 * @property verticalPadding Space above and below the text block.
 * @property textGap Space between the heading and explanation.
 * @property tailGap Space between the body and the large dot.
 * @property largeDotSize Diameter of the dot nearest the body.
 * @property dotGap Space between the two dots.
 * @property smallDotSize Diameter of the dot nearest the anchor.
 * @property anchorGap Space between the small dot and the anchor.
 * @property tailInset Minimum distance from the tail axis to either end of the body edge.
 * @property screenMargin Preferred clearance between the popup and the window edges.
 */
@Immutable
data class FinikInfoBubbleStyle(
    val backgroundColor: Color,
    val titleColor: Color,
    val subtitleColor: Color,
    val titleStyle: TextStyle,
    val subtitleStyle: TextStyle,
    val shape: Shape,
    val minWidth: Dp,
    val maxWidth: Dp,
    val horizontalPadding: Dp,
    val verticalPadding: Dp,
    val textGap: Dp,
    val tailGap: Dp,
    val largeDotSize: Dp,
    val dotGap: Dp,
    val smallDotSize: Dp,
    val anchorGap: Dp,
    val tailInset: Dp,
    val screenMargin: Dp,
)
