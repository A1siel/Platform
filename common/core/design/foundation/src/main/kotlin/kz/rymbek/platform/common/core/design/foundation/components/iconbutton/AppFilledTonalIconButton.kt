package kz.rymbek.platform.common.core.design.foundation.components.iconbutton

import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.material3.FilledTonalIconButton
import androidx.compose.material3.IconButtonColors
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.IconButtonShapes
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.tooling.preview.PreviewParameter
import kz.rymbek.platform.common.core.design.foundation.components.icon.AppIcon
import kz.rymbek.platform.common.core.design.foundation.constants.PlatformComponentShapes
import kz.rymbek.platform.common.core.design.foundation.icons.PlatformIcons
import kz.rymbek.platform.common.core.design.foundation.preview.annotation.ComponentPreviews
import kz.rymbek.platform.common.core.design.foundation.preview.provider.EnabledStateProvider

@Composable
fun AppFilledTonalIconButton(
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    shape: Shape = PlatformComponentShapes.iconButton,
    colors: IconButtonColors = IconButtonDefaults.filledTonalIconButtonColors(),
    interactionSource: MutableInteractionSource? = null,
    content: @Composable () -> Unit,
) {
    FilledTonalIconButton(
        onClick = onClick,
        modifier = modifier,
        enabled = enabled,
        shape = shape,
        colors = colors,
        interactionSource = interactionSource,
        content = content,
    )
}

@Composable
fun AppFilledTonalIconButton(
    onClick: () -> Unit,
    shapes: IconButtonShapes,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    colors: IconButtonColors = IconButtonDefaults.filledTonalIconButtonColors(),
    interactionSource: MutableInteractionSource? = null,
    content: @Composable () -> Unit,
) {
    FilledTonalIconButton(
        onClick = onClick,
        shapes = shapes,
        modifier = modifier,
        enabled = enabled,
        colors = colors,
        interactionSource = interactionSource,
        content = content,
    )
}

@ComponentPreviews
@Composable
private fun AppFilledTonalIconButtonPreview(
    @PreviewParameter(EnabledStateProvider::class)
    enabled: Boolean,
) {
    AppFilledTonalIconButton(
        onClick = {},
        enabled = enabled,
    ) {
        AppIcon(
            imageVector = PlatformIcons.FilledCheck,
            contentDescription = "Check",
        )
    }
}

@ComponentPreviews
@Composable
private fun AppFilledTonalIconButtonShapesPreview() {
    AppFilledTonalIconButton(
        onClick = {},
        shapes = IconButtonDefaults.shapes(),
    ) {
        AppIcon(
            imageVector = PlatformIcons.FilledCheck,
            contentDescription = "Check",
        )
    }
}
