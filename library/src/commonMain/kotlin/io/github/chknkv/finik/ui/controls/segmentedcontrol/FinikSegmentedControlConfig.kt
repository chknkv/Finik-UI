package io.github.chknkv.finik.ui.controls.segmentedcontrol

import androidx.compose.runtime.Immutable

/**
 * Defines the content of a [FinikSegmentedControl].
 *
 * @property labelText Localized single-line label above the group.
 * @property options Non-empty list of choices in display order with unique IDs. Treat the
 * list as immutable and supply a new config when the choices change.
 * @throws IllegalArgumentException If the list is empty or IDs repeat.
 */
@Immutable
data class FinikSegmentedControlConfig(
    val labelText: String,
    val options: List<Option>,
) {
    init {
        require(options.isNotEmpty()) { "Provide at least one option." }
        require(options.distinctBy { it.id }.size == options.size) { "Option IDs must be unique." }
    }

    /**
     * A single choice in the group.
     *
     * @property id Stable identifier used for selection even when the options change order.
     * @property labelText Short localized text displayed on one line.
     */
    @Immutable
    data class Option(
        val id: Int,
        val labelText: String,
    )
}
