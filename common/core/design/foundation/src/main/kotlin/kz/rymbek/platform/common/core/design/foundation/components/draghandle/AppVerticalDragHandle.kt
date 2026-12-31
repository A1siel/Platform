package kz.rymbek.platform.common.core.design.foundation.components.draghandle

import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.material3.DragHandleColors
import androidx.compose.material3.DragHandleShapes
import androidx.compose.material3.DragHandleSizes
import androidx.compose.material3.VerticalDragHandle
import androidx.compose.material3.VerticalDragHandleDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import kz.rymbek.platform.common.core.design.foundation.preview.annotation.ComponentPreviews

@Composable
fun AppVerticalDragHandle(
    modifier: Modifier = Modifier,
    sizes: DragHandleSizes = VerticalDragHandleDefaults.sizes(),
    colors: DragHandleColors = VerticalDragHandleDefaults.colors(),
    shapes: DragHandleShapes = VerticalDragHandleDefaults.shapes(),
    interactionSource: MutableInteractionSource? = null,
) {
    VerticalDragHandle(
        modifier = modifier,
        sizes = sizes,
        colors = colors,
        shapes = shapes,
        interactionSource = interactionSource,
    )
}

@ComponentPreviews
@Composable
private fun AppVerticalDragHandlePreview() {
    AppVerticalDragHandle()
}
