package io.github.chknkv.finik.demo.session

/** Appearance modes available in the Catalog. */
internal enum class AppTheme {
    SYSTEM, // Follow the appearance selected on the device.
    LIGHT, // Always use the light appearance.
    DARK, // Always use the dark appearance.
    ;

    companion object {
        /** Resolves a stored mode by its enum name, returning null for an absent or unknown name. */
        fun fromName(name: String?): AppTheme? = entries.firstOrNull { it.name == name }
    }
}
