package kz.rymbek.platform.common.core.design.compound.components.info

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.Dp
import kz.rymbek.platform.common.core.design.foundation.components.container.AppRow
import kz.rymbek.platform.common.core.design.foundation.components.icon.AppIcon
import kz.rymbek.platform.common.core.design.foundation.components.text.AppText
import kz.rymbek.platform.common.core.design.foundation.constants.PlatformIconSize
import kz.rymbek.platform.common.core.design.foundation.constants.PlatformPaddings
import kz.rymbek.platform.common.core.design.foundation.icons.PlatformIcons
import kz.rymbek.platform.common.core.design.foundation.preview.annotation.ComponentPreviews

@Composable
fun IconWithContent(
    icon: ImageVector,
    modifier: Modifier = Modifier,
    iconSize: Dp = PlatformIconSize.xs,
    spacing: Dp = PlatformPaddings.element,
    content: @Composable () -> Unit,
) {
    AppRow(
        modifier = modifier,
        horizontalArrangement = Arrangement.spacedBy(spacing),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        AppIcon(
            imageVector = icon,
            modifier = Modifier.size(iconSize),
        )
        content()
    }
}

@ComponentPreviews
@Composable
private fun IconWithContentPreview() {
    IconWithContent(icon = PlatformIcons.FilledCheck) {
        AppText(text = "Content")
    }
}
