package kz.rymbek.platform.common.core.design.foundation.components.iconbutton

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.IconToggleButtonColors
import androidx.compose.material3.IconToggleButtonShapes
import androidx.compose.material3.OutlinedIconToggleButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.tooling.preview.PreviewParameter
import kz.rymbek.platform.common.core.design.foundation.components.icon.AppIcon
import kz.rymbek.platform.common.core.design.foundation.constants.PlatformComponentShapes
import kz.rymbek.platform.common.core.design.foundation.icons.PlatformIcons
import kz.rymbek.platform.common.core.design.foundation.preview.annotation.ComponentPreviews
import kz.rymbek.platform.common.core.design.foundation.preview.provider.CheckedEnabledState
import kz.rymbek.platform.common.core.design.foundation.preview.provider.CheckedEnabledStateProvider

@Composable
fun AppOutlinedIconToggleButton(
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    shape: Shape = PlatformComponentShapes.iconButton,
    colors: IconToggleButtonColors = IconButtonDefaults.outlinedIconToggleButtonColors(),
    border: BorderStroke? = IconButtonDefaults.outlinedIconToggleButtonBorder(enabled, checked),
    interactionSource: MutableInteractionSource? = null,
    content: @Composable () -> Unit,
) {
    OutlinedIconToggleButton(
        checked = checked,
        onCheckedChange = onCheckedChange,
        modifier = modifier,
        enabled = enabled,
        shape = shape,
        colors = colors,
        border = border,
        interactionSource = interactionSource,
        content = content,
    )
}

@Composable
fun AppOutlinedIconToggleButton(
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit,
    shapes: IconToggleButtonShapes,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    colors: IconToggleButtonColors = IconButtonDefaults.outlinedIconToggleButtonVibrantColors(),
    border: BorderStroke? =
        IconButtonDefaults.outlinedIconToggleButtonVibrantBorder(enabled, checked),
    interactionSource: MutableInteractionSource? = null,
    content: @Composable () -> Unit,
) {
    OutlinedIconToggleButton(
        checked = checked,
        onCheckedChange = onCheckedChange,
        shapes = shapes,
        modifier = modifier,
        enabled = enabled,
        colors = colors,
        border = border,
        interactionSource = interactionSource,
        content = content,
    )
}

@ComponentPreviews
@Composable
private fun AppOutlinedIconToggleButtonPreview(
    @PreviewParameter(CheckedEnabledStateProvider::class)
    state: CheckedEnabledState,
) {
    AppOutlinedIconToggleButton(
        checked = state.checked,
        enabled = state.enabled,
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
private fun AppOutlinedIconToggleButtonShapesPreview(
    @PreviewParameter(CheckedEnabledStateProvider::class)
    state: CheckedEnabledState,
) {
    AppOutlinedIconToggleButton(
        checked = state.checked,
        onCheckedChange = {},
        shapes = IconToggleButtonShapes(
            shape = IconButtonDefaults.outlinedShape,
        ),
        enabled = state.enabled,
    ) {
        AppIcon(
            imageVector = PlatformIcons.FilledCheck,
            contentDescription = "Check",
        )
    }
}
