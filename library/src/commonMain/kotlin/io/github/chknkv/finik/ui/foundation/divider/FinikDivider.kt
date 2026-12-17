package io.github.chknkv.finik.ui.foundation.divider

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.wrapContentWidth
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

/**
 * Separates adjacent items with a decorative horizontal line. The divider adds no
 * accessibility label or focus target.
 *
 * The root fills the available width. Use `Modifier.padding(start = textInset)` to align
 * the line with text after a leading icon. The fraction and alignment apply inside that
 * padding. In a horizontally scrolling container, supply a bounded width via [modifier].
 *
 * ```kotlin
 * import androidx.compose.runtime.Composable
 * import androidx.compose.ui.Alignment
 * import androidx.compose.ui.unit.dp
 * import io.github.chknkv.finik.ui.foundation.divider.FinikDivider
 * import io.github.chknkv.finik.ui.foundation.divider.FinikDividerConfig
 * import io.github.chknkv.finik.ui.foundation.divider.FinikDividerDefaults
 * import io.github.chknkv.finik.ui.theme.FinikTheme
 * import io.github.chknkv.finik.ui.theme.config.ColorTokens
 * import io.github.chknkv.finik.ui.theme.config.getThemedColor
 *
 * @Composable
 * fun RowDivider() {
 *     FinikTheme {
 *         FinikDivider()
 *     }
 * }
 *
 * @Composable
 * fun SectionDivider() {
 *     FinikTheme {
 *         FinikDivider(
 *             config = FinikDividerConfig(widthFraction = 0.75f, alignment = Alignment.End),
 *             style = FinikDividerDefaults.style().copy(
 *                 color = ColorTokens.Accent.getThemedColor(),
 *                 thickness = 2.dp,
 *             ),
 *         )
 *     }
 * }
 * ```
 *
 * @param config Line length and alignment. Defaults to a full-width line.
 * @param modifier Applied to the root before sizing and aligning the line.
 * @param style Complete appearance from [FinikDividerDefaults.style] or an explicit instance style.
 */
@Composable
fun FinikDivider(
    modifier: Modifier = Modifier,
    config: FinikDividerConfig = FinikDividerConfig(),
    style: FinikDividerStyle = FinikDividerDefaults.style(),
) {
    Spacer(
        modifier = modifier
            .fillMaxWidth()
            .wrapContentWidth(config.alignment)
            .fillMaxWidth(config.widthFraction)
            .height(style.thickness)
            .background(style.color),
    )
}
