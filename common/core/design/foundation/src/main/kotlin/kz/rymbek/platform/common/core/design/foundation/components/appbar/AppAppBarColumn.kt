package kz.rymbek.platform.common.core.design.foundation.components.appbar

import androidx.compose.material3.AppBarColumn
import androidx.compose.material3.AppBarColumnScope
import androidx.compose.material3.AppBarMenuState
import androidx.compose.material3.AppBarOverflowIndicator
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import kz.rymbek.platform.common.core.design.foundation.components.icon.AppIcon
import kz.rymbek.platform.common.core.design.foundation.icons.PlatformIcons
import kz.rymbek.platform.common.core.design.foundation.preview.annotation.ComponentPreviews

@Composable
fun AppAppBarColumn(
    modifier: Modifier = Modifier,
    overflowIndicator: @Composable (AppBarMenuState) -> Unit =
        { menuState -> AppBarOverflowIndicator(menuState) },
    maxItemCount: Int = Int.MAX_VALUE,
    content: AppBarColumnScope.() -> Unit,
) {
    AppBarColumn(
        modifier = modifier,
        overflowIndicator = overflowIndicator,
        maxItemCount = maxItemCount,
        content = content,
    )
}

@ComponentPreviews
@Composable
private fun AppAppBarColumnPreview() {
    AppAppBarColumn {
        repeat(3) { index ->
            clickableItem(
                onClick = {},
                icon = { AppIcon(imageVector = PlatformIcons.FilledCheck) },
                label = "Item ${index + 1}",
            )
        }
    }
}
