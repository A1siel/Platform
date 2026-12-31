package kz.rymbek.platform.common.core.design.foundation.components.container

import androidx.compose.foundation.layout.FlexBox
import androidx.compose.foundation.layout.FlexBoxConfig
import androidx.compose.foundation.layout.FlexBoxScope
import androidx.compose.foundation.layout.FlexWrap
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import kz.rymbek.platform.common.core.design.foundation.components.chip.base.ChipLabel
import kz.rymbek.platform.common.core.design.foundation.components.chip.suggestion.AppSuggestionChip
import kz.rymbek.platform.common.core.design.foundation.constants.PlatformPaddings
import kz.rymbek.platform.common.core.design.foundation.preview.annotation.ComponentPreviews

@Composable
fun AppFlexBox(
    modifier: Modifier = Modifier,
    config: FlexBoxConfig = FlexBoxConfig,
    content: @Composable FlexBoxScope.() -> Unit,
) {
    FlexBox(
        modifier = modifier,
        config = config,
        content = content,
    )
}

@ComponentPreviews
@Composable
private fun AppFlexBoxPreview() {
    AppFlexBox(
        config = {
            wrap(FlexWrap.Wrap)
            gap(PlatformPaddings.default)
        },
    ) {
        repeat(8) { index ->
            AppSuggestionChip(
                onClick = {},
                label = { ChipLabel(text = "Item ${index + 1}") },
            )
        }
    }
}
