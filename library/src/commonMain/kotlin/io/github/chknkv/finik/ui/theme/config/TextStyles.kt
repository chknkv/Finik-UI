package io.github.chknkv.finik.ui.theme.config

import androidx.compose.runtime.Composable
import androidx.compose.runtime.ReadOnlyComposable
import androidx.compose.ui.text.TextStyle
import io.github.chknkv.finik.ui.theme.FinikTheme

/**
 * Semantic typography tokens for the design system.
 *
 * Each token names a role for text in the UI. [textStylesMap] supplies the font size, line
 * height, and weight for that role. Resolving styles through tokens keeps typography consistent
 * and allows changes such as a custom font to be applied centrally.
 */
enum class TextStyles {
}

/**
 * Returns this token's text style for the current composition.
 *
 * Outside [FinikTheme], the accessor uses the default typography map so components can also
 * render in standalone previews.
 */
@Composable
@ReadOnlyComposable
fun TextStyles.getTextStyle(): TextStyle = FinikTheme.textStyles.getValue(this)
