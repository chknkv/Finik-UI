package io.github.chknkv.finik.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.ProvidableCompositionLocal
import androidx.compose.runtime.ReadOnlyComposable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.node.CompositionLocalConsumerModifierNode
import androidx.compose.ui.node.currentValueOf
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.unit.Dp
import io.github.chknkv.finik.ui.theme.config.ComponentColorsTokens
import io.github.chknkv.finik.ui.theme.config.ComponentSizeTokens
import io.github.chknkv.finik.ui.theme.config.TextStyles
import io.github.chknkv.finik.ui.theme.config.darkThemeTokensMap
import io.github.chknkv.finik.ui.theme.config.getSize
import io.github.chknkv.finik.ui.theme.config.getTextStyle
import io.github.chknkv.finik.ui.theme.config.getThemedColor
import io.github.chknkv.finik.ui.theme.config.lightThemeTokensMap
import io.github.chknkv.finik.ui.theme.config.sizeTokensMap
import io.github.chknkv.finik.ui.theme.config.textStylesMap

/**
 * Provides design system tokens to an app's Compose hierarchy and optionally updates the
 * system bar icon contrast. Wrap the app's root content in this composable.
 *
 * ```kotlin
 * import androidx.compose.foundation.background
 * import androidx.compose.foundation.layout.Box
 * import androidx.compose.foundation.layout.fillMaxSize
 * import androidx.compose.foundation.layout.padding
 * import androidx.compose.runtime.Composable
 * import androidx.compose.ui.Modifier
 * import io.github.chknkv.finik.ui.theme.FinikTheme
 * import io.github.chknkv.finik.ui.theme.config.ComponentColorsTokens
 * import io.github.chknkv.finik.ui.theme.config.ComponentSizeTokens
 * import io.github.chknkv.finik.ui.theme.config.getSize
 * import io.github.chknkv.finik.ui.theme.config.getThemedColor
 *
 * @Composable
 * fun App(content: @Composable () -> Unit) {
 *     FinikTheme(darkTheme = null) {
 *         Box(
 *             modifier = Modifier
 *                 .fillMaxSize()
 *                 .background(ComponentColorsTokens.Background.getThemedColor())
 *                 .padding(horizontal = ComponentSizeTokens.ScreenPaddingHorizontal.getSize()),
 *         ) {
 *             content()
 *         }
 *     }
 * }
 * ```
 *
 * @param darkTheme Pass `true` for the dark theme or `false` for the light theme. The default
 * `null` follows the system theme.
 * @param applySystemBarsAppearance Whether to update system bar icon contrast. Set it to `false`
 * when a screen or the platform host manages the bars.
 * @param content The component hierarchy to which the theme applies.
 */
@Composable
fun FinikTheme(
    darkTheme: Boolean? = null,
    applySystemBarsAppearance: Boolean = true,
    content: @Composable () -> Unit,
) {
    val isDark = darkTheme ?: isSystemInDarkTheme()
    if (applySystemBarsAppearance) {
        SystemBarsAppearance(isDark = isDark)
    }

    CompositionLocalProvider(
        LocalComponentColorsTokens provides getColorsThemeTokens(isDark),
        LocalTextStyles provides textStylesMap(),
        LocalIsDarkTheme provides isDark,
    ) {
        content()
    }
}

/**
 * Exposes color, size, and text style token maps from the current composition.
 *
 * Inside [FinikTheme], the maps reflect the active theme. Outside it, they use the default
 * light colors, shared size scale, and default typography map. Use [getThemedColor], [getSize],
 * or [getTextStyle] to resolve a single token.
 */
object FinikTheme {

    /** Maps semantic color tokens to colors for the active theme. */
    val componentColorsTokens: Map<ComponentColorsTokens, Color>
        @Composable
        @ReadOnlyComposable
        get() = LocalComponentColorsTokens.current

    /** Maps semantic size tokens to values on the shared size scale. */
    val componentSizeTokens: Map<ComponentSizeTokens, Dp>
        @Composable
        @ReadOnlyComposable
        get() = LocalComponentSizeTokens.current

    /** Maps semantic text style tokens to styles on the active typography scale. */
    val textStyles: Map<TextStyles, TextStyle>
        @Composable
        @ReadOnlyComposable
        get() = LocalTextStyles.current
}

/**
 * Supplies the active color map to descendants of [FinikTheme], with light colors as the fallback.
 * A static local invalidates the entire provided subtree when the theme changes.
 */
internal val LocalComponentColorsTokens: ProvidableCompositionLocal<Map<ComponentColorsTokens, Color>> =
    staticCompositionLocalOf { lightThemeTokensMap() }

/**
 * Supplies the size scale shared by both themes through a static local. Consumers can access
 * it through [getSize] and [FinikTheme.componentSizeTokens].
 */
internal val LocalComponentSizeTokens: ProvidableCompositionLocal<Map<ComponentSizeTokens, Dp>> =
    staticCompositionLocalOf { sizeTokensMap() }

/**
 * Supplies the typography map to descendants of [FinikTheme]. The static local invalidates
 * the provided subtree if the map changes. Its default map also supports previews and isolated
 * tests that render outside the theme.
 */
internal val LocalTextStyles: ProvidableCompositionLocal<Map<TextStyles, TextStyle>> =
    staticCompositionLocalOf { textStylesMap() }

/**
 * Exposes the resolved dark theme flag to library components, including those that open a separate
 * window over the host Activity and need to match its system bar icon contrast. The flag includes
 * explicit [FinikTheme] overrides that a direct system theme lookup would miss.
 */
internal val LocalIsDarkTheme: ProvidableCompositionLocal<Boolean> =
    staticCompositionLocalOf { false }

/** Returns the color token map for the selected theme. */
private fun getColorsThemeTokens(isDarkTheme: Boolean): Map<ComponentColorsTokens, Color> =
    if (isDarkTheme) darkThemeTokensMap() else lightThemeTokensMap()

/**
 * Reads the current color map from a modifier node outside a composable scope. This lets nodes
 * resolve theme colors in code such as `DrawModifierNode.draw()`, where [getThemedColor] is
 * unavailable.
 */
internal fun CompositionLocalConsumerModifierNode.currentComponentColorsTokens(): Map<ComponentColorsTokens, Color> =
    currentValueOf(LocalComponentColorsTokens)
