package kz.rymbek.platform.common.core.design.foundation.components.fab

import androidx.compose.material3.ToggleFloatingActionButton
import androidx.compose.material3.ToggleFloatingActionButtonDefaults
import androidx.compose.material3.ToggleFloatingActionButtonDefaults.animateIcon
import androidx.compose.material3.ToggleFloatingActionButtonScope
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.PreviewParameter
import androidx.compose.ui.unit.Dp
import kz.rymbek.platform.common.core.design.foundation.components.icon.AppIcon
import kz.rymbek.platform.common.core.design.foundation.icons.PlatformIcons
import kz.rymbek.platform.common.core.design.foundation.preview.annotation.ComponentPreviews
import kz.rymbek.platform.common.core.design.foundation.preview.provider.CheckedStateProvider

@Composable
fun AppToggleFloatingActionButton(
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit,
    modifier: Modifier = Modifier,
    containerColor: (Float) -> Color = ToggleFloatingActionButtonDefaults.containerColor(),
    contentAlignment: Alignment = Alignment.TopEnd,
    containerSize: (Float) -> Dp = ToggleFloatingActionButtonDefaults.containerSize(),
    containerCornerRadius: (Float) -> Dp =
        ToggleFloatingActionButtonDefaults.containerCornerRadius(),
    content: @Composable ToggleFloatingActionButtonScope.() -> Unit,
) {
    ToggleFloatingActionButton(
        checked = checked,
        onCheckedChange = onCheckedChange,
        modifier = modifier,
        containerColor = containerColor,
        contentAlignment = contentAlignment,
        containerSize = containerSize,
        containerCornerRadius = containerCornerRadius,
        content = content,
    )
}

@ComponentPreviews
@Composable
private fun AppToggleFloatingActionButtonPreview(
    @PreviewParameter(CheckedStateProvider::class)
    checked: Boolean,
) {
    AppToggleFloatingActionButton(
        checked = checked,
        onCheckedChange = {},
    ) {
        AppIcon(
            imageVector = if (checked) PlatformIcons.FilledClose else PlatformIcons.FilledMenu,
            modifier = Modifier.animateIcon({ checkedProgress }),
        )
    }
}
