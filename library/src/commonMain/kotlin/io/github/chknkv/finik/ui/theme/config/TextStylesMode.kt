package io.github.chknkv.finik.ui.theme.config

import androidx.compose.ui.text.TextStyle

/**
 * Maps semantic [TextStyles] to text styles shared by the light and dark themes.
 *
 * The map is empty while the typography enum has no entries. Add a mapping for every new token
 * because [getTextStyle] requires a corresponding entry.
 */
fun textStylesMap(): Map<TextStyles, TextStyle> = emptyMap()
