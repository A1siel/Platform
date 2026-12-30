package kz.rymbek.platform.common.core.design.foundation.components.fab

import androidx.compose.material3.FloatingActionButtonMenuItem
import androidx.compose.material3.FloatingActionButtonMenuScope
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.contentColorFor
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color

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
