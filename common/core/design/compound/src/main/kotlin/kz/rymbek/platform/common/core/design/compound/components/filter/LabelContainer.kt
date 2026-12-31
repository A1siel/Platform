package kz.rymbek.platform.common.core.design.compound.components.filter

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import kz.rymbek.platform.common.core.design.foundation.components.container.AppColumn
import kz.rymbek.platform.common.core.design.foundation.components.text.AppText
import kz.rymbek.platform.common.core.design.foundation.constants.PlatformPaddings
import kz.rymbek.platform.common.core.design.foundation.preview.annotation.ComponentPreviews

@Composable
fun LabelContainer(
    title: String,
    modifier: Modifier = Modifier,
    content: @Composable () -> Unit,
) {
    AppColumn(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(PlatformPaddings.default),
    ) {
        AppText(
            text = title,
            style = MaterialTheme.typography.titleMedium,
        )
        content()
    }
}

@ComponentPreviews
@Composable
private fun LabelContainerPreview() {
    LabelContainer(title = "Title") {
        AppText(text = "Content")
    }
}
