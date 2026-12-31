package kz.rymbek.platform.common.core.design.foundation.components.navigation.navigationbar

import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.material3.ShortNavigationBar
import androidx.compose.material3.ShortNavigationBarArrangement
import androidx.compose.material3.ShortNavigationBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import kz.rymbek.platform.common.core.design.foundation.components.icon.AppIcon
import kz.rymbek.platform.common.core.design.foundation.components.text.AppText
import kz.rymbek.platform.common.core.design.foundation.icons.PlatformIcons
import kz.rymbek.platform.common.core.design.foundation.preview.annotation.ComponentPreviews

@Composable
fun AppShortNavigationBar(
    modifier: Modifier = Modifier,
    containerColor: Color = ShortNavigationBarDefaults.containerColor,
    contentColor: Color = ShortNavigationBarDefaults.contentColor,
    windowInsets: WindowInsets = ShortNavigationBarDefaults.windowInsets,
    arrangement: ShortNavigationBarArrangement = ShortNavigationBarDefaults.arrangement,
    content: @Composable () -> Unit,
) {
    ShortNavigationBar(
        modifier = modifier,
        containerColor = containerColor,
        contentColor = contentColor,
        windowInsets = windowInsets,
        arrangement = arrangement,
        content = content,
    )
}

@ComponentPreviews
@Composable
private fun AppShortNavigationBarPreview() {
    AppShortNavigationBar {
        repeat(3) { index ->
            AppShortNavigationBarItem(
                selected = index == 0,
                onClick = {},
                icon = { AppIcon(imageVector = PlatformIcons.FilledSettings) },
                label = { AppText(text = "Item ${index + 1}") },
            )
        }
    }
}
