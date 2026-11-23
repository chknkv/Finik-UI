TODO: FINIK-27

## FinikSurface

Available in the development version of Finik UI. Place any Compose content inside
`FinikSurface`. It wraps its content by default. Pass `Modifier.fillMaxWidth()` for a
full-width card. Use a `Column` or `Row` to lay out several children inside the surface.
Buttons and other controls keep their own click actions and accessibility information.

```kotlin
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.dp
import io.github.chknkv.finik.ui.datadisplay.label.FinikLabel
import io.github.chknkv.finik.ui.datadisplay.label.FinikLabelConfig
import io.github.chknkv.finik.ui.foundation.surface.FinikSurface
import io.github.chknkv.finik.ui.foundation.surface.FinikSurfaceDefaults

@Composable
fun GoalCard() {
    FinikSurface {
        FinikLabel(config = FinikLabelConfig(text = "Weekly goal"))
    }
}

@Composable
fun HighlightedGoalCard() {
    FinikSurface(
        style = FinikSurfaceDefaults.style().copy(outlineWidth = 2.dp),
    ) {
        FinikLabel(config = FinikLabelConfig(text = "5 of 7 workouts"))
    }
}
```

The default fill uses `ColorTokens.Surface`. The outline uses `ColorTokens.Divider` and
`SizeTokens.StrokeWidthThin`. The surface clips content to a rounded shape with a 22 dp
corner radius. Both padding values use `SizeTokens.Spacing16`.

- For rows that already provide their own spacing, set `horizontalPadding` and
  `verticalPadding` to `0.dp`. The outline still reserves its width around the rows.
- To remove the outline and its space, pass `config = FinikSurfaceConfig(showOutline = false)`
  or set `outlineWidth` to `0.dp` in the style.
- To change all surfaces in a subtree, pass
  `components = FinikComponentStyles(surface = { it.copy(outlineWidth = 2.dp) })` to
  `FinikTheme`. Parent transforms run before child transforms. Use
  `FinikSurfaceDefaults.style().copy(...)` to keep inherited values when customizing
  one instance. An explicit style is used as supplied.
