package io.github.chknkv.finik.demo

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.WindowInsetsSides
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.only
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.text.BasicText
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.semantics.CustomAccessibilityAction
import androidx.compose.ui.semantics.customActions
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.paneTitle
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import io.github.chknkv.finik.demo.screens.HomeScreen
import io.github.chknkv.finik.demo.screens.TodoScreen
import io.github.chknkv.finik.demo.screens.cells.FinikCellGroupScreen
import io.github.chknkv.finik.demo.screens.cells.FinikCellScreen
import io.github.chknkv.finik.demo.screens.controls.FinikSegmentedControlScreen
import io.github.chknkv.finik.demo.screens.datadisplay.FinikLabelScreen
import io.github.chknkv.finik.demo.screens.loading.FinikLoaderScreen
import io.github.chknkv.finik.demo.screens.essentials.foundation.FinikDividerScreen
import io.github.chknkv.finik.demo.screens.essentials.foundation.FinikIconScreen
import io.github.chknkv.finik.demo.screens.essentials.foundation.FinikSurfaceScreen
import io.github.chknkv.finik.demo.screens.essentials.foundation.FoundationScreen
import io.github.chknkv.finik.demo.screens.essentials.tokens.ColorsScreen
import io.github.chknkv.finik.demo.screens.essentials.tokens.SizesScreen
import io.github.chknkv.finik.demo.screens.essentials.tokens.TokensScreen
import io.github.chknkv.finik.demo.screens.essentials.tokens.TypographyScreen
import io.github.chknkv.finik.demo.screens.overlays.FinikInfoBubbleScreen
import io.github.chknkv.finik.demo.screens.overlays.FinikSnackbarScreen
import io.github.chknkv.finik.demo.session.AppSession
import io.github.chknkv.finik.demo.session.AppTheme
import io.github.chknkv.finik.ui.theme.FinikTheme
import io.github.chknkv.finik.ui.theme.config.ColorTokens
import io.github.chknkv.finik.ui.theme.config.SizeTokens
import io.github.chknkv.finik.ui.theme.config.TextStyles
import io.github.chknkv.finik.ui.theme.config.getSize
import io.github.chknkv.finik.ui.theme.config.getTextStyle
import io.github.chknkv.finik.ui.theme.config.getThemedColor

/** Hosts the Catalog and applies the saved appearance preference. */
@Composable
fun FinikApp() {
    val homeList = rememberLazyListState()
    val fixedInsets = WindowInsets.safeDrawing.only(WindowInsetsSides.Top + WindowInsetsSides.Horizontal)
    val bottomInset = WindowInsets.safeDrawing.only(WindowInsetsSides.Bottom)
    val appTheme by AppSession.theme.collectAsState()
    CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Ltr) {
        FinikTheme(darkTheme = appTheme.toDarkThemeFlag()) {
            Box(Modifier.fillMaxSize().background(ColorTokens.Background.getThemedColor())) {
                CatalogNavigation { page, scroll, visible, open, back ->
                    Box(
                        modifier = Modifier.fillMaxSize()
                            .windowInsetsPadding(fixedInsets)
                            .padding(horizontal = SizeTokens.ScreenPaddingHorizontal.getSize())
                            .semantics { paneTitle = page.title },
                        contentAlignment = Alignment.TopCenter,
                    ) {
                        val screen = Modifier.widthIn(max = 480.dp).fillMaxSize()
                        val backAction = Modifier.semantics {
                            customActions = listOf(CustomAccessibilityAction(CatalogText.back, back))
                        }
                        val samples = screen.verticalScroll(scroll)
                            .windowInsetsPadding(bottomInset)
                            .padding(vertical = SizeTokens.ScreenSectionGap.getSize())
                        when {
                            page == Page.HOME -> HomeScreen(appTheme, homeList, open, screen)
                            page == Page.COLORS -> ColorsScreen(screen, backAction)
                            page.task != null -> TodoScreen(
                                page.task,
                                screen.windowInsetsPadding(bottomInset),
                                backAction,
                            )
                            page == Page.SNACKBAR -> FinikSnackbarScreen(visible, samples) {
                                PageTitle(page, backAction)
                            }
                            else -> Column(
                                modifier = samples,
                                verticalArrangement = Arrangement.spacedBy(SizeTokens.ScreenControlContentGap.getSize()),
                            ) {
                                when (page) {
                                    Page.TOKENS -> TokensScreen(open, backAction)
                                    Page.FOUNDATION -> FoundationScreen(open, backAction)
                                    else -> PageContent(page, visible, backAction)
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun PageTitle(page: Page, titleModifier: Modifier) {
    BasicText(
        text = page.title,
        modifier = titleModifier.semantics { heading() },
        style = TextStyles.Headline1.getTextStyle().copy(color = ColorTokens.TextPrimary.getThemedColor()),
    )
}

@Composable
private fun PageContent(page: Page, visible: Boolean, titleModifier: Modifier) {
    PageTitle(page, titleModifier)
    when (page) {
        Page.SIZES -> SizesScreen()
        Page.TYPOGRAPHY -> TypographyScreen()
        Page.DIVIDER -> FinikDividerScreen()
        Page.ICON -> FinikIconScreen()
        Page.SURFACE -> FinikSurfaceScreen()
        Page.CELL -> FinikCellScreen()
        Page.CELL_GROUP -> FinikCellGroupScreen()
        Page.SEGMENTS -> FinikSegmentedControlScreen()
        Page.LABEL -> FinikLabelScreen()
        Page.LOADER -> FinikLoaderScreen()
        Page.BUBBLE -> FinikInfoBubbleScreen(visible)
        else -> error("Missing samples for ${page.name}")
    }
}

/** Maps the Catalog's appearance preference to the Compose and iOS theme override. */
internal fun AppTheme.toDarkThemeFlag(): Boolean? = when (this) {
    AppTheme.SYSTEM -> null
    AppTheme.LIGHT -> false
    AppTheme.DARK -> true
}
