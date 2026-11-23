package io.github.chknkv.finik.ui.foundation.surface

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.Dp

/**
 * Wraps [content] in a shaped surface without handling input or merging child semantics.
 * The surface sizes itself to its content. Use a Column or Row inside the slot to arrange
 * multiple children. A visible border reserves its own width outside the content padding.
 *
 * ```kotlin
 * import androidx.compose.runtime.Composable
 * import androidx.compose.ui.unit.dp
 * import io.github.chknkv.finik.ui.datadisplay.label.FinikLabel
 * import io.github.chknkv.finik.ui.datadisplay.label.FinikLabelConfig
 * import io.github.chknkv.finik.ui.foundation.surface.FinikSurface
 * import io.github.chknkv.finik.ui.foundation.surface.FinikSurfaceDefaults
 *
 * @Composable
 * fun GoalCard() {
 *     FinikSurface {
 *         FinikLabel(config = FinikLabelConfig(text = "Weekly goal"))
 *     }
 * }
 *
 * @Composable
 * fun HighlightedGoalCard() {
 *     FinikSurface(
 *         style = FinikSurfaceDefaults.style().copy(outlineWidth = 2.dp),
 *     ) {
 *         FinikLabel(config = FinikLabelConfig(text = "5 of 7 workouts"))
 *     }
 * }
 * ```
 *
 * @param modifier Applied to the surface root before clipping and drawing.
 * @param config Controls outline visibility. The outline is enabled by default.
 * @param style Complete appearance from [FinikSurfaceDefaults.style] or an explicit instance style.
 * @param content Composables placed at the top start of the same box, inside the padding.
 */
@Composable
fun FinikSurface(
    modifier: Modifier = Modifier,
    config: FinikSurfaceConfig = FinikSurfaceConfig(),
    style: FinikSurfaceStyle = FinikSurfaceDefaults.style(),
    content: @Composable () -> Unit,
) {
    val outline = if (config.showOutline && style.outlineWidth > Dp.Hairline) {
        Modifier
            .border(style.outlineWidth, style.outlineColor, style.shape)
            .padding(style.outlineWidth)
    } else {
        Modifier
    }

    Box(
        modifier = modifier
            .clip(style.shape)
            .background(style.backgroundColor)
            .then(outline)
            .padding(horizontal = style.horizontalPadding, vertical = style.verticalPadding),
    ) {
        content()
    }
}
