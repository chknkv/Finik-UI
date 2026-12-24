package io.github.chknkv.finik.demo.screens.loading

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.dp
import io.github.chknkv.finik.demo.CatalogText
import io.github.chknkv.finik.demo.Page
import io.github.chknkv.finik.demo.screens.NextSection
import io.github.chknkv.finik.demo.screens.SampleCaption
import io.github.chknkv.finik.demo.screens.SampleColumn
import io.github.chknkv.finik.ui.loading.loader.FinikLoader
import io.github.chknkv.finik.ui.loading.loader.FinikLoaderConfig
import io.github.chknkv.finik.ui.loading.loader.FinikLoaderDefaults
import io.github.chknkv.finik.ui.theme.FinikComponentStyles
import io.github.chknkv.finik.ui.theme.FinikTheme
import io.github.chknkv.finik.ui.theme.config.ColorTokens
import io.github.chknkv.finik.ui.theme.config.SizeTokens
import io.github.chknkv.finik.ui.theme.config.getSize
import io.github.chknkv.finik.ui.theme.config.getThemedColor

@Composable
internal fun FinikLoaderScreen() {
    SampleColumn {
        FinikLoader(
            config = FinikLoaderConfig(),
            modifier = Modifier.fillMaxWidth().semantics { contentDescription = CatalogText.loading },
        )

        NextSection(CatalogText.variants)
        FlowRow(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly,
            verticalArrangement = Arrangement.spacedBy(SizeTokens.Spacing12.getSize()),
        ) {
            FinikLoaderConfig.Size.entries.forEach { size ->
                FinikLoader(config = FinikLoaderConfig(size = size, text = CatalogText.option(size)))
            }
        }
        FinikLoader(
            config = FinikLoaderConfig(text = CatalogText.loadingDetails),
            modifier = Modifier.fillMaxWidth(),
        )

        NextSection(CatalogText.overrides)
        LoaderStyleSamples()
    }
}

@Composable
private fun LoaderStyleSamples() {
    val gap = SizeTokens.Spacing8.getSize()
    val config = FinikLoaderConfig(text = CatalogText.loadingArticles, maxLines = 1)
    FlowRow(
        horizontalArrangement = Arrangement.spacedBy(gap),
        verticalArrangement = Arrangement.spacedBy(gap),
        maxItemsInEachRow = 2,
    ) {
        FinikLoader(config = config)
        FinikTheme(colors = mapOf(ColorTokens.Accent to ColorTokens.Warning.getThemedColor())) {
            FinikLoader(config = config.copy(text = Page.TOKENS.title))
            FinikTheme(components = FinikComponentStyles(loader = { it.copy(strokeWidth = 4.dp) })) {
                FinikLoader(config = config.copy(text = CatalogText.component))
                FinikLoader(
                    config = config.copy(text = CatalogText.instance),
                    style = FinikLoaderDefaults.style(config.size).copy(
                        indicatorColor = ColorTokens.TextPrimary.getThemedColor(),
                        diameter = 32.dp,
                    ),
                )
            }
        }
    }
}
