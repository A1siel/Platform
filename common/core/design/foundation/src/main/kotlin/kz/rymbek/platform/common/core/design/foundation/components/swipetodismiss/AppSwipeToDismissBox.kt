package kz.rymbek.platform.common.core.design.foundation.components.swipetodismiss

import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.SwipeToDismissBox
import androidx.compose.material3.SwipeToDismissBoxState
import androidx.compose.material3.SwipeToDismissBoxValue
import androidx.compose.material3.rememberSwipeToDismissBoxState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import kz.rymbek.platform.common.core.design.foundation.components.container.AppColumn
import kz.rymbek.platform.common.core.design.foundation.components.listitem.AppListItem
import kz.rymbek.platform.common.core.design.foundation.components.listitem.base.ListItemContent
import kz.rymbek.platform.common.core.design.foundation.components.surface.AppSurface
import kz.rymbek.platform.common.core.design.foundation.components.text.AppText
import kz.rymbek.platform.common.core.design.foundation.preview.annotation.ComponentPreviews

@Composable
fun AppSwipeToDismissBox(
    state: SwipeToDismissBoxState,
    backgroundContent: @Composable RowScope.() -> Unit,
    modifier: Modifier = Modifier,
    enableDismissFromStartToEnd: Boolean = true,
    enableDismissFromEndToStart: Boolean = true,
    gesturesEnabled: Boolean = true,
    onDismiss: (SwipeToDismissBoxValue) -> Unit = {},
    content: @Composable RowScope.() -> Unit,
) {
    SwipeToDismissBox(
        state = state,
        backgroundContent = backgroundContent,
        modifier = modifier,
        enableDismissFromStartToEnd = enableDismissFromStartToEnd,
        enableDismissFromEndToStart = enableDismissFromEndToStart,
        gesturesEnabled = gesturesEnabled,
        onDismiss = onDismiss,
        content = content,
    )
}

@ComponentPreviews
@Composable
private fun AppSwipeToDismissBoxPreview() {
    AppColumn {
        listOf(
            SwipeToDismissBoxValue.Settled,
            SwipeToDismissBoxValue.EndToStart,
        ).forEach { value ->
            AppSwipeToDismissBox(
                state = rememberSwipeToDismissBoxState(initialValue = value),
                backgroundContent = {
                    AppSurface(
                        modifier = Modifier.fillMaxSize(),
                        color = MaterialTheme.colorScheme.errorContainer,
                    ) {
                        AppText(text = "Background")
                    }
                },
            ) {
                AppListItem {
                    ListItemContent(text = "Content")
                }
            }
        }
    }
}
