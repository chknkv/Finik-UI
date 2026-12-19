package io.github.chknkv.finik.ui.foundation.icon

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.graphics.isSpecified
import androidx.compose.ui.layout.ContentScale

/**
 * Displays a caller-provided image at its original aspect ratio, optionally on a background.
 * The icon has no click action. Leave the description null when a parent supplies the label.
 *
 * A standalone icon with a localized description:
 *
 * ```kotlin
 * import androidx.compose.runtime.Composable
 * import androidx.compose.ui.graphics.painter.Painter
 * import io.github.chknkv.finik.ui.foundation.icon.FinikIcon
 * import io.github.chknkv.finik.ui.foundation.icon.FinikIconConfig
 *
 * @Composable
 * fun StatusIcon(image: Painter, description: String) {
 *     FinikIcon(config = FinikIconConfig(painter = image, contentDescription = description))
 * }
 * ```
 *
 * A decorative icon beside a label, with its original colors and a larger background:
 *
 * ```kotlin
 * import androidx.compose.runtime.Composable
 * import androidx.compose.ui.graphics.painter.Painter
 * import androidx.compose.ui.unit.dp
 * import io.github.chknkv.finik.ui.foundation.icon.FinikIcon
 * import io.github.chknkv.finik.ui.foundation.icon.FinikIconConfig
 * import io.github.chknkv.finik.ui.foundation.icon.FinikIconDefaults
 *
 * @Composable
 * fun BrandIcon(image: Painter) {
 *     val config = FinikIconConfig(
 *         painter = image,
 *         showBackground = true,
 *         tone = FinikIconConfig.Tone.ORIGINAL,
 *         backgroundShape = FinikIconConfig.BackgroundShape.ROUNDED_SQUARE,
 *     )
 *     FinikIcon(
 *         config = config,
 *         style = FinikIconDefaults.style(config.size, config.tone, config.backgroundShape)
 *             .copy(backgroundSize = 48.dp),
 *     )
 * }
 * ```
 *
 * @param config Image, accessibility description and background visibility.
 * @param modifier Applied to the root. Its constraints can override the preferred size.
 * @param style Complete appearance. Explicit values override the presets in [config] and the theme.
 */
@Composable
fun FinikIcon(
    config: FinikIconConfig,
    modifier: Modifier = Modifier,
    style: FinikIconStyle = FinikIconDefaults.style(config.size, config.tone, config.backgroundShape),
) {
    Box(
        modifier = if (config.showBackground) {
            modifier.size(style.backgroundSize).background(style.backgroundColor, style.backgroundShape)
        } else {
            modifier
        },
        contentAlignment = Alignment.Center,
    ) {
        Image(
            painter = config.painter,
            contentDescription = config.contentDescription,
            modifier = Modifier.size(style.iconSize),
            contentScale = ContentScale.Fit,
            colorFilter = if (style.tint.isSpecified) ColorFilter.tint(style.tint) else null,
        )
    }
}
