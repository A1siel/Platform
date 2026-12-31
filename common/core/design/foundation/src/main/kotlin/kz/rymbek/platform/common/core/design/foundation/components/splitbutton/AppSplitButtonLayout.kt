package kz.rymbek.platform.common.core.design.foundation.components.splitbutton

import androidx.compose.material3.SplitButtonDefaults
import androidx.compose.material3.SplitButtonLayout
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.Dp
import kz.rymbek.platform.common.core.design.foundation.components.icon.AppIcon
import kz.rymbek.platform.common.core.design.foundation.components.text.AppText
import kz.rymbek.platform.common.core.design.foundation.icons.PlatformIcons
import kz.rymbek.platform.common.core.design.foundation.preview.annotation.ComponentPreviews

@Composable
fun AppSplitButtonLayout(
    leadingButton: @Composable () -> Unit,
    trailingButton: @Composable () -> Unit,
    modifier: Modifier = Modifier,
    spacing: Dp = SplitButtonDefaults.Spacing,
) {
    SplitButtonLayout(
        leadingButton = leadingButton,
        trailingButton = trailingButton,
        modifier = modifier,
        spacing = spacing,
    )
}

@ComponentPreviews
@Composable
private fun AppSplitButtonLayoutPreview() {
    AppSplitButtonLayout(
        leadingButton = {
            SplitButtonDefaults.LeadingButton(onClick = {}) {
                AppText(text = "Save")
            }
        },
        trailingButton = {
            SplitButtonDefaults.TrailingButton(onClick = {}) {
                AppIcon(imageVector = PlatformIcons.FilledKeyboardArrowDown)
            }
        },
    )
}
