package io.github.chknkv.finik.demo.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.text.BasicText
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalWindowInfo
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import io.github.chknkv.finik.demo.CatalogText
import io.github.chknkv.finik.ui.foundation.divider.FinikDivider
import io.github.chknkv.finik.ui.theme.config.ColorTokens
import io.github.chknkv.finik.ui.theme.config.SizeTokens
import io.github.chknkv.finik.ui.theme.config.TextStyles
import io.github.chknkv.finik.ui.theme.config.getSize
import io.github.chknkv.finik.ui.theme.config.getTextStyle
import io.github.chknkv.finik.ui.theme.config.getThemedColor

@Composable
internal fun SampleColumn(content: @Composable () -> Unit) {
    Column(verticalArrangement = Arrangement.spacedBy(SizeTokens.Spacing12.getSize())) {
        SectionTitle(CatalogText.default)
        content()
    }
}

@Composable
internal fun SectionTitle(text: String) {
    BasicText(
        text = text,
        modifier = Modifier.semantics { heading() },
        style = TextStyles.Headline3.getTextStyle().copy(color = ColorTokens.TextPrimary.getThemedColor()),
    )
}

@Composable
internal fun NextSection(text: String) {
    // The column contributes 12 dp on each side. The remaining 20 dp brings the gap to 32 dp.
    Box(
        modifier = Modifier.fillMaxWidth().padding(vertical = SizeTokens.Spacing20.getSize()),
        contentAlignment = Alignment.Center,
    ) {
        FinikDivider(modifier = Modifier.width(LocalWindowInfo.current.containerDpSize.width * 0.65f))
    }
    SectionTitle(text)
}

@Composable
internal fun SampleCaption(text: String, style: TextStyles = TextStyles.Label) {
    BasicText(
        text = text,
        modifier = Modifier.semantics { heading() },
        style = style.getTextStyle().copy(color = ColorTokens.TextSecondary.getThemedColor()),
    )
}
