package kz.rymbek.platform.common.core.design.foundation.components.listitem.base

import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import kz.rymbek.platform.common.core.design.foundation.components.text.AppText
import kz.rymbek.platform.common.core.design.foundation.preview.annotation.ComponentPreviews

@Composable
fun ListItemSupportingContent(
    text: String?,
    color: Color = Color.Unspecified,
) {
    AppText(
        text = text ?: "-",
        style = MaterialTheme.typography.labelMedium,
        color = color,
    )
}

@ComponentPreviews
@Composable
private fun ListItemSupportingContentPreview() {
    ListItemSupportingContent(text = "Supporting text")
}
