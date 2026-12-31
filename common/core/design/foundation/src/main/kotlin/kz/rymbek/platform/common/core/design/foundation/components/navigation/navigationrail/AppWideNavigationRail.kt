package kz.rymbek.platform.common.core.design.foundation.components.navigation.navigationrail

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.material3.WideNavigationRail
import androidx.compose.material3.WideNavigationRailColors
import androidx.compose.material3.WideNavigationRailDefaults
import androidx.compose.material3.WideNavigationRailState
import androidx.compose.material3.WideNavigationRailValue
import androidx.compose.material3.rememberWideNavigationRailState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.tooling.preview.PreviewParameter
import kz.rymbek.platform.common.core.design.foundation.components.container.AppRow
import kz.rymbek.platform.common.core.design.foundation.components.icon.AppIcon
import kz.rymbek.platform.common.core.design.foundation.components.text.AppText
import kz.rymbek.platform.common.core.design.foundation.icons.PlatformIcons
import kz.rymbek.platform.common.core.design.foundation.preview.annotation.ScreenPreviews
import kz.rymbek.platform.common.core.design.foundation.preview.provider.ExpandedStateProvider

@Composable
fun AppWideNavigationRail(
    modifier: Modifier = Modifier,
    state: WideNavigationRailState = rememberWideNavigationRailState(),
    shape: Shape = WideNavigationRailDefaults.shape,
    colors: WideNavigationRailColors = WideNavigationRailDefaults.colors(),
    header: @Composable (() -> Unit)? = null,
    windowInsets: WindowInsets = WideNavigationRailDefaults.windowInsets,
    arrangement: Arrangement.Vertical = WideNavigationRailDefaults.arrangement,
    contentPadding: PaddingValues = WideNavigationRailDefaults.ContentPadding,
    content: @Composable () -> Unit,
) {
    WideNavigationRail(
        modifier = modifier,
        state = state,
        shape = shape,
        colors = colors,
        header = header,
        windowInsets = windowInsets,
        arrangement = arrangement,
        contentPadding = contentPadding,
        content = content,
    )
}

@ScreenPreviews
@Composable
private fun AppWideNavigationRailPreview(
    @PreviewParameter(ExpandedStateProvider::class)
    expanded: Boolean,
) {
    AppRow {
        AppWideNavigationRail(
            state = rememberWideNavigationRailState(
                initialValue = if (expanded) {
                    WideNavigationRailValue.Expanded
                } else {
                    WideNavigationRailValue.Collapsed
                },
            ),
        ) {
            repeat(3) { index ->
                AppWideNavigationRailItem(
                    selected = index == 0,
                    onClick = {},
                    icon = { AppIcon(imageVector = PlatformIcons.FilledSettings) },
                    label = { AppText(text = "Item ${index + 1}") },
                    railExpanded = expanded,
                )
            }
        }
    }
}
