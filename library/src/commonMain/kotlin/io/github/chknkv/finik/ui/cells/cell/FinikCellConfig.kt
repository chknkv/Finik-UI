package io.github.chknkv.finik.ui.cells.cell

import androidx.compose.runtime.Immutable
import androidx.compose.ui.graphics.painter.Painter
import io.github.chknkv.finik.ui.datadisplay.label.FinikLabelConfig

/**
 * Localized content and display options for a [FinikCell].
 *
 * @property title Non-blank primary text.
 * @property subtitle Optional supporting text. A null value omits the second text block and its gap.
 * @property icon Decorative leading image, or null to omit the image and its badge. Include
 * any information the image conveys in [title] or [subtitle].
 * @property label Optional status, counter or dot before the chevron, or at the end of the row
 * when [showChevron] is false. Null omits the label and its gap. For a dot without text,
 * include its meaning in [title] or [subtitle].
 * @property showChevron Shows a decorative arrow toward the end of the row. Defaults to false
 * and does not affect whether the row is clickable.
 * @property divider Draws a full-width bottom divider by default. A group manages its own
 * dividers and ignores this flag.
 * @property titleMaxLines Positive title line limit. Defaults to one line with ellipsis.
 * @property subtitleMaxLines Positive subtitle line limit. Defaults to five lines with ellipsis.
 * @throws IllegalArgumentException If [title] is blank or either line limit is less than one.
 */
@Immutable
data class FinikCellConfig(
    val title: String,
    val subtitle: String? = null,
    val icon: Painter? = null,
    val label: FinikLabelConfig? = null,
    val showChevron: Boolean = false,
    val divider: Boolean = true,
    val titleMaxLines: Int = 1,
    val subtitleMaxLines: Int = 5,
) {
    init {
        require(title.isNotBlank()) { "Cell title must not be blank." }
        require(titleMaxLines > 0) { "Cell title line limit must be positive." }
        require(subtitleMaxLines > 0) { "Cell subtitle line limit must be positive." }
    }
}
