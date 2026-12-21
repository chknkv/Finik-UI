package io.github.chknkv.finik.demo.screens.essentials.foundation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import io.github.chknkv.finik.demo.Page
import io.github.chknkv.finik.demo.screens.CatalogGroup

@Composable
internal fun FoundationScreen(open: (Page) -> Unit, titleModifier: Modifier) {
    CatalogGroup(
        title = Page.FOUNDATION.title,
        pages = Page.entries.filter { it.parent == Page.FOUNDATION },
        open = open,
        titleModifier = titleModifier,
    )
}
