package io.github.chknkv.finik.demo

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.selection.selectableGroup
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicText
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import io.github.chknkv.finik.demo.session.AppSession
import io.github.chknkv.finik.demo.session.AppTheme
import io.github.chknkv.finik.ui.label.FinikLabel
import io.github.chknkv.finik.ui.label.FinikLabelConfig
import io.github.chknkv.finik.ui.theme.FinikTheme
import io.github.chknkv.finik.ui.theme.config.ComponentColorsTokens
import io.github.chknkv.finik.ui.theme.config.ComponentSizeTokens
import io.github.chknkv.finik.ui.theme.config.TextStyles
import io.github.chknkv.finik.ui.theme.config.getSize
import io.github.chknkv.finik.ui.theme.config.getTextStyle
import io.github.chknkv.finik.ui.theme.config.getThemedColor

/** Hosts the Catalog and applies the saved appearance preference. */
@Composable
fun FinikApp() {
    val appTheme by AppSession.theme.collectAsState()

    FinikTheme(darkTheme = appTheme.toDarkThemeFlag()) {
        val contentColor = ComponentColorsTokens.TextPrimary.getThemedColor()
        val sectionGap = ComponentSizeTokens.ScreenSectionGap.getSize()

        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(ComponentColorsTokens.Background.getThemedColor())
                .safeDrawingPadding()
                .padding(horizontal = ComponentSizeTokens.ScreenPaddingHorizontal.getSize())
                .padding(top = sectionGap),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(sectionGap),
        ) {
            ThemePicker(
                selectedTheme = appTheme,
                contentColor = contentColor,
                onThemeSelected = AppSession::setTheme,
            )
            LabelGallery(
                modifier = Modifier
                    .weight(1f)
                    .widthIn(max = 480.dp)
                    .fillMaxWidth()
                    .verticalScroll(rememberScrollState())
                    .padding(bottom = sectionGap),
            )
        }
    }
}

@Composable
private fun LabelGallery(modifier: Modifier = Modifier) {
    val primaryColor = ComponentColorsTokens.TextPrimary.getThemedColor()
    val secondaryColor = ComponentColorsTokens.TextSecondary.getThemedColor()
    val sectionTitle = TextStyles.Title.getTextStyle().copy(color = primaryColor)
    val caption = TextStyles.Label.getTextStyle().copy(color = secondaryColor)
    val sampleGap = ComponentSizeTokens.Spacing8.getSize()

    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(ComponentSizeTokens.Spacing24.getSize()),
    ) {
        BasicText(
            text = "FinikLabel",
            modifier = Modifier.semantics { heading() },
            style = TextStyles.Headline1.getTextStyle().copy(color = primaryColor),
        )

        FinikLabelConfig.Tone.entries.forEach { tone ->
            Column(verticalArrangement = Arrangement.spacedBy(sampleGap)) {
                BasicText(
                    text = tone.name.lowercase().replaceFirstChar { it.uppercase() },
                    modifier = Modifier.semantics { heading() },
                    style = sectionTitle,
                )
                Row(
                    horizontalArrangement = Arrangement.spacedBy(sampleGap),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    BasicText(text = "Dot only", style = caption)
                    FinikLabel(config = FinikLabelConfig(tone = tone))
                }

                FinikLabelConfig.Variant.entries.forEach { variant ->
                    BasicText(
                        text = variant.name.lowercase().replaceFirstChar { it.uppercase() },
                        style = caption,
                    )
                    FlowRow(
                        horizontalArrangement = Arrangement.spacedBy(sampleGap),
                        verticalArrangement = Arrangement.spacedBy(sampleGap),
                    ) {
                        val label = FinikLabelConfig(text = "Label", tone = tone, variant = variant)
                        val counter = label.copy(text = "12", isCounter = true)
                        FinikLabel(config = label)
                        FinikLabel(config = label.copy(dot = true))
                        FinikLabel(config = counter)
                        FinikLabel(config = counter.copy(dot = true))
                    }
                }
            }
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
