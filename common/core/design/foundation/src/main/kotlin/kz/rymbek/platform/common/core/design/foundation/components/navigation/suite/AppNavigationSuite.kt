package kz.rymbek.platform.common.core.design.foundation.components.navigation.suite

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.material3.adaptive.currentWindowAdaptiveInfoV2
import androidx.compose.material3.adaptive.navigationsuite.NavigationSuite
import androidx.compose.material3.adaptive.navigationsuite.NavigationSuiteColors
import androidx.compose.material3.adaptive.navigationsuite.NavigationSuiteDefaults
import androidx.compose.material3.adaptive.navigationsuite.NavigationSuiteScaffoldDefaults
import androidx.compose.material3.adaptive.navigationsuite.NavigationSuiteScope
import androidx.compose.material3.adaptive.navigationsuite.NavigationSuiteType
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import kz.rymbek.platform.common.core.design.foundation.components.icon.AppIcon
import kz.rymbek.platform.common.core.design.foundation.components.navigation.suite.base.NavigationSuiteScaffoldLabel
import kz.rymbek.platform.common.core.design.foundation.icons.PlatformIcons
import kz.rymbek.platform.common.core.design.foundation.preview.annotation.ComponentPreviews

@Composable
fun AppNavigationSuite(
    navigationSuiteType: NavigationSuiteType,
    modifier: Modifier = Modifier,
    colors: NavigationSuiteColors = NavigationSuiteDefaults.colors(),
    verticalArrangement: Arrangement.Vertical = NavigationSuiteDefaults.verticalArrangement,
    primaryActionContent: @Composable (() -> Unit) = {},
    content: @Composable () -> Unit,
) {
    NavigationSuite(
        navigationSuiteType = navigationSuiteType,
        modifier = modifier,
        colors = colors,
        verticalArrangement = verticalArrangement,
        primaryActionContent = primaryActionContent,
        content = content,
    )
}

@Composable
fun AppNavigationSuite(
    modifier: Modifier = Modifier,
    layoutType: NavigationSuiteType =
        NavigationSuiteScaffoldDefaults.calculateFromAdaptiveInfo(currentWindowAdaptiveInfoV2()),
    colors: NavigationSuiteColors = NavigationSuiteDefaults.colors(),
    content: NavigationSuiteScope.() -> Unit,
) {
    NavigationSuite(
        modifier = modifier,
        layoutType = layoutType,
        colors = colors,
        content = content,
    )
}

@ComponentPreviews
@Composable
private fun AppNavigationSuitePreview() {
    AppNavigationSuite(navigationSuiteType = NavigationSuiteType.ShortNavigationBarCompact) {
        repeat(3) { index ->
            AppNavigationSuiteItem(
                selected = index == 0,
                onClick = {},
                icon = { AppIcon(imageVector = PlatformIcons.FilledSettings) },
                label = { NavigationSuiteScaffoldLabel(label = "Item ${index + 1}") },
            )
        }
    }
}
