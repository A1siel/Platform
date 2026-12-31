package kz.rymbek.platform.common.core.design.foundation.components.navigation.drawer

import androidx.compose.foundation.layout.width
import androidx.compose.material3.PermanentNavigationDrawer
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import kz.rymbek.platform.common.core.design.foundation.components.icon.AppIcon
import kz.rymbek.platform.common.core.design.foundation.components.text.AppText
import kz.rymbek.platform.common.core.design.foundation.constants.PlatformItemWidth
import kz.rymbek.platform.common.core.design.foundation.icons.PlatformIcons
import kz.rymbek.platform.common.core.design.foundation.preview.annotation.ScreenPreviews

@Composable
fun AppPermanentNavigationDrawer(
    drawerContent: @Composable () -> Unit,
    modifier: Modifier = Modifier,
    content: @Composable () -> Unit,
) {
    PermanentNavigationDrawer(
        drawerContent = drawerContent,
        modifier = modifier,
        content = content,
    )
}

@ScreenPreviews
@Composable
private fun AppPermanentNavigationDrawerPreview() {
    AppPermanentNavigationDrawer(
        drawerContent = {
            AppPermanentDrawerSheet(modifier = Modifier.width(PlatformItemWidth.medium)) {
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
    ) {
        AppText(text = "Content")
    }
}
