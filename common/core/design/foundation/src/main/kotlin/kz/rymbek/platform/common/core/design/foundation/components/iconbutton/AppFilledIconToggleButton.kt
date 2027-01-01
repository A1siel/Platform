package kz.rymbek.platform.common.core.design.foundation.components.iconbutton

import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.material3.FilledIconToggleButton
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.IconToggleButtonColors
import androidx.compose.material3.IconToggleButtonShapes
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.tooling.preview.PreviewParameter
import kz.rymbek.platform.common.core.design.foundation.components.icon.AppIcon
import kz.rymbek.platform.common.core.design.foundation.constants.PlatformComponentShapes
import kz.rymbek.platform.common.core.design.foundation.icons.PlatformIcons
import kz.rymbek.platform.common.core.design.foundation.preview.annotation.ComponentPreviews
import kz.rymbek.platform.common.core.design.foundation.preview.provider.CheckedStateProvider

@Composable
fun AppFilledIconToggleButton(
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    shape: Shape = PlatformComponentShapes.iconButton,
    colors: IconToggleButtonColors = IconButtonDefaults.filledIconToggleButtonColors(),
    interactionSource: MutableInteractionSource? = null,
    content: @Composable () -> Unit,
) {
    FilledIconToggleButton(
        checked = checked,
        onCheckedChange = onCheckedChange,
        modifier = modifier,
        enabled = enabled,
        shape = shape,
        colors = colors,
        interactionSource = interactionSource,
        content = content,
    )
}

@Composable
fun AppFilledIconToggleButton(
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit,
    shapes: IconToggleButtonShapes,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    colors: IconToggleButtonColors = IconButtonDefaults.filledIconToggleButtonColors(),
    interactionSource: MutableInteractionSource? = null,
    content: @Composable () -> Unit,
) {
    FilledIconToggleButton(
        checked = checked,
        onCheckedChange = onCheckedChange,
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
private fun AppFilledIconToggleButtonPreview(
    @PreviewParameter(CheckedStateProvider::class)
    checked: Boolean,
) {
    AppFilledIconToggleButton(
        checked = checked,
        onCheckedChange = {},
    ) {
        AppIcon(
            imageVector = PlatformIcons.FilledCheck,
            contentDescription = "Check",
        )
    }
}

@ComponentPreviews
@Composable
private fun AppFilledIconToggleButtonShapesPreview(
    @PreviewParameter(CheckedStateProvider::class)
    checked: Boolean,
) {
    AppFilledIconToggleButton(
        checked = checked,
        onCheckedChange = {},
        shapes = IconToggleButtonShapes(
            shape = IconButtonDefaults.filledShape,
        ),
    ) {
        AppIcon(
            imageVector = PlatformIcons.FilledCheck,
            contentDescription = "Check",
        )
    }
}
