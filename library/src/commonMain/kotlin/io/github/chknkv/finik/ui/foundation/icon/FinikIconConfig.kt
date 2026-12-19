package io.github.chknkv.finik.ui.foundation.icon

import androidx.compose.runtime.Immutable
import androidx.compose.ui.graphics.painter.Painter

/**
 * Content and display options for a [FinikIcon].
 *
 * @property painter Image supplied by the caller. When showing the same vector at different
 * sizes, share the ImageVector and call rememberVectorPainter separately for each icon
 * so each painter caches the correct size.
 * @property contentDescription Localized meaning of a standalone icon. Leave null for a
 * decorative image or when adjacent text already conveys its meaning.
 * @property showBackground Centers the image on a shaped background. Defaults to false,
 * so the background takes up no space.
 * @property size Preferred image and background dimensions. Defaults to [Size.MEDIUM].
 * @property tone Color treatment. Defaults to [Tone.PRIMARY].
 * @property backgroundShape Shape of the visible background. Defaults to [BackgroundShape.CIRCLE].
 */
@Immutable
data class FinikIconConfig(
    val painter: Painter,
    val contentDescription: String? = null,
    val showBackground: Boolean = false,
    val size: Size = Size.MEDIUM,
    val tone: Tone = Tone.PRIMARY,
    val backgroundShape: BackgroundShape = BackgroundShape.CIRCLE,
) {

    /** Preferred image and background sizes before theme and instance overrides. */
    enum class Size {
        /** 16 dp image on a 24 dp background. */
        EXTRA_SMALL,

        /** 20 dp image on a 32 dp background. */
        SMALL,

        /** 24 dp image on a 40 dp background. */
        MEDIUM,

        /** 32 dp image on a 48 dp background. */
        LARGE,

        /** 40 dp image on a 64 dp background. */
        EXTRA_LARGE,
    }

    /** Semantic colors for the image and its optional background. */
    enum class Tone {
        /** Primary content on a neutral background. */
        PRIMARY,

        /** Secondary content on a neutral background. */
        SECONDARY,

        /** Highlights the image with the brand accent. */
        ACCENT,

        /** Indicates a warning. */
        WARNING,

        /** Indicates an error or negative outcome. */
        DANGER,

        /** Indicates a successful outcome. */
        SUCCESS,

        /** Keeps the painter's own colors on a neutral background. */
        ORIGINAL,
    }

    /** Geometry of the optional fill behind the image. */
    enum class BackgroundShape {
        /** Circular fill. */
        CIRCLE,

        /** Square with a corner radius of 25% of its side. */
        ROUNDED_SQUARE,

        /** Square with sharp corners. */
        SQUARE,
    }
}
