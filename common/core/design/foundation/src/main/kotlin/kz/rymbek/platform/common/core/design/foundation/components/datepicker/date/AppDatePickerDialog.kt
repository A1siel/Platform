package kz.rymbek.platform.common.core.design.foundation.components.datepicker.date

import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.material3.DatePickerColors
import androidx.compose.material3.DatePickerDefaults
import androidx.compose.material3.DatePickerDialog
import androidx.compose.material3.getSelectedDate
import androidx.compose.material3.rememberDatePickerState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.window.DialogProperties
import kotlinx.datetime.LocalDate
import kotlinx.datetime.toJavaLocalDate
import kotlinx.datetime.toKotlinLocalDate
import kz.rymbek.platform.common.core.design.foundation.components.datepicker.base.BaseDatePickerDialog
import kz.rymbek.platform.common.core.design.foundation.components.datepicker.base.SelectableDateRange
import kz.rymbek.platform.common.core.design.foundation.components.datepicker.base.defaultSelectableDates
import kz.rymbek.platform.common.core.design.foundation.preview.annotation.ScreenPreviews

@Composable
fun AppDatePickerDialog(
    onDismissRequest: () -> Unit,
    confirmButton: @Composable () -> Unit,
    modifier: Modifier = Modifier,
    dismissButton: @Composable (() -> Unit)? = null,
    shape: Shape = DatePickerDefaults.shape,
    tonalElevation: Dp = DatePickerDefaults.TonalElevation,
    colors: DatePickerColors = DatePickerDefaults.colors(),
    properties: DialogProperties = DialogProperties(usePlatformDefaultWidth = false),
    content: @Composable ColumnScope.() -> Unit,
) {
    DatePickerDialog(
        onDismissRequest = onDismissRequest,
        confirmButton = confirmButton,
        modifier = modifier,
        dismissButton = dismissButton,
        shape = shape,
        tonalElevation = tonalElevation,
        colors = colors,
        properties = properties,
        content = content,
    )
}

/**
 * Календарь на [LocalDate], открытый на [selectedDate]. Если даты нет или выбрать её уже нельзя,
 * открыт текущий месяц, и «ОК» без выбора ничего не меняет.
 *
 * Выбрать можно дни из [selectableDates], остальные серые.
 */
@Composable
fun AppDatePickerDialog(
    selectedDate: LocalDate?,
    onDateSelected: (LocalDate) -> Unit,
    onDismissRequest: () -> Unit,
    modifier: Modifier = Modifier,
    selectableDates: ClosedRange<LocalDate> = defaultSelectableDates(),
    shape: Shape = DatePickerDefaults.shape,
    tonalElevation: Dp = DatePickerDefaults.TonalElevation,
    colors: DatePickerColors = DatePickerDefaults.colors(),
    properties: DialogProperties = DialogProperties(usePlatformDefaultWidth = false),
) {
    val datePickerState = rememberDatePickerState(
        initialSelectedDate = selectedDate?.takeIf { it in selectableDates }?.toJavaLocalDate(),
        yearRange = selectableDates.start.year..selectableDates.endInclusive.year,
        selectableDates = SelectableDateRange(selectableDates),
    )

    BaseDatePickerDialog(
        onDismissRequest = onDismissRequest,
        onConfirmClick = {
            datePickerState.getSelectedDate()?.let { onDateSelected(it.toKotlinLocalDate()) }
        },
        modifier = modifier,
        shape = shape,
        tonalElevation = tonalElevation,
        colors = colors,
        properties = properties,
    ) {
        AppDatePicker(state = datePickerState)
    }
}

@ScreenPreviews
@Composable
private fun AppDatePickerDialogPreview() {
    AppDatePickerDialog(
        selectedDate = LocalDate(2026, 1, 15),
        onDateSelected = {},
        onDismissRequest = {},
        selectableDates = LocalDate(2026, 1, 1)..LocalDate(2026, 12, 31),
    )
}
