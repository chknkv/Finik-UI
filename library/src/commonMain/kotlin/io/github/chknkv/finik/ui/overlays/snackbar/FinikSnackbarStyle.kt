package io.github.chknkv.finik.ui.overlays.snackbar

import androidx.compose.runtime.Immutable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.unit.Dp
import io.github.chknkv.finik.ui.foundation.icon.FinikIconStyle
import io.github.chknkv.finik.ui.foundation.surface.FinikSurfaceStyle

/**
 * Complete appearance of a [FinikSnackbar].
 *
 * @property surfaceStyle Container fill, shape and padding. The outline is hidden.
 * @property iconStyle Size and tint of the optional leading image.
 * @property titleStyle Message typography including its color.
 * @property subtitleStyle Supporting typography including its color.
 * @property actionStyle Action typography including its color.
 * @property closeColor Color of the close glyph.
 * @property closeSize Side of the square occupied by the close glyph.
 * @property closeStrokeWidth Thickness of each stroke in the close glyph.
 * @property controlSize Minimum touch target for each button.
 * @property contentGap Horizontal space between the image, message and controls.
 * @property textGap Vertical space between title and subtitle.
 * @property textPadding Vertical padding above and below the message.
 * @property minMessageWidth Minimum text width at normal font scale before controls move below
 * the message. Larger font scales increase the threshold.
 */
@Immutable
data class FinikSnackbarStyle(
    val surfaceStyle: FinikSurfaceStyle,
    val iconStyle: FinikIconStyle,
    val titleStyle: TextStyle,
    val subtitleStyle: TextStyle,
    val actionStyle: TextStyle,
    val closeColor: Color,
    val closeSize: Dp,
    val closeStrokeWidth: Dp,
    val controlSize: Dp,
    val contentGap: Dp,
    val textGap: Dp,
    val textPadding: Dp,
    val minMessageWidth: Dp,
)
