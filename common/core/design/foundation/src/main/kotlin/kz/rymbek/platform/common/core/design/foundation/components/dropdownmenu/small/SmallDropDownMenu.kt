package kz.rymbek.platform.common.core.design.foundation.components.dropdownmenu.small

import androidx.compose.material3.ExposedDropdownMenuBoxScope
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import kz.rymbek.platform.common.core.design.foundation.components.dropdownmenu.base.DropDownMenuRow
import kz.rymbek.platform.common.core.design.foundation.components.dropdownmenu.exposed.AppExposedDropDownMenu

/** Меню под полем для короткого списка. */
@Composable
fun <T : Any> ExposedDropdownMenuBoxScope.SmallDropDownMenu(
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
    AppExposedDropDownMenu(
        expanded = expanded,
        onDismissRequest = onDismissRequest,
        modifier = modifier,
    ) {
        if (allowEmptySelection) {
            DropDownMenuRow(
                text = emptyLabel,
                isSelected = selectedItem == null,
                isLast = false,
                onClick = { onSelectItem(null) },
            )
        }
        items.forEachIndexed { index, item ->
            DropDownMenuRow(
                text = itemLabel(item),
                isSelected = item == selectedItem,
                isLast = index == items.lastIndex,
                onClick = { onSelectItem(item) },
                image = itemImage(item),
            )
        }
    }
}
