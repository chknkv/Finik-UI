package io.github.chknkv.finik.demo.session

import com.russhwolf.settings.Settings
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

/** Owns the Catalog's appearance preference. Read and update it from the UI thread. */
internal object AppSession {
    private const val THEME_KEY = "finik_catalog_theme"
    private val settings = Settings()
    private val mutableTheme = MutableStateFlow(
        AppTheme.fromName(settings.getStringOrNull(THEME_KEY)) ?: AppTheme.SYSTEM,
    )

    /** The current appearance preference, initialized from local settings. */
    val theme: StateFlow<AppTheme> = mutableTheme.asStateFlow()

    /**
     * Saves [theme] before publishing it to the UI.
     *
     * @param theme The appearance preference to apply.
     */
    fun setTheme(theme: AppTheme) {
        if (theme == mutableTheme.value) return
        settings.putString(THEME_KEY, theme.name)
        mutableTheme.value = theme
    }
}
