package io.github.chknkv.finik.demo.screens.essentials.tokens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.asPaddingValues
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicText
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.dp
import io.github.chknkv.finik.demo.CatalogText
import io.github.chknkv.finik.demo.Page
import io.github.chknkv.finik.demo.catalogPalette
import io.github.chknkv.finik.demo.screens.SectionTitle
import io.github.chknkv.finik.ui.theme.config.ColorTokens
import io.github.chknkv.finik.ui.theme.config.SizeTokens
import io.github.chknkv.finik.ui.theme.config.TextStyles
import io.github.chknkv.finik.ui.theme.config.getSize
import io.github.chknkv.finik.ui.theme.config.getTextStyle
import io.github.chknkv.finik.ui.theme.config.getThemedColor

@Composable
internal fun ColorsScreen(modifier: Modifier, titleModifier: Modifier) {
    val gap = SizeTokens.ScreenSectionGap.getSize()
    val bottomInset = WindowInsets.safeDrawing.asPaddingValues().calculateBottomPadding()
    LazyColumn(
        modifier = modifier,
        contentPadding = PaddingValues(top = gap, bottom = gap + bottomInset),
        verticalArrangement = Arrangement.spacedBy(SizeTokens.ScreenControlContentGap.getSize()),
    ) {
        item {
            BasicText(
                text = Page.COLORS.title,
                modifier = titleModifier.semantics { heading() },
                style = TextStyles.Headline1.getTextStyle().copy(color = ColorTokens.TextPrimary.getThemedColor()),
            )
        }
        item { SectionTitle(CatalogText.themeTokens) }
        items(ColorTokens.entries) { token ->
            ColorSwatch(token.name, token.getThemedColor())
        }
        item { SectionTitle(CatalogText.palette) }
        items(catalogPalette) { (name, color) ->
            ColorSwatch(name, color)
        }
    }
}

@Composable
private fun ColorSwatch(name: String, color: Color) {
    val shape = RoundedCornerShape(SizeTokens.Spacing12.getSize())
    val stroke = SizeTokens.StrokeWidthThin.getSize()
    val border = ColorTokens.TextPrimary.getThemedColor().copy(alpha = 0.32f)
    val argb = color.toArgb().toUInt().toString(16).padStart(8, '0').uppercase()
    val hex = if (color.alpha == 1f) argb.takeLast(6) else argb
    Row(
        modifier = Modifier.fillMaxWidth().semantics(mergeDescendants = true) { },
        horizontalArrangement = Arrangement.spacedBy(SizeTokens.Spacing12.getSize()),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Box(Modifier.size(48.dp).background(color, shape).border(stroke, border, shape))
        TokenDetails(name, "#$hex")
    }
}
