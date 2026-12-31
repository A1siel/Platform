package kz.rymbek.platform.common.core.design.foundation.components.container

import androidx.compose.foundation.layout.Grid
import androidx.compose.foundation.layout.GridConfigurationScope
import androidx.compose.foundation.layout.GridScope
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import kz.rymbek.platform.common.core.design.foundation.components.text.AppText
import kz.rymbek.platform.common.core.design.foundation.constants.PlatformPaddings
import kz.rymbek.platform.common.core.design.foundation.preview.annotation.ComponentPreviews

@Composable
inline fun AppGrid(
    noinline config: GridConfigurationScope.() -> Unit,
    modifier: Modifier = Modifier,
    content: @Composable GridScope.() -> Unit,
) {
    Grid(
        config = config,
        modifier = modifier,
        content = content,
    )
}

@ComponentPreviews
@Composable
private fun AppGridPreview() {
    AppGrid(
        config = {
            repeat(3) { column(1.fr) }
            gap(PlatformPaddings.default)
        },
    ) {
        repeat(6) { index ->
            AppText(text = "Item ${index + 1}")
        }
    }
}
