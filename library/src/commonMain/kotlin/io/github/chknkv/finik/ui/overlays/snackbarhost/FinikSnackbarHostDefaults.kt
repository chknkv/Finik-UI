package io.github.chknkv.finik.ui.overlays.snackbarhost

import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.dp
import io.github.chknkv.finik.ui.overlays.snackbar.FinikSnackbarDefaults
import io.github.chknkv.finik.ui.theme.FinikTheme
import io.github.chknkv.finik.ui.theme.config.SizeTokens
import io.github.chknkv.finik.ui.theme.config.getSize

/** Creates snackbar host styles from the current theme. */
object FinikSnackbarHostDefaults {

    /**
     * Resolves the snackbar style once, then applies the host transforms.
     *
     * @return The complete appearance and placement for the host.
     */
    @Composable
    fun style(): FinikSnackbarHostStyle {
        val defaults = FinikSnackbarHostStyle(
            snackbarStyle = FinikSnackbarDefaults.style(),
            horizontalMargin = SizeTokens.Spacing16.getSize(),
            bottomMargin = SizeTokens.Spacing16.getSize(),
            maxWidth = 480.dp,
            slideDistance = 16.dp,
        )
        return FinikTheme.components.snackbarHost(defaults)
    }
}
