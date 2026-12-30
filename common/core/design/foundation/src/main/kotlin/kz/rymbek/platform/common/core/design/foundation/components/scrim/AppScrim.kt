package kz.rymbek.platform.common.core.design.foundation.components.scrim

import androidx.compose.material3.Scrim
import androidx.compose.material3.ScrimDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color

@Composable
fun AppScrim(
    contentDescription: String?,
    modifier: Modifier = Modifier,
    onClick: (() -> Unit)? = {},
    alpha: () -> Float = { 1f },
    color: Color = ScrimDefaults.color,
) {
    Scrim(
        contentDescription = contentDescription,
        modifier = modifier,
        onClick = onClick,
        alpha = alpha,
        color = color,
    )
}
