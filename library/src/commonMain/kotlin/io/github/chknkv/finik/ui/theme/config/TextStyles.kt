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

    // Display
    DisplayNumber, // Primary metric on a statistics screen.
    DisplayTitle, // Largest title on a screen.

    // Headings
    Headline1, // First-level heading within a screen.
    Headline2, // Second-level heading or numeric value in a statistics tile.
    Headline3, // Third-level heading within a screen.
    TitleLarge, // Large title for a section or card.
    Title, // Standard title for a section, list row, or card.
    TitleSmall, // Small title for a dense list row.

    // Controls
    ButtonLarge, // Label of a large button.
    ButtonSmall, // Label of a compact button.
    DropdownAction, // Action label in a dropdown footer, such as Done or Reset.

    // Body text
    Body, // Standard body text in the UI.
    BodyCompact, // Primary text for info bubble titles, snackbar titles, and dropdown items.
    BodySmall, // Small body text for dense content blocks.
    Secondary, // Secondary explanatory text.
    Supporting, // Supporting text in compact components, such as message subtitles and dropdown headers.
    SummaryRow, // A summary value and its label displayed on one line.

    // Labels and metadata
    Label, // Label for a field, setting, or control.
    LabelSmall, // Small label for a compact control.
    Caption, // Captions and small metadata, such as counters or weekday labels.
    Overline, // Letter-spaced uppercase text above a section heading.
    Chip, // Text inside a chip.
    Badge, // Text inside a badge, such as a notification count.
    StatusLabel, // Text inside a status label.

    // Toolbar
    ToolbarTitle, // Primary title in a toolbar.
    ToolbarSubtitle, // Subtitle in a toolbar.

    // Activity heatmap
    HeatmapCounter, // Counter below an activity heatmap, with tabular digits.
    HeatmapLegend, // Labels for an activity heatmap legend.
}

/**
 * Returns this token's text style for the current composition.
 *
 * Outside [FinikTheme], the accessor uses the default typography map so components can also
 * render in standalone previews.
 *
 * ```kotlin
 * import androidx.compose.foundation.text.BasicText
 * import androidx.compose.runtime.Composable
 * import io.github.chknkv.finik.ui.theme.config.TextStyles
 * import io.github.chknkv.finik.ui.theme.config.getTextStyle
 *
 * @Composable
 * fun Message(text: String) {
 *     BasicText(text = text, style = TextStyles.Body.getTextStyle())
 * }
 * ```
 *
 * @receiver Typography role to resolve in the nearest theme.
 */
@Composable
@ReadOnlyComposable
fun TextStyles.getTextStyle(): TextStyle = FinikTheme.textStyles.getValue(this)
