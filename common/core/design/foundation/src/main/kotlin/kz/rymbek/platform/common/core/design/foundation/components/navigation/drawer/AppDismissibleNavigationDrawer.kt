package kz.rymbek.platform.common.core.design.foundation.components.navigation.drawer

import androidx.compose.material3.DismissibleNavigationDrawer
import androidx.compose.material3.DrawerState
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import kz.rymbek.platform.common.core.design.foundation.components.icon.AppIcon
import kz.rymbek.platform.common.core.design.foundation.components.text.AppText
import kz.rymbek.platform.common.core.design.foundation.icons.PlatformIcons
import kz.rymbek.platform.common.core.design.foundation.preview.annotation.ScreenPreviews

@Composable
fun AppDismissibleNavigationDrawer(
    drawerContent: @Composable () -> Unit,
    modifier: Modifier = Modifier,
    drawerState: DrawerState = rememberDrawerState(DrawerValue.Closed),
    gesturesEnabled: Boolean = true,
    content: @Composable () -> Unit,
) {
    DismissibleNavigationDrawer(
        drawerContent = drawerContent,
        modifier = modifier,
        drawerState = drawerState,
        gesturesEnabled = gesturesEnabled,
        content = content,
    )
}

@ScreenPreviews
@Composable
private fun AppDismissibleNavigationDrawerPreview() {
    AppDismissibleNavigationDrawer(
        drawerContent = {
            AppDismissibleDrawerSheet {
                repeat(3) { index ->
                    AppNavigationDrawerItem(
                        label = { AppText(text = "Item ${index + 1}") },
                        selected = index == 0,
                        onClick = {},
                        icon = { AppIcon(imageVector = PlatformIcons.FilledSettings) },
                    )
                }
            }
        },
        drawerState = rememberDrawerState(initialValue = DrawerValue.Open),
    ) {
        AppText(text = "Content")
    }
}
