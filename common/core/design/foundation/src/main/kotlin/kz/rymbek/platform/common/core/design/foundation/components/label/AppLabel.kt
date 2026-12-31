package kz.rymbek.platform.common.core.design.foundation.components.label

import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.material3.Label
import androidx.compose.material3.TooltipScope
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import kz.rymbek.platform.common.core.design.foundation.components.container.AppBox
import kz.rymbek.platform.common.core.design.foundation.components.icon.AppIcon
import kz.rymbek.platform.common.core.design.foundation.components.text.AppText
import kz.rymbek.platform.common.core.design.foundation.components.tooltip.AppPlainTooltip
import kz.rymbek.platform.common.core.design.foundation.icons.PlatformIcons
import kz.rymbek.platform.common.core.design.foundation.preview.annotation.ScreenPreviews

@Composable
fun AppLabel(
    label: @Composable TooltipScope.() -> Unit,
    modifier: Modifier = Modifier,
    interactionSource: MutableInteractionSource? = null,
    isPersistent: Boolean = false,
    content: @Composable () -> Unit,
) {
    Label(
        label = label,
        modifier = modifier,
        interactionSource = interactionSource,
        isPersistent = isPersistent,
        content = content,
    )
}

@ScreenPreviews
@Composable
private fun AppLabelPreview() {
    AppBox(contentAlignment = Alignment.Center) {
        AppLabel(
            label = {
                AppPlainTooltip {
                    AppText(text = "Label")
                }
            },
            isPersistent = true,
        ) {
            AppIcon(imageVector = PlatformIcons.FilledCheck)
        }
    }
}
