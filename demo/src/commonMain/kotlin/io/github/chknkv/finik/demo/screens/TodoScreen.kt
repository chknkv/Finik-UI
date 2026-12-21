package io.github.chknkv.finik.demo.screens

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.text.BasicText
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import io.github.chknkv.finik.demo.CatalogText
import io.github.chknkv.finik.ui.theme.config.ColorTokens
import io.github.chknkv.finik.ui.theme.config.TextStyles
import io.github.chknkv.finik.ui.theme.config.getTextStyle
import io.github.chknkv.finik.ui.theme.config.getThemedColor

@Composable
internal fun TodoScreen(task: Int, modifier: Modifier, titleModifier: Modifier) {
    Box(modifier, contentAlignment = Alignment.Center) {
        BasicText(
            text = CatalogText.pendingTask(task),
            modifier = titleModifier.semantics { heading() },
            style = TextStyles.Headline3.getTextStyle().copy(color = ColorTokens.TextPrimary.getThemedColor()),
        )
    }
}
