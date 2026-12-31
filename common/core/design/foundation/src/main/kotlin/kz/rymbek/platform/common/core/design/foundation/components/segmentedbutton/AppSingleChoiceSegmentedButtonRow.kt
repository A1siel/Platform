package kz.rymbek.platform.common.core.design.foundation.components.segmentedbutton

import androidx.compose.material3.SegmentedButtonDefaults
import androidx.compose.material3.SingleChoiceSegmentedButtonRow
import androidx.compose.material3.SingleChoiceSegmentedButtonRowScope
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.Dp
import kz.rymbek.platform.common.core.design.foundation.components.text.AppText
import kz.rymbek.platform.common.core.design.foundation.preview.annotation.ComponentPreviews

@Composable
fun AppSingleChoiceSegmentedButtonRow(
    modifier: Modifier = Modifier,
    space: Dp = SegmentedButtonDefaults.BorderWidth,
    content: @Composable SingleChoiceSegmentedButtonRowScope.() -> Unit,
) {
    SingleChoiceSegmentedButtonRow(
        modifier = modifier,
        space = space,
        content = content,
    )
}

@Composable
fun <T : Any> AppSingleChoiceSegmentedButtonRow(
    items: List<T>,
    selectedIndex: Int,
    onItemSelected: (T) -> Unit,
    label: @Composable (T) -> Unit,
    modifier: Modifier = Modifier,
    space: Dp = SegmentedButtonDefaults.BorderWidth,
) {
    AppSingleChoiceSegmentedButtonRow(
        modifier = modifier,
        space = space,
    ) {
        items.forEachIndexed { index, item ->
            AppSegmentedButton(
                selected = index == selectedIndex,
                onClick = { onItemSelected(item) },
                shape = SegmentedButtonDefaults.itemShape(
                    index = index,
                    count = items.size,
                ),
                label = { label(item) },
            )
        }
    }
}

@ComponentPreviews
@Composable
private fun AppSingleChoiceSegmentedButtonRowPreview() {
    AppSingleChoiceSegmentedButtonRow(
        items = listOf("Day", "Week", "Month"),
        selectedIndex = 0,
        onItemSelected = {},
        label = { AppText(text = it) },
    )
}
