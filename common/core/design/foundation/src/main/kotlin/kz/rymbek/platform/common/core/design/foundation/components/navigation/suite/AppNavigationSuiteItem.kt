package kz.rymbek.platform.common.core.design.foundation.components.navigation.suite

import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.material3.NavigationItemColors
import androidx.compose.material3.adaptive.currentWindowAdaptiveInfoV2
import androidx.compose.material3.adaptive.navigationsuite.NavigationSuiteItem
import androidx.compose.material3.adaptive.navigationsuite.NavigationSuiteScaffoldDefaults
import androidx.compose.material3.adaptive.navigationsuite.NavigationSuiteType
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.PreviewParameter
import kz.rymbek.platform.common.core.design.foundation.components.icon.AppIcon
import kz.rymbek.platform.common.core.design.foundation.components.navigation.suite.base.NavigationSuiteScaffoldLabel
import kz.rymbek.platform.common.core.design.foundation.icons.PlatformIcons
import kz.rymbek.platform.common.core.design.foundation.preview.annotation.ComponentPreviews
import kz.rymbek.platform.common.core.design.foundation.preview.provider.SelectedStateProvider

@Composable
fun AppNavigationSuiteItem(
    selected: Boolean,
    onClick: () -> Unit,
    icon: @Composable () -> Unit,
    label: @Composable (() -> Unit)?,
    modifier: Modifier = Modifier,
    navigationSuiteType: NavigationSuiteType =
        NavigationSuiteScaffoldDefaults.navigationSuiteType(currentWindowAdaptiveInfoV2()),
    enabled: Boolean = true,
    badge: @Composable (() -> Unit)? = null,
    colors: NavigationItemColors? = null,
    interactionSource: MutableInteractionSource? = null,
) {
    NavigationSuiteItem(
        selected = selected,
        onClick = onClick,
        icon = icon,
        label = label,
        modifier = modifier,
        navigationSuiteType = navigationSuiteType,
        enabled = enabled,
        badge = badge,
        colors = colors,
        interactionSource = interactionSource,
    )
}

@ComponentPreviews
@Composable
private fun AppNavigationSuiteItemPreview(
    @PreviewParameter(SelectedStateProvider::class)
    selected: Boolean,
) {
    AppNavigationSuiteItem(
        selected = selected,
        onClick = {},
        icon = { AppIcon(imageVector = PlatformIcons.FilledSettings) },
        label = { NavigationSuiteScaffoldLabel(label = "Item") },
        navigationSuiteType = NavigationSuiteType.ShortNavigationBarCompact,
    )
}
