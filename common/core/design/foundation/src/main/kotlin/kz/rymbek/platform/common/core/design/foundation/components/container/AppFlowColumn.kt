package kz.rymbek.platform.common.core.design.foundation.components.container

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.FlowColumn
import androidx.compose.foundation.layout.FlowColumnScope
import androidx.compose.foundation.layout.height
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import kz.rymbek.platform.common.core.design.foundation.components.chip.base.ChipLabel
import kz.rymbek.platform.common.core.design.foundation.components.chip.suggestion.AppSuggestionChip
import kz.rymbek.platform.common.core.design.foundation.constants.PlatformImageSize
import kz.rymbek.platform.common.core.design.foundation.preview.annotation.ComponentPreviews

@Composable
fun AppFlowColumn(
    modifier: Modifier = Modifier,
    verticalArrangement: Arrangement.Vertical = Arrangement.Top,
    horizontalArrangement: Arrangement.Horizontal = Arrangement.Start,
    itemHorizontalAlignment: Alignment.Horizontal = Alignment.Start,
    maxItemsInEachColumn: Int = Int.MAX_VALUE,
    maxLines: Int = Int.MAX_VALUE,
    content: @Composable FlowColumnScope.() -> Unit,
) {
    FlowColumn(
        modifier = modifier,
        verticalArrangement = verticalArrangement,
        horizontalArrangement = horizontalArrangement,
        itemHorizontalAlignment = itemHorizontalAlignment,
        maxItemsInEachColumn = maxItemsInEachColumn,
        maxLines = maxLines,
        content = content,
    )
}

@ComponentPreviews
@Composable
private fun AppFlowColumnPreview() {
    AppFlowColumn(modifier = Modifier.height(PlatformImageSize.xl)) {
        repeat(8) { index ->
            AppSuggestionChip(
                onClick = {},
                label = { ChipLabel(text = "Item ${index + 1}") },
            )
        }
    }
}
