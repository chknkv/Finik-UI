package io.github.chknkv.finik.ui.loading.loader

import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.progressSemantics
import androidx.compose.foundation.text.BasicText
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow

/**
 * Shows a rotating ring while work is in progress and its completion percentage is unknown.
 * The loader exposes indeterminate progress to accessibility services. When system animations
 * are disabled, the arc stays at the top of the ring.
 *
 * ```kotlin
 * import androidx.compose.runtime.Composable
 * import androidx.compose.ui.unit.dp
 * import io.github.chknkv.finik.ui.loading.loader.FinikLoader
 * import io.github.chknkv.finik.ui.loading.loader.FinikLoaderConfig
 * import io.github.chknkv.finik.ui.loading.loader.FinikLoaderDefaults
 * import io.github.chknkv.finik.ui.theme.config.ColorTokens
 * import io.github.chknkv.finik.ui.theme.config.getThemedColor
 *
 * @Composable
 * fun LoadingArticles() {
 *     FinikLoader(config = FinikLoaderConfig(text = "Loading articles"))
 * }
 *
 * @Composable
 * fun SavingChanges() {
 *     val config = FinikLoaderConfig(size = FinikLoaderConfig.Size.SMALL)
 *     FinikLoader(
 *         config = config,
 *         style = FinikLoaderDefaults.style(config.size).copy(
 *             indicatorColor = ColorTokens.TextPrimaryInverse.getThemedColor(),
 *             diameter = 18.dp,
 *         ),
 *     )
 * }
 * ```
 *
 * @param config Ring size, optional caption, and caption line limit.
 * @param modifier Applied to the entire loader, including the caption. Provide a localized
 * content description when a standalone ring needs additional context.
 * @param style Complete appearance. Defaults to [FinikLoaderDefaults.style] for the configured
 * size and current theme. An explicit style is used as supplied.
 */
@Composable
fun FinikLoader(
    config: FinikLoaderConfig,
    modifier: Modifier = Modifier,
    style: FinikLoaderStyle = FinikLoaderDefaults.style(config.size),
) {
    val transition = rememberInfiniteTransition(label = "FinikLoader")
    val rotation by transition.animateFloat(
        initialValue = 0f,
        targetValue = 360f,
        animationSpec = infiniteRepeatable(tween(durationMillis = 900, easing = LinearEasing)),
        label = "Ring rotation",
    )

    Column(
        modifier = modifier.progressSemantics(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(style.textGap),
    ) {
        Canvas(modifier = Modifier.size(style.diameter)) {
            val width = style.strokeWidth.toPx()
            val diameter = size.minDimension - width
            if (width <= 0f || diameter <= 0f) return@Canvas

            val stroke = Stroke(width = width)
            val radius = diameter / 2f
            drawCircle(color = style.trackColor, radius = radius, style = stroke)
            drawArc(
                color = style.indicatorColor,
                startAngle = rotation - 135f,
                sweepAngle = 90f,
                useCenter = false,
                topLeft = center - Offset(radius, radius),
                size = Size(diameter, diameter),
                style = stroke,
            )
        }

        val text = config.text
        if (!text.isNullOrBlank()) {
            BasicText(
                text = text,
                style = style.textStyle.copy(color = style.textColor, textAlign = TextAlign.Center),
                maxLines = config.maxLines,
                overflow = TextOverflow.Ellipsis,
            )
        }
    }
}
