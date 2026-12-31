package kz.rymbek.platform.common.core.design.foundation.components.navigation.suite

import androidx.compose.material3.adaptive.currentWindowAdaptiveInfoV2
import androidx.compose.material3.adaptive.navigationsuite.NavigationSuiteScaffoldDefaults
import androidx.compose.material3.adaptive.navigationsuite.NavigationSuiteScaffoldLayout
import androidx.compose.material3.adaptive.navigationsuite.NavigationSuiteScaffoldState
import androidx.compose.material3.adaptive.navigationsuite.NavigationSuiteType
import androidx.compose.material3.adaptive.navigationsuite.rememberNavigationSuiteScaffoldState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import kz.rymbek.platform.common.core.design.foundation.components.icon.AppIcon
import kz.rymbek.platform.common.core.design.foundation.components.navigation.suite.base.NavigationSuiteScaffoldLabel
import kz.rymbek.platform.common.core.design.foundation.components.text.AppText
import kz.rymbek.platform.common.core.design.foundation.icons.PlatformIcons
import kz.rymbek.platform.common.core.design.foundation.preview.annotation.ScreenPreviews

@Composable
fun AppNavigationSuiteScaffoldLayout(
    navigationSuite: @Composable () -> Unit,
    navigationSuiteType: NavigationSuiteType,
    state: NavigationSuiteScaffoldState = rememberNavigationSuiteScaffoldState(),
    primaryActionContent: @Composable (() -> Unit) = {},
    primaryActionContentHorizontalAlignment: Alignment.Horizontal =
        NavigationSuiteScaffoldDefaults.primaryActionContentAlignment,
    content: @Composable () -> Unit,
) {
    NavigationSuiteScaffoldLayout(
        navigationSuite = navigationSuite,
        navigationSuiteType = navigationSuiteType,
        state = state,
        primaryActionContent = primaryActionContent,
        primaryActionContentHorizontalAlignment = primaryActionContentHorizontalAlignment,
        content = content,
    )
}

@Composable
fun AppNavigationSuiteScaffoldLayout(
    navigationSuite: @Composable () -> Unit,
    layoutType: NavigationSuiteType =
        NavigationSuiteScaffoldDefaults.calculateFromAdaptiveInfo(currentWindowAdaptiveInfoV2()),
    state: NavigationSuiteScaffoldState = rememberNavigationSuiteScaffoldState(),
    content: @Composable () -> Unit = {},
) {
    NavigationSuiteScaffoldLayout(
        navigationSuite = navigationSuite,
        layoutType = layoutType,
        state = state,
        content = content,
    )
}

@ScreenPreviews
@Composable
private fun AppNavigationSuiteScaffoldLayoutPreview() {
    AppNavigationSuiteScaffoldLayout(
        navigationSuite = {
            AppNavigationSuite(
                navigationSuiteType = NavigationSuiteType.ShortNavigationBarCompact,
            ) {
                repeat(3) { index ->
                    AppNavigationSuiteItem(
                        selected = index == 0,
                        onClick = {},
                        icon = { AppIcon(imageVector = PlatformIcons.FilledSettings) },
                        label = { NavigationSuiteScaffoldLabel(label = "Item ${index + 1}") },
                    )
                }
            }
        },
        navigationSuiteType = NavigationSuiteType.ShortNavigationBarCompact,
    ) {
        AppText(text = "Content")
    }
}
