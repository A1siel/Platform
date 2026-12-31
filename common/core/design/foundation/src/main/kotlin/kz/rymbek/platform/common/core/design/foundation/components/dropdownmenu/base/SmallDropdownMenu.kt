package kz.rymbek.platform.common.core.design.foundation.components.dropdownmenu.base

import androidx.compose.material3.ExposedDropdownMenuBoxScope
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import kz.rymbek.platform.common.core.design.foundation.components.dropdownmenu.AppExposedDropdownMenu

/** Меню под полем для короткого списка. */
@Composable
internal fun <T : Any> ExposedDropdownMenuBoxScope.SmallDropdownMenu(
    expanded: Boolean,
    items: List<T>,
    selectedItem: T?,
    itemLabel: (T) -> String,
    itemImage: (T) -> Any?,
    onSelectItem: (item: T?) -> Unit,
    onDismissRequest: () -> Unit,
    allowEmptySelection: Boolean,
    emptyLabel: String,
    modifier: Modifier = Modifier,
) {
    AppExposedDropdownMenu(
        expanded = expanded,
        onDismissRequest = onDismissRequest,
        modifier = modifier,
    ) {
        if (allowEmptySelection) {
            DropdownMenuRow(
                text = emptyLabel,
                isSelected = selectedItem == null,
                isLast = false,
                onClick = { onSelectItem(null) },
            )
        }
        items.forEachIndexed { index, item ->
            DropdownMenuRow(
                text = itemLabel(item),
                isSelected = item == selectedItem,
                isLast = index == items.lastIndex,
                onClick = { onSelectItem(item) },
                image = itemImage(item),
            )
        }
    }
}
