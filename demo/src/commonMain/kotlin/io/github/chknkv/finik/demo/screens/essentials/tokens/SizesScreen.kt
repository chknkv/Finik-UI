package io.github.chknkv.finik.demo.screens.essentials.tokens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import io.github.chknkv.finik.demo.CatalogText
import io.github.chknkv.finik.ui.theme.config.ColorTokens
import io.github.chknkv.finik.ui.theme.config.SizeTokens
import io.github.chknkv.finik.ui.theme.config.getSize
import io.github.chknkv.finik.ui.theme.config.getThemedColor

@Composable
internal fun SizesScreen() {
    val accent = ColorTokens.Accent.getThemedColor()
    val height = SizeTokens.Spacing8.getSize()
    SizeTokens.entries.forEach { token ->
        val size = token.getSize()
        Column(verticalArrangement = Arrangement.spacedBy(SizeTokens.Spacing6.getSize())) {
            TokenDetails(token.name, CatalogText.size(size.value.display()))
            // The parent constrains the swatch width. Keep the label exact even at zero.
            Box(Modifier.width(size).height(height).background(accent))
        }
    }
}
