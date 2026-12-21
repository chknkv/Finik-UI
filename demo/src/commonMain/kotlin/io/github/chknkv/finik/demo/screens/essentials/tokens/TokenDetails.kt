package io.github.chknkv.finik.demo.screens.essentials.tokens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.text.BasicText
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.semantics
import io.github.chknkv.finik.ui.theme.config.ColorTokens
import io.github.chknkv.finik.ui.theme.config.TextStyles
import io.github.chknkv.finik.ui.theme.config.getTextStyle
import io.github.chknkv.finik.ui.theme.config.getThemedColor

@Composable
internal fun TokenDetails(name: String, value: String) {
    Column(modifier = Modifier.semantics(mergeDescendants = true) { }) {
        BasicText(name, style = TextStyles.TitleSmall.getTextStyle().copy(color = ColorTokens.TextPrimary.getThemedColor()))
        if (value.isNotEmpty()) {
            BasicText(value, style = TextStyles.BodySmall.getTextStyle().copy(color = ColorTokens.TextSecondary.getThemedColor()))
        }
    }
}

internal fun Float.display() = toString().removeSuffix(".0")
