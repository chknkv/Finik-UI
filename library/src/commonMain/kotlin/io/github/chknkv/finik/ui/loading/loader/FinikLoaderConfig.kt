package io.github.chknkv.finik.ui.loading.loader

import androidx.compose.runtime.Immutable

/**
 * Configures an indeterminate [FinikLoader].
 *
 * @property size Selects the ring dimensions. Defaults to [Size.MEDIUM].
 * @property text Optional status text centered below the ring. Null or blank text hides the caption.
 * @property maxLines Maximum number of caption lines before ellipsis. Must be positive and defaults to two.
 */
@Immutable
data class FinikLoaderConfig(
    val size: Size = Size.MEDIUM,
    val text: String? = null,
    val maxLines: Int = 2,
) {
    init {
        require(maxLines > 0) { "maxLines must be positive." }
    }

    /** The default ring sizes available for a loader. */
    enum class Size {
        /** A compact ring for inline use, such as inside a button. */
        SMALL,

        /** The standard ring for loading content. */
        MEDIUM,

        /** A prominent ring for a larger loading area. */
        LARGE,
    }
}
