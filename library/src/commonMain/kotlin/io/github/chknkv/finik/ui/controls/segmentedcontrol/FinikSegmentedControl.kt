package io.github.chknkv.finik.ui.controls.segmentedcontrol

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.PressInteraction
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.selection.selectableGroup
import androidx.compose.foundation.text.BasicText
import androidx.compose.runtime.Composable
import androidx.compose.runtime.key
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.style.TextOverflow
import io.github.chknkv.finik.ui.theme.finikRipple
import kotlinx.coroutines.flow.flow

/**
 * Shows a labeled row of equal-width options with exactly one selection. The caller owns
 * the selection. Supply a bounded width and short labels. Long labels end in an ellipsis.
 *
 * ```kotlin
 * import androidx.compose.runtime.Composable
 * import androidx.compose.runtime.mutableIntStateOf
 * import androidx.compose.runtime.remember
 * import io.github.chknkv.finik.ui.controls.segmentedcontrol.FinikSegmentedControl
 * import io.github.chknkv.finik.ui.controls.segmentedcontrol.FinikSegmentedControlConfig
 * import io.github.chknkv.finik.ui.controls.segmentedcontrol.FinikSegmentedControlConfig.Option
 *
 * @Composable
 * fun LanguagePicker() {
 *     val language = remember { mutableIntStateOf(1) }
 *     FinikSegmentedControl(
 *         config = FinikSegmentedControlConfig("Language", listOf(Option(1, "English"), Option(2, "Русский"))),
 *         selectedId = language.intValue,
 *         onSelectedChange = { language.intValue = it },
 *     )
 * }
 * ```
 *
 * Customize the minimum height and text padding. Each segment remains selectable across its full width.
 *
 * ```kotlin
 * import androidx.compose.runtime.Composable
 * import androidx.compose.runtime.mutableIntStateOf
 * import androidx.compose.runtime.remember
 * import androidx.compose.ui.unit.dp
 * import io.github.chknkv.finik.ui.controls.segmentedcontrol.FinikSegmentedControl
 * import io.github.chknkv.finik.ui.controls.segmentedcontrol.FinikSegmentedControlConfig
 * import io.github.chknkv.finik.ui.controls.segmentedcontrol.FinikSegmentedControlConfig.Option
 * import io.github.chknkv.finik.ui.controls.segmentedcontrol.FinikSegmentedControlDefaults
 *
 * @Composable
 * fun PeriodPicker() {
 *     val period = remember { mutableIntStateOf(7) }
 *     FinikSegmentedControl(
 *         config = FinikSegmentedControlConfig("Period", listOf(Option(7, "Week"), Option(30, "Month"))),
 *         selectedId = period.intValue,
 *         onSelectedChange = { period.intValue = it },
 *         style = FinikSegmentedControlDefaults.style().copy(
 *             minHeight = 48.dp,
 *             segmentHorizontalPadding = 12.dp,
 *         ),
 *     )
 * }
 * ```
 *
 * @param config Group label and options in display order.
 * @param selectedId ID of the current option. Update it together with the options if needed.
 * @param onSelectedChange Receives the ID of a different option when activated. Activating
 * the current option leaves it selected without a ripple, callback or haptic feedback.
 * @param modifier Applied to the column containing the label and the row.
 * @param style Complete appearance, resolved from the nearest theme by default.
 * @throws IllegalArgumentException If [selectedId] is absent from the options.
 */
@Composable
fun FinikSegmentedControl(
    config: FinikSegmentedControlConfig,
    selectedId: Int,
    onSelectedChange: (Int) -> Unit,
    modifier: Modifier = Modifier,
    style: FinikSegmentedControlStyle = FinikSegmentedControlDefaults.style(),
) {
    require(config.options.any { it.id == selectedId }) { "selectedId must match an option." }
    val haptics = LocalHapticFeedback.current
    val ripple = finikRipple()

    Column(modifier = modifier.fillMaxWidth()) {
        BasicText(
            text = config.labelText,
            modifier = Modifier.padding(bottom = style.labelGap),
            style = style.labelTextStyle.copy(color = style.labelColor),
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
        )
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .heightIn(min = style.minHeight)
                .height(IntrinsicSize.Min)
                .clip(style.shape)
                .border(style.outlineWidth, style.outlineColor, style.shape)
                .padding(style.segmentInset)
                .selectableGroup(),
        ) {
            config.options.forEach { option ->
                key(option.id) {
                    val selected = option.id == selectedId
                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .fillMaxHeight()
                            .clip(style.segmentShape)
                            .then(if (selected) Modifier.background(style.selectedBackgroundColor) else Modifier)
                            .selectable(
                                selected = selected,
                                interactionSource = rememberSegmentInteractions(selected),
                                indication = ripple,
                                role = Role.RadioButton,
                                onClick = {
                                    if (!selected) {
                                        haptics.performHapticFeedback(HapticFeedbackType.SegmentTick)
                                        onSelectedChange(option.id)
                                    }
                                },
                            )
                            .padding(
                                horizontal = style.segmentHorizontalPadding,
                                vertical = style.segmentVerticalPadding,
                            ),
                        contentAlignment = Alignment.Center,
                    ) {
                        BasicText(
                            text = option.labelText,
                            style = style.segmentTextStyle.copy(
                                color = if (selected) style.selectedTextColor else style.textColor,
                            ),
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                        )
                    }
                }
            }
        }
    }
}

/**
 * Keeps focus and hover feedback active when pressing the current option has no effect.
 *
 * @param selected Whether the option is already selected when a press starts.
 */
@Composable
private fun rememberSegmentInteractions(selected: Boolean): MutableInteractionSource {
    val isSelected = rememberUpdatedState(selected)
    return remember {
        val source = MutableInteractionSource()
        object : MutableInteractionSource by source {
            override val interactions = flow {
                // Pair each end event with its press even if selection changes mid-gesture.
                val ignored = mutableSetOf<PressInteraction.Press>()
                source.interactions.collect { interaction ->
                    val skip = when (interaction) {
                        is PressInteraction.Press -> isSelected.value && ignored.add(interaction)
                        is PressInteraction.Release -> ignored.remove(interaction.press)
                        is PressInteraction.Cancel -> ignored.remove(interaction.press)
                        else -> false
                    }
                    if (!skip) emit(interaction)
                }
            }
        }
    }
}
