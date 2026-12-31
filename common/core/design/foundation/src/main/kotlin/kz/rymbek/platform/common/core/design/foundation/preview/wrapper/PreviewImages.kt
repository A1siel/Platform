package kz.rymbek.platform.common.core.design.foundation.preview.wrapper

import android.graphics.drawable.ShapeDrawable
import android.graphics.drawable.shapes.RectShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.remember
import androidx.compose.ui.graphics.toArgb
import coil3.annotation.ExperimentalCoilApi
import coil3.asImage
import coil3.compose.AsyncImagePreviewHandler
import coil3.compose.LocalAsyncImagePreviewHandler

/**
 * Replaces every Coil image with a loaded 3:4 photo of a single color.
 *
 * A preview has neither network nor files, so without this every photo looks like a failed one.
 */
@OptIn(ExperimentalCoilApi::class)
@Composable
internal fun PreviewImages(content: @Composable () -> Unit) {
    val color = MaterialTheme.colorScheme.tertiary.toArgb()
    val previewHandler = remember(color) {
        val photo = ShapeDrawable(RectShape()).apply {
            intrinsicWidth = 3000
            intrinsicHeight = 4000
            paint.color = color
        }.asImage()

        AsyncImagePreviewHandler { photo }
    }

    CompositionLocalProvider(
        LocalAsyncImagePreviewHandler provides previewHandler,
        content = content,
    )
}
