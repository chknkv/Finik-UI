package io.github.chknkv.finik.demo.screens.controls

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.unit.dp
import io.github.chknkv.finik.demo.CatalogText
import io.github.chknkv.finik.demo.screens.NextSection
import io.github.chknkv.finik.demo.screens.SampleColumn
import io.github.chknkv.finik.ui.controls.segmentedcontrol.FinikSegmentedControl
import io.github.chknkv.finik.ui.controls.segmentedcontrol.FinikSegmentedControlConfig
import io.github.chknkv.finik.ui.controls.segmentedcontrol.FinikSegmentedControlConfig.Option
import io.github.chknkv.finik.ui.controls.segmentedcontrol.FinikSegmentedControlDefaults
import io.github.chknkv.finik.ui.theme.FinikComponentStyles
import io.github.chknkv.finik.ui.theme.FinikTheme
import io.github.chknkv.finik.ui.theme.config.ColorTokens
import io.github.chknkv.finik.ui.theme.config.getThemedColor

/** Demonstrates independent selections with default and nested style overrides. */
@Composable
internal fun FinikSegmentedControlScreen() {
    var language by rememberSaveable { mutableIntStateOf(1) }
    var period by rememberSaveable { mutableIntStateOf(7) }
    val languages = remember {
        FinikSegmentedControlConfig(
            CatalogText.language,
            listOf(Option(1, CatalogText.english), Option(2, CatalogText.russian)),
        )
    }
    val periods = remember {
        FinikSegmentedControlConfig(
            CatalogText.period,
            listOf(Option(1, CatalogText.day), Option(7, CatalogText.week), Option(30, CatalogText.month)),
        )
    }

    SampleColumn {
        FinikSegmentedControl(
            config = languages,
            selectedId = language,
            onSelectedChange = { language = it },
        )
        NextSection(CatalogText.overrides)
        FinikTheme(
            colors = mapOf(
                ColorTokens.AccentTint to ColorTokens.WarningTint.getThemedColor(),
                ColorTokens.AccentForeground to ColorTokens.WarningForeground.getThemedColor(),
            ),
            components = FinikComponentStyles(
                segmentedControl = { it.copy(segmentInset = 3.dp) },
            ),
        ) {
            FinikTheme(
                components = FinikComponentStyles(
                    segmentedControl = { style ->
                        val radius = 16.dp
                        style.copy(
                            shape = RoundedCornerShape(radius),
                            segmentShape = RoundedCornerShape(radius - style.segmentInset),
                        )
                    },
                ),
            ) {
                FinikSegmentedControl(
                    config = periods,
                    selectedId = period,
                    onSelectedChange = { period = it },
                    style = FinikSegmentedControlDefaults.style().copy(minHeight = 48.dp),
                )
            }
        }
    }
}
