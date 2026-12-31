package kz.rymbek.platform.common.core.design.foundation.components.dropdownmenu.base

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.lazy.LazyListState
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.text.input.TextFieldLineLimits
import androidx.compose.foundation.text.input.rememberTextFieldState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.DialogProperties
import kz.rymbek.platform.common.core.design.foundation.components.card.AppElevatedCard
import kz.rymbek.platform.common.core.design.foundation.components.dialog.AppDialog
import kz.rymbek.platform.common.core.design.foundation.components.icon.AppIcon
import kz.rymbek.platform.common.core.design.foundation.components.list.lazy.column.AppLazyColumn
import kz.rymbek.platform.common.core.design.foundation.components.text.AppText
import kz.rymbek.platform.common.core.design.foundation.components.textfield.base.TextFieldPlaceholder
import kz.rymbek.platform.common.core.design.foundation.components.textfield.outlined.AppOutlinedTextField
import kz.rymbek.platform.common.core.design.foundation.constants.PlatformPaddings
import kz.rymbek.platform.common.core.design.foundation.icons.PlatformIcons
import kz.rymbek.platform.common.core.design.foundation.preview.annotation.ScreenPreviews

/**
 * Окно с поиском для длинного списка. Открывается на [selectedItem], искать каждый раз начинают
 * заново.
 */
@Composable
internal fun <T : Any> LargeDropdownMenuDialog(
    items: List<T>,
    selectedItem: T?,
    itemLabel: (T) -> String,
    itemImage: (T) -> Any?,
    key: ((T) -> Any)?,
    onSelectItem: (item: T?) -> Unit,
    onDismissRequest: () -> Unit,
    allowEmptySelection: Boolean,
    emptyLabel: String,
    modifier: Modifier = Modifier,
) {
    val searchState = rememberTextFieldState()
    val query = searchState.text.trim().toString()
    val foundItems = remember(items, query) {
        items.filter { itemLabel(it).contains(query, ignoreCase = true) }
    }
    // Строка над выбранной видна, чтобы было понятно, что список начинается выше.
    val listState = remember(query) {
        LazyListState(
            firstVisibleItemIndex = if (query.isEmpty()) {
                (items.indexOf(selectedItem) - 1).coerceAtLeast(0)
            } else {
                0
            },
        )
    }

    AppDialog(
        onDismissRequest = onDismissRequest,
        // Окно само отступает от клавиатуры, иначе она закрывает конец списка.
        properties = DialogProperties(
            usePlatformDefaultWidth = false,
            decorFitsSystemWindows = false,
        ),
    ) {
        AppElevatedCard(
            modifier = modifier
                .safeDrawingPadding()
                .padding(PlatformPaddings.content)
                // Высота не зависит от числа найденных строк: поле поиска стоит на месте.
                .fillMaxHeight(),
        ) {
            AppOutlinedTextField(
                state = searchState,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(PlatformPaddings.default),
                placeholder = { TextFieldPlaceholder(placeholder = "Поиск") },
                leadingIcon = {
                    AppIcon(
                        imageVector = PlatformIcons.OutlinedSearch,
                        contentDescription = null,
                    )
                },
                lineLimits = TextFieldLineLimits.SingleLine,
            )
            AppLazyColumn(
                state = listState,
                contentPadding = PaddingValues(0.dp),
                verticalArrangement = Arrangement.Top,
            ) {
                if (allowEmptySelection && query.isEmpty()) {
                    item(key = "empty_item") {
                        DropdownMenuRow(
                            text = emptyLabel,
                            isSelected = selectedItem == null,
                            isLast = false,
                            onClick = { onSelectItem(null) },
                        )
                    }
                }
                itemsIndexed(
                    items = foundItems,
                    key = { index, item -> key?.invoke(item) ?: index },
                ) { index, item ->
                    DropdownMenuRow(
                        text = itemLabel(item),
                        isSelected = item == selectedItem,
                        isLast = index == foundItems.lastIndex,
                        onClick = { onSelectItem(item) },
                        image = itemImage(item),
                    )
                }
                if (foundItems.isEmpty()) {
                    item(key = "not_found") {
                        AppText(
                            text = "Ничего не найдено",
                            modifier = Modifier.padding(PlatformPaddings.section),
                        )
                    }
                }
            }
        }
    }
}

@ScreenPreviews
@Composable
private fun LargeDropdownMenuDialogPreview() {
    LargeDropdownMenuDialog(
        items = List(12) { index -> "Item ${index + 1}" },
        selectedItem = "Item 2",
        itemLabel = { it },
        itemImage = { null },
        key = { it },
        onSelectItem = {},
        onDismissRequest = {},
        allowEmptySelection = true,
        emptyLabel = "Not selected",
    )
}
