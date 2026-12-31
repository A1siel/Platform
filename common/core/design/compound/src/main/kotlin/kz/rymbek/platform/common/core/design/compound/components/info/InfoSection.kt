package kz.rymbek.platform.common.core.design.compound.components.info

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import kz.rymbek.platform.common.core.design.foundation.components.container.AppColumn
import kz.rymbek.platform.common.core.design.foundation.preview.annotation.ComponentPreviews

@Composable
fun InfoSection(
    vararg pairs: Pair<String, String>,
    modifier: Modifier = Modifier,
) {
    AppColumn(modifier = modifier) {
        pairs.forEach { (key, value) ->
            KeyValueRow(
                key = key,
                value = value,
            )
        }
    }
}

@ComponentPreviews
@Composable
private fun InfoSectionPreview() {
    InfoSection(
        "First key" to "First value",
        "Second key" to "Second value",
    )
}
