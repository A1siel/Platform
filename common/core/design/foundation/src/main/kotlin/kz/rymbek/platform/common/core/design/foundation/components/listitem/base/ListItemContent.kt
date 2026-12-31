package kz.rymbek.platform.common.core.design.foundation.components.listitem.base

import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import kz.rymbek.platform.common.core.design.foundation.components.text.AppText
import kz.rymbek.platform.common.core.design.foundation.preview.annotation.ComponentPreviews

@Composable
fun ListItemContent(
    text: String,
    maxLines: Int = 3,
) {
    AppText(
        text = text,
        maxLines = maxLines,
        style = MaterialTheme.typography.titleSmall,
    )
}

@ComponentPreviews
@Composable
private fun ListItemContentPreview() {
    ListItemContent(text = "Content")
}
