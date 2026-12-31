package kz.rymbek.platform.common.core.design.compound.components.info

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import kz.rymbek.platform.common.core.design.foundation.components.container.AppRow
import kz.rymbek.platform.common.core.design.foundation.components.text.AppText
import kz.rymbek.platform.common.core.design.foundation.constants.PlatformPaddings
import kz.rymbek.platform.common.core.design.foundation.preview.annotation.ComponentPreviews

@Composable
fun KeyValueRow(
    key: String,
    value: String,
    modifier: Modifier = Modifier,
) {
    AppRow(
        modifier = modifier,
        horizontalArrangement = Arrangement.spacedBy(PlatformPaddings.element),
    ) {
        AppText(
            text = "$key:",
            style = MaterialTheme.typography.titleSmall,
        )
        AppText(
            text = value,
            style = MaterialTheme.typography.bodySmall,
        )
    }
}

@ComponentPreviews
@Composable
private fun KeyValueRowPreview() {
    KeyValueRow(
        key = "Key",
        value = "Value",
    )
}
