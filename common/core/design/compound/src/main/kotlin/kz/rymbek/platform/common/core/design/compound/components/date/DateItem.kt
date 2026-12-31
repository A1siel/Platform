package kz.rymbek.platform.common.core.design.compound.components.date

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import kotlinx.datetime.LocalDate
import kz.rymbek.platform.common.core.design.foundation.components.datepicker.date.AppDatePickerDialog
import kz.rymbek.platform.common.core.design.foundation.components.icon.AppIcon
import kz.rymbek.platform.common.core.design.foundation.components.listitem.AppListItem
import kz.rymbek.platform.common.core.design.foundation.components.listitem.base.ListItemContent
import kz.rymbek.platform.common.core.design.foundation.icons.PlatformIcons

/** Строка с датой, нажатие открывает календарь. [text] готовит экран: день, срок или день со временем. */
@Composable
fun DateItem(
    text: String,
    selectedDate: LocalDate?,
    onDateSelected: (LocalDate) -> Unit,
    modifier: Modifier = Modifier,
) {
    var isDatePickerVisible by rememberSaveable { mutableStateOf(false) }

    AppListItem(
        onClick = { isDatePickerVisible = true },
        modifier = modifier,
        leadingContent = {
            AppIcon(
                imageVector = PlatformIcons.OutlinedCalendarMonth,
                contentDescription = null,
            )
        },
    ) {
        ListItemContent(text = text)
    }

    if (isDatePickerVisible) {
        AppDatePickerDialog(
            selectedDate = selectedDate,
            onDateSelected = onDateSelected,
            onDismissRequest = { isDatePickerVisible = false },
        )
    }
}
