package kz.rymbek.platform.common.core.design.foundation.components.label

import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.material3.Label
import androidx.compose.material3.TooltipScope
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

@Composable
fun AppLabel(
    label: @Composable TooltipScope.() -> Unit,
    modifier: Modifier = Modifier,
    interactionSource: MutableInteractionSource? = null,
    isPersistent: Boolean = false,
    content: @Composable () -> Unit,
) {
    Label(
        label = label,
        modifier = modifier,
        interactionSource = interactionSource,
        isPersistent = isPersistent,
        content = content,
    )
}
