package io.github.chknkv.finik.demo.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.asPaddingValues
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyListState
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import io.github.chknkv.finik.demo.CatalogText
import io.github.chknkv.finik.demo.Page
import io.github.chknkv.finik.demo.appearanceOptions
import io.github.chknkv.finik.demo.homeGroups
import io.github.chknkv.finik.demo.session.AppSession
import io.github.chknkv.finik.demo.session.AppTheme
import io.github.chknkv.finik.ui.controls.segmentedcontrol.FinikSegmentedControl
import io.github.chknkv.finik.ui.controls.segmentedcontrol.FinikSegmentedControlConfig
import io.github.chknkv.finik.ui.theme.config.SizeTokens
import io.github.chknkv.finik.ui.theme.config.getSize

@Composable
internal fun HomeScreen(
    theme: AppTheme,
    listState: LazyListState,
    open: (Page) -> Unit,
    modifier: Modifier = Modifier,
) {
    val gap = SizeTokens.ScreenSectionGap.getSize()
    val bottomInset = WindowInsets.safeDrawing.asPaddingValues().calculateBottomPadding()
    Column(modifier) {
        Appearance(theme, Modifier.fillMaxWidth().padding(vertical = gap))
        LazyColumn(
            modifier = Modifier.fillMaxWidth().weight(1f),
            state = listState,
            contentPadding = PaddingValues(bottom = gap + bottomInset),
            verticalArrangement = Arrangement.spacedBy(SizeTokens.ScreenControlContentGap.getSize()),
        ) {
            items(homeGroups, key = { it.first.name }) { (group, pages) ->
                CatalogGroup(group.title, pages, open)
            }
        }
    }
}

@Composable
private fun Appearance(theme: AppTheme, modifier: Modifier) {
    val config = remember {
        FinikSegmentedControlConfig(
            labelText = CatalogText.appearance,
            options = appearanceOptions.map { (mode, title) -> FinikSegmentedControlConfig.Option(mode.id, title) },
        )
    }
    FinikSegmentedControl(
        config = config,
        selectedId = theme.id,
        onSelectedChange = { id -> AppSession.setTheme(AppTheme.entries.first { it.id == id }) },
        modifier = modifier,
    )
}
