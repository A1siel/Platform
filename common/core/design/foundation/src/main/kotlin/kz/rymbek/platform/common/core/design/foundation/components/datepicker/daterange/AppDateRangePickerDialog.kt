package kz.rymbek.platform.common.core.design.foundation.components.datepicker.daterange

import androidx.compose.material3.DatePickerColors
import androidx.compose.material3.DatePickerDefaults
import androidx.compose.material3.getSelectedEndDate
import androidx.compose.material3.getSelectedStartDate
import androidx.compose.material3.rememberDateRangePickerState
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

/**
 * Календарь периода на [LocalDate], открытый на [selectedDateRange]. Если периода нет или выбрать
 * его уже нельзя, открыт текущий месяц, и «ОК» без выбора ничего не меняет.
 *
 * Выбрать можно дни из [selectableDates], остальные серые. Если выбран только первый день, это
 * период в один день.
 */
@Composable
fun AppDateRangePickerDialog(
    selectedDateRange: ClosedRange<LocalDate>?,
    onDateRangeSelected: (ClosedRange<LocalDate>) -> Unit,
    onDismissRequest: () -> Unit,
    modifier: Modifier = Modifier,
    selectableDates: ClosedRange<LocalDate> = defaultSelectableDates(),
    shape: Shape = DatePickerDefaults.shape,
    tonalElevation: Dp = DatePickerDefaults.TonalElevation,
    colors: DatePickerColors = DatePickerDefaults.colors(),
    properties: DialogProperties = DialogProperties(usePlatformDefaultWidth = false),
) {
    val initialDateRange = selectedDateRange?.takeIf {
        !it.isEmpty() && it.start in selectableDates && it.endInclusive in selectableDates
    }
    val dateRangePickerState = rememberDateRangePickerState(
        initialSelectedStartDate = initialDateRange?.start?.toJavaLocalDate(),
        initialSelectedEndDate = initialDateRange?.endInclusive?.toJavaLocalDate(),
        yearRange = selectableDates.start.year..selectableDates.endInclusive.year,
        selectableDates = SelectableDateRange(selectableDates),
    )

    BaseDatePickerDialog(
        onDismissRequest = onDismissRequest,
        onConfirmClick = {
            dateRangePickerState.getSelectedStartDate()?.let { start ->
                val end = dateRangePickerState.getSelectedEndDate() ?: start

                onDateRangeSelected(start.toKotlinLocalDate()..end.toKotlinLocalDate())
            }
        },
        modifier = modifier,
        shape = shape,
        tonalElevation = tonalElevation,
        colors = colors,
        properties = properties,
    ) {
        AppDateRangePicker(state = dateRangePickerState)
    }
}

@ScreenPreviews
@Composable
private fun AppDateRangePickerDialogPreview() {
    AppDateRangePickerDialog(
        selectedDateRange = LocalDate(2026, 1, 12)..LocalDate(2026, 1, 15),
        onDateRangeSelected = {},
        onDismissRequest = {},
        selectableDates = LocalDate(2026, 1, 1)..LocalDate(2026, 12, 31),
    )
}
