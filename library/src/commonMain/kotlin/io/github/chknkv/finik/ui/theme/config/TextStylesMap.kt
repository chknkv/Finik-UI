package io.github.chknkv.finik.ui.theme.config

import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp

/**
 * Maps semantic [TextStyles] to text styles shared by the light and dark themes.
 *
 * The values define font size, line height, weight, letter spacing, and font family. Include
 * every token because [getTextStyle] requires a corresponding entry.
 */
fun textStylesMap(): Map<TextStyles, TextStyle> = mapOf(

    // Display
    TextStyles.DisplayNumber to TextStyle(
        fontSize = 34.sp,
        lineHeight = 34.sp,
        fontWeight = FontWeight.SemiBold,
        letterSpacing = 0.sp,
        fontFamily = FontFamily.Default,
    ),
    TextStyles.DisplayTitle to TextStyle(
        fontSize = 30.sp,
        lineHeight = 34.5.sp,
        fontWeight = FontWeight.Normal,
        letterSpacing = 0.sp,
        fontFamily = FontFamily.Default,
    ),

    // Headings
    TextStyles.Headline1 to TextStyle(
        fontSize = 24.sp,
        lineHeight = 30.sp,
        fontWeight = FontWeight.SemiBold,
        letterSpacing = (-0.24).sp,
        fontFamily = FontFamily.Default,
    ),
    TextStyles.Headline2 to TextStyle(
        fontSize = 22.sp,
        lineHeight = 26.5.sp,
        fontWeight = FontWeight.SemiBold,
        letterSpacing = (-0.22).sp,
        fontFamily = FontFamily.Default,
    ),
    TextStyles.Headline3 to TextStyle(
        fontSize = 19.sp,
        lineHeight = 24.sp,
        fontWeight = FontWeight.SemiBold,
        letterSpacing = 0.sp,
        fontFamily = FontFamily.Default,
    ),
    TextStyles.TitleLarge to TextStyle(
        fontSize = 18.sp,
        lineHeight = 22.5.sp,
        fontWeight = FontWeight.SemiBold,
        letterSpacing = 0.sp,
        fontFamily = FontFamily.Default,
    ),
    TextStyles.Title to TextStyle(
        fontSize = 17.sp,
        lineHeight = 22.sp,
        fontWeight = FontWeight.SemiBold,
        letterSpacing = 0.sp,
        fontFamily = FontFamily.Default,
    ),
    TextStyles.TitleSmall to TextStyle(
        fontSize = 16.sp,
        lineHeight = 16.8.sp,
        fontWeight = FontWeight.SemiBold,
        letterSpacing = 0.sp,
        fontFamily = FontFamily.Default,
    ),

    // Controls
    TextStyles.ButtonLarge to TextStyle(
        fontSize = 16.sp,
        lineHeight = 19.sp,
        fontWeight = FontWeight.SemiBold,
        letterSpacing = 0.sp,
        fontFamily = FontFamily.Default,
    ),
    TextStyles.ButtonSmall to TextStyle(
        fontSize = 14.sp,
        lineHeight = 17.sp,
        fontWeight = FontWeight.SemiBold,
        letterSpacing = 0.sp,
        fontFamily = FontFamily.Default,
    ),
    TextStyles.DropdownAction to TextStyle(
        fontSize = 15.sp,
        lineHeight = 20.sp,
        fontWeight = FontWeight.SemiBold,
        letterSpacing = 0.sp,
        fontFamily = FontFamily.Default,
    ),

    // Body text
    TextStyles.Body to TextStyle(
        fontSize = 14.5.sp,
        lineHeight = 23.sp,
        fontWeight = FontWeight.Normal,
        letterSpacing = 0.sp,
        fontFamily = FontFamily.Default,
    ),
    TextStyles.BodyCompact to TextStyle(
        fontSize = 15.sp,
        lineHeight = 17.sp,
        fontWeight = FontWeight.Normal,
        letterSpacing = 0.sp,
        fontFamily = FontFamily.Default,
    ),
    TextStyles.BodySmall to TextStyle(
        fontSize = 13.5.sp,
        lineHeight = 16.4.sp,
        fontWeight = FontWeight.Normal,
        letterSpacing = 0.sp,
        fontFamily = FontFamily.Default,
    ),
    TextStyles.Secondary to TextStyle(
        fontSize = 13.sp,
        lineHeight = 19.sp,
        fontWeight = FontWeight.Normal,
        letterSpacing = 0.sp,
        fontFamily = FontFamily.Default,
    ),
    TextStyles.Supporting to TextStyle(
        fontSize = 13.sp,
        lineHeight = 14.4.sp,
        fontWeight = FontWeight.Normal,
        letterSpacing = 0.sp,
        fontFamily = FontFamily.Default,
    ),
    TextStyles.SummaryRow to TextStyle(
        fontSize = 14.5.sp,
        lineHeight = 20.5.sp,
        fontWeight = FontWeight.Normal,
        letterSpacing = 0.sp,
        fontFamily = FontFamily.Default,
    ),

    // Labels and metadata
    TextStyles.Label to TextStyle(
        fontSize = 12.5.sp,
        lineHeight = 17.5.sp,
        fontWeight = FontWeight.Medium,
        letterSpacing = 0.sp,
        fontFamily = FontFamily.Default,
    ),
    TextStyles.LabelSmall to TextStyle(
        fontSize = 12.sp,
        lineHeight = 16.sp,
        fontWeight = FontWeight.Normal,
        letterSpacing = 0.sp,
        fontFamily = FontFamily.Default,
    ),
    TextStyles.Caption to TextStyle(
        fontSize = 11.5.sp,
        lineHeight = 16.sp,
        fontWeight = FontWeight.Normal,
        letterSpacing = 0.sp,
        fontFamily = FontFamily.Default,
    ),
    TextStyles.Overline to TextStyle(
        fontSize = 11.sp,
        lineHeight = 14.5.sp,
        fontWeight = FontWeight.SemiBold,
        letterSpacing = 0.88.sp,
        fontFamily = FontFamily.Default,
    ),
    TextStyles.Chip to TextStyle(
        fontSize = 11.sp,
        lineHeight = 14.5.sp,
        fontWeight = FontWeight.Medium,
        letterSpacing = 0.66.sp,
        fontFamily = FontFamily.Default,
    ),
    TextStyles.Badge to TextStyle(
        fontSize = 10.sp,
        lineHeight = 13.sp,
        fontWeight = FontWeight.Medium,
        letterSpacing = 0.sp,
        fontFamily = FontFamily.Default,
    ),
    TextStyles.StatusLabel to TextStyle(
        fontSize = 10.sp,
        lineHeight = 13.sp,
        fontWeight = FontWeight.SemiBold,
        letterSpacing = 0.sp,
        fontFamily = FontFamily.Default,
    ),

    // Toolbar
    TextStyles.ToolbarTitle to TextStyle(
        fontSize = 21.sp,
        lineHeight = 25.2.sp,
        fontWeight = FontWeight.SemiBold,
        letterSpacing = 0.sp,
        fontFamily = FontFamily.Default,
    ),
    TextStyles.ToolbarSubtitle to TextStyle(
        fontSize = 13.sp,
        lineHeight = 16.9.sp,
        fontWeight = FontWeight.Normal,
        letterSpacing = 0.sp,
        fontFamily = FontFamily.Default,
    ),

    // Activity heatmap
    TextStyles.HeatmapCounter to TextStyle(
        fontSize = 9.sp,
        lineHeight = 10.sp,
        fontWeight = FontWeight.Normal,
        letterSpacing = 0.sp,
        fontFamily = FontFamily.Default,
        fontFeatureSettings = "tnum",
    ),
    TextStyles.HeatmapLegend to TextStyle(
        fontSize = 9.sp,
        lineHeight = 10.sp,
        fontWeight = FontWeight.Normal,
        letterSpacing = 0.sp,
        fontFamily = FontFamily.Default,
    ),
)
