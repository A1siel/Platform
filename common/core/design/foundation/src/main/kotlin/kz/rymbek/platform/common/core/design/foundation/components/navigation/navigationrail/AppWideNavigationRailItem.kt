package kz.rymbek.platform.common.core.design.foundation.components.navigation.navigationrail

import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.material3.NavigationItemColors
import androidx.compose.material3.NavigationItemIconPosition
import androidx.compose.material3.WideNavigationRailItem
import androidx.compose.material3.WideNavigationRailItemDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.PreviewParameter
import kz.rymbek.platform.common.core.design.foundation.components.icon.AppIcon
import kz.rymbek.platform.common.core.design.foundation.components.text.AppText
import kz.rymbek.platform.common.core.design.foundation.icons.PlatformIcons
import kz.rymbek.platform.common.core.design.foundation.preview.annotation.ComponentPreviews
import kz.rymbek.platform.common.core.design.foundation.preview.provider.ExpandedStateProvider

@Composable
fun AppWideNavigationRailItem(
    selected: Boolean,
    onClick: () -> Unit,
    icon: @Composable () -> Unit,
    label: @Composable (() -> Unit)?,
    railExpanded: Boolean,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    iconPosition: NavigationItemIconPosition =
        WideNavigationRailItemDefaults.iconPositionFor(railExpanded),
    colors: NavigationItemColors = WideNavigationRailItemDefaults.colors(),
    interactionSource: MutableInteractionSource? = null,
    indicatorPadding: PaddingValues =
        WideNavigationRailItemDefaults.indicatorPadding(railExpanded = railExpanded),
) {
    WideNavigationRailItem(
        selected = selected,
        onClick = onClick,
        icon = icon,
        label = label,
        railExpanded = railExpanded,
        modifier = modifier,
        enabled = enabled,
        iconPosition = iconPosition,
        colors = colors,
        interactionSource = interactionSource,
        indicatorPadding = indicatorPadding,
    )
}

@ComponentPreviews
@Composable
private fun AppWideNavigationRailItemPreview(
    @PreviewParameter(ExpandedStateProvider::class)
    expanded: Boolean,
) {
    AppWideNavigationRailItem(
        selected = true,
        onClick = {},
        icon = { AppIcon(imageVector = PlatformIcons.FilledSettings) },
        label = { AppText(text = "Item") },
        railExpanded = expanded,
    )
}
