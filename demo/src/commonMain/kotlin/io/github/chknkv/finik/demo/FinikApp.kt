package io.github.chknkv.finik.demo

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.selection.selectableGroup
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicText
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import io.github.chknkv.finik.demo.session.AppSession
import io.github.chknkv.finik.demo.session.AppTheme
import io.github.chknkv.finik.ui.Chalk100
import io.github.chknkv.finik.ui.Ink900
import io.github.chknkv.finik.ui.theme.FinikTheme
import io.github.chknkv.finik.ui.theme.config.ComponentColorsTokens
import io.github.chknkv.finik.ui.theme.config.ComponentSizeTokens
import io.github.chknkv.finik.ui.theme.config.getSize
import io.github.chknkv.finik.ui.theme.config.getThemedColor

/** Hosts the Catalog and applies the saved appearance preference. */
@Composable
fun FinikApp() {
    val appTheme by AppSession.theme.collectAsState()
    val darkTheme = appTheme.toDarkThemeFlag()
    val isDark = darkTheme ?: isSystemInDarkTheme()

    FinikTheme(darkTheme = darkTheme) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(ComponentColorsTokens.Background.getThemedColor())
                .safeDrawingPadding()
                .padding(horizontal = ComponentSizeTokens.ScreenPaddingHorizontal.getSize()),
            contentAlignment = Alignment.Center,
        ) {
            ThemePicker(
                selectedTheme = appTheme,
                contentColor = if (isDark) Chalk100 else Ink900,
                onThemeSelected = AppSession::setTheme,
            )
        }
    }
}

@Composable
private fun ThemePicker(
    selectedTheme: AppTheme,
    contentColor: Color,
    onThemeSelected: (AppTheme) -> Unit,
) {
    val shape = RoundedCornerShape(12.dp)
    val surface = ComponentColorsTokens.Surface.getThemedColor()
    val divider = ComponentColorsTokens.Divider.getThemedColor()

    Column(
        modifier = Modifier.widthIn(max = 360.dp).fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(ComponentSizeTokens.ScreenSectionGap.getSize()),
    ) {
        BasicText(
            text = "Appearance",
            style = TextStyle(color = contentColor, fontSize = 20.sp, fontWeight = FontWeight.SemiBold),
        )
        Row(
            modifier = Modifier.fillMaxWidth().selectableGroup(),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            AppTheme.entries.forEach { option ->
                val selected = option == selectedTheme
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .clip(shape)
                        .background(surface)
                        .border(1.dp, if (selected) contentColor else divider, shape)
                        .selectable(
                            selected = selected,
                            role = Role.RadioButton,
                            onClick = { onThemeSelected(option) },
                        )
                        .heightIn(min = 48.dp)
                        .padding(vertical = 8.dp, horizontal = 4.dp),
                    contentAlignment = Alignment.Center,
                ) {
                    BasicText(
                        text = option.appearanceLabel,
                        style = TextStyle(color = contentColor, fontSize = 14.sp, textAlign = TextAlign.Center),
                    )
                }
            }
        }
    }
}

private val AppTheme.appearanceLabel: String
    get() = when (this) {
        AppTheme.SYSTEM -> "System"
        AppTheme.LIGHT -> "Light"
        AppTheme.DARK -> "Dark"
    }

/** Maps the Catalog's appearance preference to the Compose and iOS theme override. */
internal fun AppTheme.toDarkThemeFlag(): Boolean? = when (this) {
    AppTheme.SYSTEM -> null
    AppTheme.LIGHT -> false
    AppTheme.DARK -> true
}
