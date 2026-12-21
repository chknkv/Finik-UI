package io.github.chknkv.finik.demo.screens.essentials.foundation

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicText
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import io.github.chknkv.finik.demo.CatalogText
import io.github.chknkv.finik.demo.screens.NextSection
import io.github.chknkv.finik.demo.screens.SampleColumn
import io.github.chknkv.finik.ui.foundation.surface.FinikSurface
import io.github.chknkv.finik.ui.foundation.surface.FinikSurfaceDefaults
import io.github.chknkv.finik.ui.theme.FinikComponentStyles
import io.github.chknkv.finik.ui.theme.FinikTheme
import io.github.chknkv.finik.ui.theme.config.ColorTokens
import io.github.chknkv.finik.ui.theme.config.SizeTokens
import io.github.chknkv.finik.ui.theme.config.TextStyles
import io.github.chknkv.finik.ui.theme.config.getSize
import io.github.chknkv.finik.ui.theme.config.getTextStyle
import io.github.chknkv.finik.ui.theme.config.getThemedColor

/** Compares a compact surface with a full-width card whose action reaches the bottom edge. */
@Composable
internal fun FinikSurfaceScreen() {
    val primary = ColorTokens.TextPrimary.getThemedColor()
    val title = TextStyles.Title.getTextStyle().copy(color = primary)
    SampleColumn {
        FinikSurface {
            BasicText(text = CatalogText.restDay, style = title)
        }
        NextSection(CatalogText.overrides)
        FinikTheme(
            colors = mapOf(ColorTokens.Surface to ColorTokens.AccentTint.getThemedColor()),
            components = FinikComponentStyles(
                surface = { it.copy(outlineColor = ColorTokens.Accent.getThemedColor()) },
            ),
        ) {
            FinikTheme(
                components = FinikComponentStyles(
                    surface = { it.copy(shape = RoundedCornerShape(16.dp)) },
                ),
            ) {
                val noPadding = SizeTokens.Spacing0.getSize()
                FinikSurface(
                    modifier = Modifier.fillMaxWidth(),
                    style = FinikSurfaceDefaults.style().copy(
                        horizontalPadding = noPadding,
                        verticalPadding = noPadding,
                        outlineWidth = 2.dp,
                    ),
                ) {
                    WeeklyGoal()
                }
            }
        }
    }
}

/** Keeps the progress and the button action local to the sample. */
@Composable
private fun WeeklyGoal() {
    var workouts by rememberSaveable { mutableIntStateOf(5) }
    val goal = 7
    val padding = SizeTokens.Spacing16.getSize()
    Column {
        Column(
            modifier = Modifier.padding(padding),
            verticalArrangement = Arrangement.spacedBy(SizeTokens.Spacing8.getSize()),
        ) {
            BasicText(
                text = CatalogText.goal,
                style = TextStyles.Title.getTextStyle().copy(color = ColorTokens.TextPrimary.getThemedColor()),
            )
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(SizeTokens.Spacing8.getSize())
                    .clip(RoundedCornerShape(50))
                    .background(ColorTokens.Divider.getThemedColor()),
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth(workouts.toFloat() / goal)
                        .height(SizeTokens.Spacing8.getSize())
                        .background(ColorTokens.Accent.getThemedColor()),
                )
            }
            BasicText(
                text = CatalogText.workouts(workouts, goal),
                style = TextStyles.BodySmall.getTextStyle().copy(color = ColorTokens.TextSecondary.getThemedColor()),
            )
        }
        BasicText(
            text = if (workouts == goal) CatalogText.reset else CatalogText.log,
            modifier = Modifier
                .fillMaxWidth()
                .background(ColorTokens.Background.getThemedColor())
                .clickable(role = Role.Button) { workouts = if (workouts == goal) 0 else workouts + 1 }
                .padding(padding),
            style = TextStyles.ButtonSmall.getTextStyle().copy(
                color = ColorTokens.AccentForeground.getThemedColor(),
                textAlign = TextAlign.Center,
            ),
        )
    }
}
