package kz.rymbek.platform.common.core.design.compound.components.topappbar

import androidx.compose.foundation.basicMarquee
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import kz.rymbek.platform.common.core.design.foundation.components.text.AppText
import kz.rymbek.platform.common.core.design.foundation.preview.annotation.ComponentPreviews

@Composable
fun TopAppBarSubtitle(
    text: String,
    modifier: Modifier = Modifier,
) {
    AppText(
        modifier = modifier.basicMarquee(),
        text = text,
        style = MaterialTheme.typography.bodySmall,
        color = MaterialTheme.colorScheme.onSurfaceVariant,
    )
}

@ComponentPreviews
@Composable
private fun TopAppBarSubtitlePreview() {
    TopAppBarSubtitle(text = "Subtitle")
}
