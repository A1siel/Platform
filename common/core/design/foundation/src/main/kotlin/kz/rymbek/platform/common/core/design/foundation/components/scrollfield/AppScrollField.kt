package kz.rymbek.platform.common.core.design.foundation.components.scrollfield

import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.material3.ScrollField
import androidx.compose.material3.ScrollFieldColors
import androidx.compose.material3.ScrollFieldDefaults
import androidx.compose.material3.ScrollFieldState
import androidx.compose.material3.rememberScrollFieldState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import kz.rymbek.platform.common.core.design.foundation.preview.annotation.ComponentPreviews

@Composable
fun AppScrollField(
    state: ScrollFieldState,
    contentDescription: String?,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    colors: ScrollFieldColors = ScrollFieldDefaults.colors(),
    fieldAccessibilityDescription: (index: Int) -> String = { index -> index.toString() },
    interactionSource: MutableInteractionSource? = null,
    field: @Composable (index: Int, selected: Boolean, enabled: Boolean) -> Unit =
        { index, selected, isFieldEnabled ->
            ScrollFieldDefaults.Item(
                index = index,
                selected = selected,
                enabled = isFieldEnabled,
                colors = colors,
            )
        },
) {
    ScrollField(
        state = state,
        contentDescription = contentDescription,
        modifier = modifier,
        enabled = enabled,
        colors = colors,
        fieldAccessibilityDescription = fieldAccessibilityDescription,
        interactionSource = interactionSource,
        field = field,
    )
}

@ComponentPreviews
@Composable
private fun AppScrollFieldPreview() {
    AppScrollField(
        state = rememberScrollFieldState(itemCount = 12),
        contentDescription = null,
    )
}
