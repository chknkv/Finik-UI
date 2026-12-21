package io.github.chknkv.finik.ui.theme

import androidx.compose.foundation.LocalIndication
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.ProvidableCompositionLocal
import androidx.compose.runtime.ReadOnlyComposable
import androidx.compose.runtime.remember
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.node.CompositionLocalConsumerModifierNode
import androidx.compose.ui.node.currentValueOf
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.unit.Dp
import io.github.chknkv.finik.ui.theme.config.ColorTokens
import io.github.chknkv.finik.ui.theme.config.SizeTokens
import io.github.chknkv.finik.ui.theme.config.TextStyles
import io.github.chknkv.finik.ui.theme.config.darkThemeTokensMap
import io.github.chknkv.finik.ui.theme.config.getSize
import io.github.chknkv.finik.ui.theme.config.getTextStyle
import io.github.chknkv.finik.ui.theme.config.getThemedColor
import io.github.chknkv.finik.ui.theme.config.lightThemeTokensMap
import io.github.chknkv.finik.ui.theme.config.sizeTokensMap
import io.github.chknkv.finik.ui.theme.config.textStylesMap
import io.github.chknkv.finik.ui.theme.systembars.SystemBarsAppearance

/**
 * Provides design system tokens and component styles to [content]. Wrap the app's root
 * content in this composable to follow the system appearance by default.
 *
 * ```kotlin
 * import androidx.compose.foundation.background
 * import androidx.compose.foundation.layout.Box
 * import androidx.compose.foundation.layout.fillMaxSize
 * import androidx.compose.foundation.layout.padding
 * import androidx.compose.runtime.Composable
 * import androidx.compose.ui.Modifier
 * import io.github.chknkv.finik.ui.theme.FinikTheme
 * import io.github.chknkv.finik.ui.theme.config.ColorTokens
 * import io.github.chknkv.finik.ui.theme.config.SizeTokens
 * import io.github.chknkv.finik.ui.theme.config.getSize
 * import io.github.chknkv.finik.ui.theme.config.getThemedColor
 *
 * @Composable
 * fun App(content: @Composable () -> Unit) {
 *     FinikTheme {
 *         Box(
 *             modifier = Modifier
 *                 .fillMaxSize()
 *                 .background(ColorTokens.Background.getThemedColor())
 *                 .padding(horizontal = SizeTokens.ScreenPaddingHorizontal.getSize()),
 *         ) {
 *             content()
 *         }
 *     }
 * }
 * ```
 *
 * Override individual tokens or component styles for a subtree by nesting another theme.
 * Omitted entries inherit from the parent. Supply new maps when changing values.
 * Component styles customize the resolved tokens. An explicit instance style takes precedence.
 *
 * ```kotlin
 * import androidx.compose.runtime.Composable
 * import androidx.compose.ui.unit.dp
 * import io.github.chknkv.finik.ui.datadisplay.label.FinikLabel
 * import io.github.chknkv.finik.ui.datadisplay.label.FinikLabelConfig
 * import io.github.chknkv.finik.ui.datadisplay.label.FinikLabelDefaults
 * import io.github.chknkv.finik.ui.theme.FinikComponentStyles
 * import io.github.chknkv.finik.ui.theme.FinikTheme
 * import io.github.chknkv.finik.ui.theme.config.SizeTokens
 *
 * @Composable
 * fun StatusLabels() {
 *     FinikTheme(
 *         sizes = mapOf(SizeTokens.Spacing9 to 12.dp),
 *         components = FinikComponentStyles(label = { it.copy(verticalPadding = 6.dp) }),
 *     ) {
 *         val config = FinikLabelConfig(text = "Ready")
 *         FinikLabel(
 *             config = config,
 *             style = FinikLabelDefaults.style(config.tone).copy(horizontalPadding = 16.dp),
 *         )
 *     }
 * }
 * ```
 *
 * @param darkTheme Pass `true` for dark or `false` for light. A null value inherits the
 * parent mode or follows the system at the root.
 * @param applySystemBarsAppearance Whether to update system bar icon contrast. Defaults to
 * enabled at the root and disabled in nested themes.
 * @param colors Color token overrides for both modes. Omitted tokens keep inherited overrides
 * or use the palette for the selected mode.
 * @param sizes Size token overrides for this subtree, including spacing and stroke widths.
 * @param textStyles Complete text styles to substitute for the specified typography roles.
 * @param components Component style transforms applied after the parent theme's transforms.
 * A null value keeps all inherited customizations.
 * @param content Compose hierarchy that receives the resulting theme.
 */
@Composable
fun FinikTheme(
    darkTheme: Boolean? = null,
    applySystemBarsAppearance: Boolean = LocalIsDarkTheme.current == null,
    colors: Map<ColorTokens, Color> = emptyMap(),
    sizes: Map<SizeTokens, Dp> = emptyMap(),
    textStyles: Map<TextStyles, TextStyle> = emptyMap(),
    components: FinikComponentStyles? = null,
    content: @Composable () -> Unit,
) {
    val isDark = darkTheme ?: LocalIsDarkTheme.current ?: isSystemInDarkTheme()
    if (applySystemBarsAppearance) {
        SystemBarsAppearance(isDark = isDark)
    }

    // Keep explicit colors separate so a nested mode change can replace the base palette.
    val parentColors = LocalColorOverrides.current
    val colorOverrides = remember(parentColors, colors) { parentColors + colors }
    val resolvedColors = remember(isDark, colorOverrides) { getColorsThemeTokens(isDark) + colorOverrides }
    val parentSizes = FinikTheme.sizes
    val parentTextStyles = FinikTheme.textStyles
    val parentComponents = FinikTheme.components
    val resolvedComponents = remember(parentComponents, components) {
        if (components == null) parentComponents else parentComponents.merge(components)
    }

    CompositionLocalProvider(
        LocalIndication provides FinikIndication,
        LocalColorOverrides provides colorOverrides,
        LocalColorTokens provides resolvedColors,
        LocalSizeTokens provides remember(parentSizes, sizes) { parentSizes + sizes },
        LocalTextStyles provides remember(parentTextStyles, textStyles) { parentTextStyles + textStyles },
        LocalComponentStyles provides resolvedComponents,
        LocalIsDarkTheme provides isDark,
        content = content,
    )
}

/**
 * Exposes color, size, and text style token maps from the current composition.
 *
 * Inside [FinikTheme], the maps reflect the active theme. Outside it, they use the default
 * light colors, shared size scale, and default typography map. Use [getThemedColor], [getSize],
 * or [getTextStyle] to resolve a single token.
 */
object FinikTheme {

    /** Component customizations applied to the defaults resolved in the current theme. */
    val components: FinikComponentStyles
        @Composable
        @ReadOnlyComposable
        get() = LocalComponentStyles.current

    /** Maps semantic color tokens to colors for the active theme. */
    val colors: Map<ColorTokens, Color>
        @Composable
        @ReadOnlyComposable
        get() = LocalColorTokens.current

    /** Maps semantic size tokens to values on the shared size scale. */
    val sizes: Map<SizeTokens, Dp>
        @Composable
        @ReadOnlyComposable
        get() = LocalSizeTokens.current

    /** Maps semantic text style tokens to styles on the active typography scale. */
    val textStyles: Map<TextStyles, TextStyle>
        @Composable
        @ReadOnlyComposable
        get() = LocalTextStyles.current
}

/**
 * Supplies the component style transforms inherited by this subtree. Nested themes apply
 * their transforms after the parent's. The default leaves each component's style unchanged.
 */
private val LocalComponentStyles = staticCompositionLocalOf { FinikComponentStyles() }

/**
 * Stores only colors explicitly overridden by this theme and its ancestors. A nested theme
 * can switch palettes while retaining these colors and resolving all other roles anew.
 */
private val LocalColorOverrides = staticCompositionLocalOf { emptyMap<ColorTokens, Color>() }

/**
 * Supplies the active color map to descendants of [FinikTheme], with light colors as the fallback.
 * A static local invalidates the entire provided subtree when the theme changes.
 */
internal val LocalColorTokens: ProvidableCompositionLocal<Map<ColorTokens, Color>> =
    staticCompositionLocalOf { lightThemeTokensMap() }

/**
 * Supplies the size scale shared by both themes through a static local. Consumers can access
 * it through [getSize] and [FinikTheme.sizes].
 */
internal val LocalSizeTokens: ProvidableCompositionLocal<Map<SizeTokens, Dp>> =
    staticCompositionLocalOf { sizeTokensMap() }

/**
 * Supplies the typography map to descendants of [FinikTheme]. The static local invalidates
 * the provided subtree if the map changes. Its default map also supports previews and isolated
 * tests that render outside the theme.
 */
internal val LocalTextStyles: ProvidableCompositionLocal<Map<TextStyles, TextStyle>> =
    staticCompositionLocalOf { textStylesMap() }

/**
 * A nested theme inherits the resolved appearance. Null identifies the root, which follows
 * the system and manages the system bars by default.
 */
private val LocalIsDarkTheme = staticCompositionLocalOf<Boolean?> { null }

/**
 * Returns the base palette before applying any theme overrides.
 *
 * @param isDarkTheme Selects the dark palette when true and the light palette otherwise.
 */
private fun getColorsThemeTokens(isDarkTheme: Boolean): Map<ColorTokens, Color> =
    if (isDarkTheme) darkThemeTokensMap() else lightThemeTokensMap()

/**
 * Reads the current color map from a modifier node outside a composable scope. This lets nodes
 * resolve theme colors in code such as `DrawModifierNode.draw()`, where [getThemedColor] is
 * unavailable.
 *
 * @receiver Attached modifier node whose composition provides the color tokens.
 */
internal fun CompositionLocalConsumerModifierNode.currentColorTokens(): Map<ColorTokens, Color> =
    currentValueOf(LocalColorTokens)

/**
 * Resolves a custom press color or the primary text color at the default ripple opacity.
 *
 * @receiver An attached node in the control's theme.
 */
internal fun CompositionLocalConsumerModifierNode.currentRippleColor(): Color =
    currentValueOf(LocalColorOverrides)[ColorTokens.PressedOverlay]
        ?: currentColorTokens().getValue(ColorTokens.TextPrimary).copy(alpha = 0.10f)
