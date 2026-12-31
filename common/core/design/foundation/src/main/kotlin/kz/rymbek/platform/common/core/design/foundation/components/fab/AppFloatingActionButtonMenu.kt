package kz.rymbek.platform.common.core.design.foundation.components.fab

import androidx.compose.material3.FloatingActionButtonMenu
import androidx.compose.material3.FloatingActionButtonMenuScope
import androidx.compose.material3.ToggleFloatingActionButtonDefaults.animateIcon
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.PreviewParameter
import kz.rymbek.platform.common.core.design.foundation.components.icon.AppIcon
import kz.rymbek.platform.common.core.design.foundation.components.text.AppText
import kz.rymbek.platform.common.core.design.foundation.icons.PlatformIcons
import kz.rymbek.platform.common.core.design.foundation.preview.annotation.ComponentPreviews
import kz.rymbek.platform.common.core.design.foundation.preview.provider.ExpandedStateProvider

@Composable
fun AppFloatingActionButtonMenu(
    expanded: Boolean,
    button: @Composable () -> Unit,
    modifier: Modifier = Modifier,
    horizontalAlignment: Alignment.Horizontal = Alignment.End,
    content: @Composable FloatingActionButtonMenuScope.() -> Unit,
) {
    FloatingActionButtonMenu(
        expanded = expanded,
        button = button,
        modifier = modifier,
        horizontalAlignment = horizontalAlignment,
        content = content,
    )
}

@ComponentPreviews
@Composable
private fun AppFloatingActionButtonMenuPreview(
    @PreviewParameter(ExpandedStateProvider::class)
    expanded: Boolean,
) {
    AppFloatingActionButtonMenu(
        expanded = expanded,
        button = {
            AppToggleFloatingActionButton(
                checked = expanded,
                onCheckedChange = {},
            ) {
                AppIcon(
                    imageVector = if (expanded) PlatformIcons.FilledClose else PlatformIcons.FilledMenu,
                    modifier = Modifier.animateIcon({ checkedProgress }),
                )
            }
        },
    ) {
        repeat(3) { index ->
            AppFloatingActionButtonMenuItem(
                onClick = {},
                text = { AppText(text = "Item ${index + 1}") },
                icon = { AppIcon(imageVector = PlatformIcons.FilledCheck) },
            )
        }
    }
}
