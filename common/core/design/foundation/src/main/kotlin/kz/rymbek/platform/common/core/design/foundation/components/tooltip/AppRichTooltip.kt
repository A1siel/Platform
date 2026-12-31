package kz.rymbek.platform.common.core.design.foundation.components.tooltip

import androidx.compose.material3.RichTooltip
import androidx.compose.material3.RichTooltipColors
import androidx.compose.material3.TooltipAnchorPosition
import androidx.compose.material3.TooltipDefaults
import androidx.compose.material3.TooltipScope
import androidx.compose.material3.rememberTooltipState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import kz.rymbek.platform.common.core.design.foundation.components.container.AppBox
import kz.rymbek.platform.common.core.design.foundation.components.icon.AppIcon
import kz.rymbek.platform.common.core.design.foundation.components.text.AppText
import kz.rymbek.platform.common.core.design.foundation.icons.PlatformIcons
import kz.rymbek.platform.common.core.design.foundation.preview.annotation.ScreenPreviews

@Composable
fun TooltipScope.AppRichTooltip(
    modifier: Modifier = Modifier,
    title: (@Composable () -> Unit)? = null,
    action: (@Composable () -> Unit)? = null,
    caretShape: (Shape)? = null,
    maxWidth: Dp = TooltipDefaults.richTooltipMaxWidth,
    shape: Shape = TooltipDefaults.richTooltipContainerShape,
    colors: RichTooltipColors = TooltipDefaults.richTooltipColors(),
    tonalElevation: Dp = 0.dp,
    shadowElevation: Dp = 3.dp,
    text: @Composable () -> Unit,
) {
    RichTooltip(
        modifier = modifier,
        title = title,
        action = action,
        caretShape = caretShape,
        maxWidth = maxWidth,
        shape = shape,
        colors = colors,
        tonalElevation = tonalElevation,
        shadowElevation = shadowElevation,
        text = text,
    )
}

@ScreenPreviews
@Composable
private fun AppRichTooltipPreview() {
    AppBox(contentAlignment = Alignment.Center) {
        AppTooltipBox(
            positionProvider = TooltipDefaults.rememberTooltipPositionProvider(
                positioning = TooltipAnchorPosition.Above,
            ),
            tooltip = {
                AppRichTooltip(title = { AppText(text = "Title") }) {
                    AppText(text = "Supporting text")
                }
            },
            state = rememberTooltipState(
                initialIsVisible = true,
                isPersistent = true,
            ),
        ) {
            AppIcon(imageVector = PlatformIcons.FilledCheck)
        }
    }
}
