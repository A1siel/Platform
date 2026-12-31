package kz.rymbek.platform.common.core.design.foundation.components.badge

import androidx.compose.runtime.Composable
import kz.rymbek.platform.common.core.design.foundation.components.icon.AppIcon
import kz.rymbek.platform.common.core.design.foundation.components.text.AppText
import kz.rymbek.platform.common.core.design.foundation.icons.PlatformIcons
import kz.rymbek.platform.common.core.design.foundation.preview.annotation.ComponentPreviews

@ComponentPreviews
@Composable
private fun AppBadgeDotPreview() {
    AppBadge()
}

@ComponentPreviews
@Composable
private fun AppBadgeCountPreview() {
    AppBadge {
        AppText(text = "3")
    }
}

@ComponentPreviews
@Composable
private fun AppBadgeOverflowPreview() {
    AppBadge {
        AppText(text = "99+")
    }
}

@Composable
private fun BadgePreviewIcon() {
    AppIcon(
        imageVector = PlatformIcons.FilledCheck,
        contentDescription = "Example content",
    )
}

@ComponentPreviews
@Composable
private fun AppBadgedBoxDotPreview() {
    AppBadgedBox(
        badge = {
            AppBadge()
        },
    ) {
        BadgePreviewIcon()
    }
}

@ComponentPreviews
@Composable
private fun AppBadgedBoxCountPreview() {
    AppBadgedBox(
        badge = {
            AppBadge {
                AppText(text = "3")
            }
        },
    ) {
        BadgePreviewIcon()
    }
}

@ComponentPreviews
@Composable
private fun AppBadgedBoxOverflowPreview() {
    AppBadgedBox(
        badge = {
            AppBadge {
                AppText(text = "99+")
            }
        },
    ) {
        BadgePreviewIcon()
    }
}
