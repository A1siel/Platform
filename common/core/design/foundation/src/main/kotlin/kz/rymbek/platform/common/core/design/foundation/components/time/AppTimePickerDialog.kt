package kz.rymbek.platform.common.core.design.foundation.components.time

import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.material3.TimePickerDialog
import androidx.compose.material3.TimePickerDialogDefaults
import androidx.compose.material3.TimePickerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.MutableState
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.window.DialogProperties
import kotlinx.datetime.LocalTime
import kz.rymbek.platform.common.core.date.DateUtils
import kz.rymbek.platform.common.core.design.foundation.components.time.base.BaseTimePickerDialog
import kz.rymbek.platform.common.core.design.foundation.components.time.base.rememberTimePickerStateCustom

@Composable
fun AppTimePickerDialog(
    onDismissRequest: () -> Unit,
    confirmButton: @Composable () -> Unit,
    title: @Composable () -> Unit,
    modifier: Modifier = Modifier,
    properties: DialogProperties = DialogProperties(usePlatformDefaultWidth = false),
    modeToggleButton: @Composable (() -> Unit)? = null,
    dismissButton: @Composable (() -> Unit)? = null,
    shape: Shape = TimePickerDialogDefaults.shape,
    containerColor: Color = TimePickerDialogDefaults.containerColor,
    content: @Composable ColumnScope.() -> Unit,
) {
    TimePickerDialog(
        onDismissRequest = onDismissRequest,
        confirmButton = confirmButton,
        title = title,
        modifier = modifier,
        properties = properties,
        modeToggleButton = modeToggleButton,
        dismissButton = dismissButton,
        shape = shape,
        containerColor = containerColor,
        content = content,
    )
}

/** Часы на [LocalTime], открытые на [selectedTime]. Если времени нет, открыто текущее. */
@Composable
fun AppTimePickerDialog(
    selectedTime: LocalTime?,
    onTimeSelected: (LocalTime) -> Unit,
    onDismissRequest: () -> Unit,
    modifier: Modifier = Modifier,
    title: String = "Выберите время",
    is24Hour: Boolean = true,
    properties: DialogProperties = DialogProperties(usePlatformDefaultWidth = false),
    shape: Shape = TimePickerDialogDefaults.shape,
    containerColor: Color = TimePickerDialogDefaults.containerColor,
) {
    val state = rememberTimePickerStateCustom(
        initialTime = selectedTime ?: DateUtils.localDateTime.time,
        is24Hour = is24Hour,
    )

    BaseTimePickerDialog(
        state = state,
        onConfirmClick = { onTimeSelected(LocalTime(state.hour, state.minute)) },
        onDismissRequest = onDismissRequest,
        title = title,
        modifier = modifier,
        properties = properties,
        shape = shape,
        containerColor = containerColor,
    )
}

@Composable
fun AppTimePickerDialog(
    state: TimePickerState,
    isVisible: MutableState<Boolean>,
    onConfirm: () -> Unit,
    modifier: Modifier = Modifier,
    title: String = "Выберите время",
    properties: DialogProperties = DialogProperties(usePlatformDefaultWidth = false),
    shape: Shape = TimePickerDialogDefaults.shape,
    containerColor: Color = TimePickerDialogDefaults.containerColor,
) {
    BaseTimePickerDialog(
        state = state,
        onConfirmClick = onConfirm,
        onDismissRequest = { isVisible.value = false },
        title = title,
        modifier = modifier,
        properties = properties,
        shape = shape,
        containerColor = containerColor,
    )
}
