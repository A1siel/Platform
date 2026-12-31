package kz.rymbek.platform.common.core.design.foundation.components.timepicker.base

import androidx.compose.material3.TimePickerDialogDefaults
import androidx.compose.material3.TimePickerDisplayMode
import androidx.compose.material3.TimePickerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.window.DialogProperties
import kz.rymbek.platform.common.core.design.foundation.components.button.AppTextButton
import kz.rymbek.platform.common.core.design.foundation.components.button.base.ButtonContent
import kz.rymbek.platform.common.core.design.foundation.components.text.AppText
import kz.rymbek.platform.common.core.design.foundation.components.timepicker.AppTimeInput
import kz.rymbek.platform.common.core.design.foundation.components.timepicker.AppTimePicker
import kz.rymbek.platform.common.core.design.foundation.components.timepicker.AppTimePickerDialog

/** Кнопки «ОК» и «Отмена» и переключение между циферблатом и вводом цифрами. */
@Composable
internal fun BaseTimePickerDialog(
    state: TimePickerState,
    onConfirmClick: () -> Unit,
    onDismissRequest: () -> Unit,
    title: String,
    modifier: Modifier = Modifier,
    properties: DialogProperties = DialogProperties(usePlatformDefaultWidth = false),
    shape: Shape = TimePickerDialogDefaults.shape,
    containerColor: Color = TimePickerDialogDefaults.containerColor,
) {
    var isDialVisible by rememberSaveable { mutableStateOf(true) }

    AppTimePickerDialog(
        onDismissRequest = onDismissRequest,
        confirmButton = {
            AppTextButton(
                onClick = {
                    onConfirmClick()
                    onDismissRequest()
                },
            ) {
                ButtonContent(text = "ОК")
            }
        },
        title = { AppText(text = title) },
        modifier = modifier,
        properties = properties,
        modeToggleButton = {
            TimePickerDialogDefaults.DisplayModeToggle(
                onDisplayModeChange = { isDialVisible = !isDialVisible },
                displayMode = if (isDialVisible) {
                    TimePickerDisplayMode.Picker
                } else {
                    TimePickerDisplayMode.Input
                },
            )
        },
        dismissButton = {
            AppTextButton(
                onClick = onDismissRequest,
            ) {
                ButtonContent(text = "Отмена")
            }
        },
        shape = shape,
        containerColor = containerColor,
    ) {
        if (isDialVisible) {
            AppTimePicker(state = state)
        } else {
            AppTimeInput(state = state)
        }
    }
}
