package kz.rymbek.platform.common.core.design.foundation.components.dropdownmenu

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.ExposedDropdownMenuAnchorType
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuBoxScope
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.onFocusChanged
import kz.rymbek.platform.common.core.design.foundation.components.dropdownmenu.large.LargeDropDownMenuDialog
import kz.rymbek.platform.common.core.design.foundation.components.dropdownmenu.small.SmallDropDownMenu
import kz.rymbek.platform.common.core.design.foundation.components.textfield.base.TextFieldLabel
import kz.rymbek.platform.common.core.design.foundation.components.textfield.base.validationSupportingText
import kz.rymbek.platform.common.core.design.foundation.components.textfield.outlined.AppOutlinedTextField

/** С этого числа строк вместо меню открывается окно с поиском. */
private const val SEARCH_MIN_ITEMS = 10

@Composable
fun AppExposedDropdownMenuBox(
    expanded: Boolean,
    onExpandedChange: (Boolean) -> Unit,
    modifier: Modifier = Modifier,
    content: @Composable ExposedDropdownMenuBoxScope.() -> Unit,
) {
    ExposedDropdownMenuBox(
        expanded = expanded,
        onExpandedChange = onExpandedChange,
        modifier = modifier,
        content = content,
    )
}

/** Готовое поле без выбранной строки: выбор сразу уходит в [onItemSelected]. */
@Composable
fun <T : Any> AppExposedDropdownMenuBox(
    items: List<T>,
    key: ((T) -> Any)?,
    onItemSelected: (item: T?) -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    label: String? = null,
    itemLabel: (T) -> String = { it.toString() },
    itemImage: (T) -> Any? = { null },
    errorMessage: String? = null,
    allowEmptySelection: Boolean = false,
    emptyLabel: String = "Не выбрано",
) {
    AppExposedDropdownMenuBox(
        items = items,
        selectedKey = null,
        itemLabel = itemLabel,
        key = key,
        onItemSelected = onItemSelected,
        modifier = modifier,
        enabled = enabled,
        label = label,
        itemImage = itemImage,
        allowEmptySelection = allowEmptySelection,
        emptyLabel = emptyLabel,
        errorMessage = errorMessage,
    )
}

/**
 * Готовое поле с выбором из [items]. Короткий список открывается меню под полем, длинный окном с
 * поиском. Пустой список не открывается.
 */
@Composable
fun <T : Any, KEY : Any> AppExposedDropdownMenuBox(
    items: List<T>,
    selectedKey: KEY?,
    itemLabel: (T) -> String,
    key: ((T) -> Any)?,
    onItemSelected: (item: T?) -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    label: String? = null,
    itemImage: (T) -> Any? = { null },
    allowEmptySelection: Boolean = false,
    emptyLabel: String = "Не выбрано",
    errorMessage: String? = null,
) {
    val canExpand = enabled && items.isNotEmpty()
    // Когда список приходит или пропадает, меню закрыто: само оно открываться не должно.
    var expanded by rememberSaveable(canExpand) { mutableStateOf(false) }

    val selectedItem = remember(items, selectedKey) {
        items.firstOrNull { selectedKey != null && key?.invoke(it) == selectedKey }
    }
    val onDismissRequest = { expanded = false }
    val onSelectItem: (T?) -> Unit = {
        expanded = false
        onItemSelected(it)
    }

    AppExposedDropdownMenuBox(
        expanded = expanded,
        onExpandedChange = { expanded = it },
        modifier = modifier,
    ) {
        AppOutlinedTextField(
            value = selectedItem?.let(itemLabel) ?: emptyLabel,
            onValueChange = {},
            modifier = Modifier
                .menuAnchor(
                    type = ExposedDropdownMenuAnchorType.PrimaryNotEditable,
                    enabled = canExpand,
                )
                .fillMaxWidth()
                .onFocusChanged { focusState ->
                    if (focusState.isFocused && canExpand) {
                        expanded = true
                    }
                },
            enabled = enabled,
            readOnly = true,
            label = label?.let { { TextFieldLabel(text = it) } },
            trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = expanded) },
            supportingText = validationSupportingText(errorMessage),
            isError = errorMessage != null,
            singleLine = true,
            colors = ExposedDropdownMenuDefaults.outlinedTextFieldColors(),
        )

        if (items.size < SEARCH_MIN_ITEMS) {
            SmallDropDownMenu(
                expanded = expanded,
                items = items,
                selectedItem = selectedItem,
                itemLabel = itemLabel,
                itemImage = itemImage,
                onSelectItem = onSelectItem,
                onDismissRequest = onDismissRequest,
                allowEmptySelection = allowEmptySelection,
                emptyLabel = emptyLabel,
            )
        } else if (expanded) {
            LargeDropDownMenuDialog(
                items = items,
                selectedItem = selectedItem,
                itemLabel = itemLabel,
                itemImage = itemImage,
                key = key,
                onSelectItem = onSelectItem,
                onDismissRequest = onDismissRequest,
                allowEmptySelection = allowEmptySelection,
                emptyLabel = emptyLabel,
            )
        }
    }
}
