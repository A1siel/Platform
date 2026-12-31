package kz.rymbek.platform.common.core.design.foundation.components.navigation.navigationbar

import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.RowScope
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemColors
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.tooling.preview.PreviewParameter
import kz.rymbek.platform.common.core.design.foundation.components.badge.AppBadge
import kz.rymbek.platform.common.core.design.foundation.components.badge.AppBadgedBox
import kz.rymbek.platform.common.core.design.foundation.components.container.AppRow
import kz.rymbek.platform.common.core.design.foundation.components.icon.AppIcon
import kz.rymbek.platform.common.core.design.foundation.components.text.AppText
import kz.rymbek.platform.common.core.design.foundation.icons.PlatformIcons
import kz.rymbek.platform.common.core.design.foundation.preview.annotation.ComponentPreviews
import kz.rymbek.platform.common.core.design.foundation.preview.provider.SelectedStateProvider

@Composable
fun RowScope.AppNavigationBarItem(
    selected: Boolean,
    onClick: () -> Unit,
    icon: @Composable () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    label: @Composable (() -> Unit)? = null,
    alwaysShowLabel: Boolean = true,
    colors: NavigationBarItemColors = NavigationBarItemDefaults.colors(),
    interactionSource: MutableInteractionSource? = null,
) {
    NavigationBarItem(
        selected = selected,
        onClick = onClick,
        icon = icon,
        modifier = modifier,
        enabled = enabled,
        label = label,
        alwaysShowLabel = alwaysShowLabel,
        colors = colors,
        interactionSource = interactionSource,
    )
}

/** Готовый вариант: иконка по состоянию, подпись и метка задаются значениями. */
@Composable
fun RowScope.AppNavigationBarItem(
    selected: Boolean,
    onClick: () -> Unit,
    image: ImageVector,
    selectedImage: ImageVector,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    label: String,
    alwaysShowLabel: Boolean = true,
    badgeText: String? = null,
    colors: NavigationBarItemColors = NavigationBarItemDefaults.colors(),
    interactionSource: MutableInteractionSource? = null,
) {
    AppNavigationBarItem(
        selected = selected,
        onClick = onClick,
        icon = {
            AppBadgedBox(
                badge = {
                    if (badgeText != null) {
                        AppBadge { AppText(text = badgeText) }
                    }
                },
            ) {
                AppIcon(
                    imageVector = if (selected) selectedImage else image,
                    contentDescription = null,
                )
            }
        },
        modifier = modifier,
        enabled = enabled,
        label = {
            AppText(
                text = label,
                style = MaterialTheme.typography.labelSmall,
            )
        },
        alwaysShowLabel = alwaysShowLabel,
        colors = colors,
        interactionSource = interactionSource,
    )
}

@ComponentPreviews
@Composable
private fun AppNavigationBarItemPreview(
    @PreviewParameter(SelectedStateProvider::class)
    selected: Boolean,
) {
    AppRow {
        AppNavigationBarItem(
            selected = selected,
            onClick = {},
            image = PlatformIcons.OutlinedSettings,
            selectedImage = PlatformIcons.FilledSettings,
            label = "Item",
            badgeText = "3",
        )
    }
}
