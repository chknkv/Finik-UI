package io.github.chknkv.finik.demo.screens.essentials.tokens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.text.BasicText
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.isSpecified
import io.github.chknkv.finik.demo.CatalogText
import io.github.chknkv.finik.ui.foundation.surface.FinikSurface
import io.github.chknkv.finik.ui.foundation.surface.FinikSurfaceDefaults
import io.github.chknkv.finik.ui.theme.config.ColorTokens
import io.github.chknkv.finik.ui.theme.config.SizeTokens
import io.github.chknkv.finik.ui.theme.config.TextStyles
import io.github.chknkv.finik.ui.theme.config.getSize
import io.github.chknkv.finik.ui.theme.config.getTextStyle
import io.github.chknkv.finik.ui.theme.config.getThemedColor

@Composable
internal fun TypographyScreen() {
    val primary = ColorTokens.TextPrimary.getThemedColor()
    val surface = FinikSurfaceDefaults.style().copy(horizontalPadding = SizeTokens.Spacing10.getSize())
    Column(verticalArrangement = Arrangement.spacedBy(SizeTokens.Spacing10.getSize())) {
        TextStyles.entries.forEach { token ->
            val style = token.getTextStyle()
            val details = buildList {
                if (style.fontSize.isSpecified) add(style.fontSize.display())
                style.fontWeight?.let { add(CatalogText.weight(it.weight)) }
                if (style.lineHeight.isSpecified) add(CatalogText.lineHeight(style.lineHeight.display()))
            }
            FinikSurface(modifier = Modifier.fillMaxWidth(), style = surface) {
                Column(verticalArrangement = Arrangement.spacedBy(SizeTokens.Spacing12.getSize())) {
                    TokenDetails(token.name, details.joinToString(" · "))
                    BasicText(
                        text = CatalogText.specimen,
                        style = style.copy(color = primary),
                        maxLines = token.specimenLines(),
                        overflow = TextOverflow.Ellipsis,
                    )
                }
            }
        }
    }
}

private fun TextStyles.specimenLines(): Int = when (this) {
    TextStyles.DisplayNumber, TextStyles.DisplayTitle -> 2
    TextStyles.Headline1, TextStyles.Headline2, TextStyles.Headline3,
    TextStyles.TitleLarge, TextStyles.Title, TextStyles.TitleSmall -> 3
    else -> 4
}

private fun TextUnit.display() = value.display() + if (isSp) " sp" else " em"
