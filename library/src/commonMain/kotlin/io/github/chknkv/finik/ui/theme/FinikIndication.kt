package io.github.chknkv.finik.ui.theme

import androidx.compose.foundation.IndicationNodeFactory
import androidx.compose.foundation.interaction.FocusInteraction
import androidx.compose.foundation.interaction.HoverInteraction
import androidx.compose.foundation.interaction.Interaction
import androidx.compose.foundation.interaction.InteractionSource
import androidx.compose.foundation.interaction.PressInteraction
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.drawscope.ContentDrawScope
import androidx.compose.ui.node.CompositionLocalConsumerModifierNode
import androidx.compose.ui.node.DelegatableNode
import androidx.compose.ui.node.DrawModifierNode
import androidx.compose.ui.node.invalidateDraw
import io.github.chknkv.finik.ui.theme.config.ColorTokens
import io.github.chknkv.finik.ui.theme.config.Shade10
import kotlinx.coroutines.launch

/** Default interaction feedback for Foundation controls inside [FinikTheme]. */
internal data object FinikIndication : IndicationNodeFactory {

    /**
     * Creates independent feedback for one control.
     *
     * @param interactionSource Press, focus and hover events emitted by the control.
     */
    override fun create(interactionSource: InteractionSource): DelegatableNode =
        FinikIndicationNode(interactionSource)
}

/**
 * Draws one overlay even when multiple interactions overlap.
 *
 * @property source Interaction stream for the attached control.
 */
private class FinikIndicationNode(
    private val source: InteractionSource,
) : Modifier.Node(), DrawModifierNode, CompositionLocalConsumerModifierNode {
    private val active = mutableListOf<Interaction>()

    /** Tracks each interaction until its matching end event, including cancelled presses. */
    override fun onAttach() {
        coroutineScope.launch {
            source.interactions.collect { interaction ->
                when (interaction) {
                    is PressInteraction.Press, is HoverInteraction.Enter, is FocusInteraction.Focus ->
                        active.add(interaction)
                    is PressInteraction.Release -> active.remove(interaction.press)
                    is PressInteraction.Cancel -> active.remove(interaction.press)
                    is HoverInteraction.Exit -> active.remove(interaction.enter)
                    is FocusInteraction.Unfocus -> active.remove(interaction.focus)
                    else -> return@collect
                }
                invalidateDraw()
            }
        }
    }

    /** Discards unfinished interactions before the node can be reused. */
    override fun onDetach() {
        active.clear()
    }

    /**
     * Gives the themed press overlay priority over the standard focus and hover shading.
     *
     * @receiver Drawing scope bounded by the interactive element.
     */
    override fun ContentDrawScope.draw() {
        drawContent()
        if (active.isEmpty()) return

        val color = if (active.any { it is PressInteraction.Press }) {
            currentColorTokens().getValue(ColorTokens.PressedOverlay)
        } else {
            Shade10
        }
        drawRect(color)
    }
}
