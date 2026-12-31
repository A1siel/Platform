package kz.rymbek.platform.common.core.design.foundation.components.timepicker.base

import androidx.compose.material3.rememberTimePickerState
import androidx.compose.runtime.Composable
import kotlinx.datetime.LocalTime
import kz.rymbek.platform.common.core.date.DateUtils

@Composable
fun rememberTimePickerStateCustom(
    initialTime: LocalTime = DateUtils.localDateTime.time,
    is24Hour: Boolean = true,
) = rememberTimePickerState(
    initialHour = initialTime.hour,
    initialMinute = initialTime.minute,
    is24Hour = is24Hour,
)
