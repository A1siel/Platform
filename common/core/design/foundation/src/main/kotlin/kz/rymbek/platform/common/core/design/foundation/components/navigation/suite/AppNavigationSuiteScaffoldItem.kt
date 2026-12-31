package kz.rymbek.platform.common.core.design.foundation.components.navigation.suite

import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.material3.adaptive.navigationsuite.NavigationSuiteItemColors
import androidx.compose.material3.adaptive.navigationsuite.NavigationSuiteScope
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import kz.rymbek.platform.common.core.design.foundation.components.icon.AppIcon
import kz.rymbek.platform.common.core.design.foundation.components.navigation.suite.base.NavigationSuiteScaffoldLabel
import kz.rymbek.platform.common.core.design.foundation.components.text.AppText
import kz.rymbek.platform.common.core.design.foundation.icons.PlatformIcons
import kz.rymbek.platform.common.core.design.foundation.preview.annotation.ScreenPreviews

fun NavigationSuiteScope.appNavigationSuiteScaffoldItem(
    selectedIcon: ImageVector,
    unselectedIcon: ImageVector,
    selected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    label: @Composable (() -> Unit)? = null,
    alwaysShowLabel: Boolean = true,
    badge: (@Composable () -> Unit)? = null,
    colors: NavigationSuiteItemColors? = null,
    interactionSource: MutableInteractionSource? = null,
) {
    item(
        selected = selected,
        onClick = onClick,
        icon = {
            val image = if (selected) selectedIcon else unselectedIcon
            AppIcon(
                imageVector = image,
                contentDescription = image.name.takeIf { label == null },
            )
        },
        modifier = modifier,
        enabled = enabled,
        label = label,
        alwaysShowLabel = alwaysShowLabel,
        badge = badge,
        colors = colors,
        interactionSource = interactionSource,
    )
}

@ScreenPreviews
@Composable
private fun AppNavigationSuiteScaffoldItemPreview() {
    AppNavigationSuiteScaffold(
        navigationSuiteItems = {
            repeat(3) { index ->
                appNavigationSuiteScaffoldItem(
                    selectedIcon = PlatformIcons.FilledSettings,
                    unselectedIcon = PlatformIcons.OutlinedSettings,
                    selected = index == 0,
                    onClick = {},
                    label = { NavigationSuiteScaffoldLabel(label = "Item ${index + 1}") },
                )
            }
        },
    ) {
        AppText(text = "Content")
    }
}
