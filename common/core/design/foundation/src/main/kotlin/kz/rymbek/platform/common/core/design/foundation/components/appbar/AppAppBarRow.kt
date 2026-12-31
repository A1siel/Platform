package kz.rymbek.platform.common.core.design.foundation.components.appbar

import androidx.compose.material3.AppBarMenuState
import androidx.compose.material3.AppBarOverflowIndicator
import androidx.compose.material3.AppBarRow
import androidx.compose.material3.AppBarRowScope
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import kz.rymbek.platform.common.core.design.foundation.components.icon.AppIcon
import kz.rymbek.platform.common.core.design.foundation.icons.PlatformIcons
import kz.rymbek.platform.common.core.design.foundation.preview.annotation.ComponentPreviews

@Composable
fun AppAppBarRow(
    modifier: Modifier = Modifier,
    overflowIndicator: @Composable (AppBarMenuState) -> Unit =
        { menuState -> AppBarOverflowIndicator(menuState) },
    maxItemCount: Int = Int.MAX_VALUE,
    content: AppBarRowScope.() -> Unit,
) {
    AppBarRow(
        modifier = modifier,
        overflowIndicator = overflowIndicator,
        maxItemCount = maxItemCount,
        content = content,
    )
}

@ComponentPreviews
@Composable
private fun AppAppBarRowPreview() {
    AppAppBarRow {
        repeat(3) { index ->
            clickableItem(
                onClick = {},
                icon = { AppIcon(imageVector = PlatformIcons.FilledCheck) },
                label = "Item ${index + 1}",
            )
        }
    }
}
