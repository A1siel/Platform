package kz.rymbek.platform.common.core.design.foundation.components.navigation.navigationbar

import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.material3.NavigationItemColors
import androidx.compose.material3.NavigationItemIconPosition
import androidx.compose.material3.ShortNavigationBarItem
import androidx.compose.material3.ShortNavigationBarItemDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.PreviewParameter
import kz.rymbek.platform.common.core.design.foundation.components.icon.AppIcon
import kz.rymbek.platform.common.core.design.foundation.components.text.AppText
import kz.rymbek.platform.common.core.design.foundation.icons.PlatformIcons
import kz.rymbek.platform.common.core.design.foundation.preview.annotation.ComponentPreviews
import kz.rymbek.platform.common.core.design.foundation.preview.provider.SelectedStateProvider

@Composable
fun AppShortNavigationBarItem(
    selected: Boolean,
    onClick: () -> Unit,
    icon: @Composable () -> Unit,
    label: @Composable (() -> Unit)?,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    iconPosition: NavigationItemIconPosition = NavigationItemIconPosition.Top,
    colors: NavigationItemColors = ShortNavigationBarItemDefaults.colors(),
    interactionSource: MutableInteractionSource? = null,
) {
    ShortNavigationBarItem(
        selected = selected,
        onClick = onClick,
        icon = icon,
        label = label,
        modifier = modifier,
        enabled = enabled,
        iconPosition = iconPosition,
        colors = colors,
        interactionSource = interactionSource,
    )
}

@ComponentPreviews
@Composable
private fun AppShortNavigationBarItemPreview(
    @PreviewParameter(SelectedStateProvider::class)
    selected: Boolean,
) {
    AppShortNavigationBarItem(
        selected = selected,
        onClick = {},
        icon = { AppIcon(imageVector = PlatformIcons.FilledSettings) },
        label = { AppText(text = "Item") },
    )
}
