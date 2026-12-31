package kz.rymbek.platform.common.core.design.foundation.components.fab

import androidx.compose.material3.FloatingActionButtonMenuItem
import androidx.compose.material3.FloatingActionButtonMenuScope
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.contentColorFor
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import kz.rymbek.platform.common.core.design.foundation.components.icon.AppIcon
import kz.rymbek.platform.common.core.design.foundation.components.text.AppText
import kz.rymbek.platform.common.core.design.foundation.icons.PlatformIcons
import kz.rymbek.platform.common.core.design.foundation.preview.annotation.ComponentPreviews

@Composable
fun FloatingActionButtonMenuScope.AppFloatingActionButtonMenuItem(
    onClick: () -> Unit,
    text: @Composable () -> Unit,
    icon: @Composable () -> Unit,
    modifier: Modifier = Modifier,
    containerColor: Color = MaterialTheme.colorScheme.primaryContainer,
    contentColor: Color = contentColorFor(containerColor),
) {
    FloatingActionButtonMenuItem(
        onClick = onClick,
        text = text,
        icon = icon,
        modifier = modifier,
        containerColor = containerColor,
        contentColor = contentColor,
    )
}

@ComponentPreviews
@Composable
private fun AppFloatingActionButtonMenuItemPreview() {
    AppFloatingActionButtonMenu(
        expanded = true,
        button = {},
    ) {
        AppFloatingActionButtonMenuItem(
            onClick = {},
            text = { AppText(text = "Item") },
            icon = { AppIcon(imageVector = PlatformIcons.FilledCheck) },
        )
    }
}
