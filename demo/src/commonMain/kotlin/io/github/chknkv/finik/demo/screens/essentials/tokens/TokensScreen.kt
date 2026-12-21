package io.github.chknkv.finik.demo.screens.essentials.tokens

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import io.github.chknkv.finik.demo.Page
import io.github.chknkv.finik.demo.screens.CatalogGroup

@Composable
internal fun TokensScreen(open: (Page) -> Unit, titleModifier: Modifier) {
    CatalogGroup(
        title = Page.TOKENS.title,
        pages = Page.entries.filter { it.parent == Page.TOKENS },
        open = open,
        titleModifier = titleModifier,
    )
}
