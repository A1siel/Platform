package kz.rymbek.platform.common.core.design.foundation.components.togglebutton

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.RowScope
import androidx.compose.material3.ElevatedToggleButton
import androidx.compose.material3.ElevatedToggleButtonDefaults
import androidx.compose.material3.ToggleButtonColors
import androidx.compose.material3.ToggleButtonElevation
import androidx.compose.material3.ToggleButtonShapes
import androidx.compose.material3.ToggleButtonSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.PreviewParameter
import kz.rymbek.platform.common.core.design.foundation.components.button.base.ButtonContent
import kz.rymbek.platform.common.core.design.foundation.preview.annotation.ComponentPreviews
import kz.rymbek.platform.common.core.design.foundation.preview.provider.CheckedEnabledState
import kz.rymbek.platform.common.core.design.foundation.preview.provider.CheckedEnabledStateProvider

@Composable
fun AppElevatedToggleButton(
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit,
    modifier: Modifier = Modifier,
    buttonSize: ToggleButtonSize = ElevatedToggleButtonDefaults.size,
    enabled: Boolean = true,
    icon: @Composable (() -> Unit)? = null,
    shapes: ToggleButtonShapes = ElevatedToggleButtonDefaults.shapesFor(buttonSize),
    colors: ToggleButtonColors = ElevatedToggleButtonDefaults.colors(),
    elevation: ToggleButtonElevation? = ElevatedToggleButtonDefaults.elevation(),
    border: BorderStroke? = null,
    contentPadding: PaddingValues =
        ElevatedToggleButtonDefaults.contentPaddingFor(buttonSize, hasStartIcon = icon != null),
    interactionSource: MutableInteractionSource? = null,
    content: @Composable RowScope.() -> Unit,
) {
    ElevatedToggleButton(
        checked = checked,
        onCheckedChange = onCheckedChange,
        modifier = modifier,
        buttonSize = buttonSize,
        enabled = enabled,
        icon = icon,
        shapes = shapes,
        colors = colors,
        elevation = elevation,
        border = border,
        contentPadding = contentPadding,
        interactionSource = interactionSource,
        content = content,
    )
}

@ComponentPreviews
@Composable
private fun AppElevatedToggleButtonPreview(
    @PreviewParameter(CheckedEnabledStateProvider::class)
    state: CheckedEnabledState,
) {
    AppElevatedToggleButton(
        checked = state.checked,
        onCheckedChange = {},
        enabled = state.enabled,
    ) {
        ButtonContent(text = "Toggle")
    }
}
