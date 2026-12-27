package kz.rymbek.platform.common.core.design.foundation.components.datepicker.base

import androidx.compose.material3.SelectableDates
import kotlinx.datetime.LocalDate
import kotlinx.datetime.Month
import kotlinx.datetime.TimeZone
import kotlinx.datetime.toLocalDateTime
import kz.rymbek.platform.common.core.date.DateUtils
import kotlin.time.Instant

/** С сегодняшнего дня до конца следующего года. */
internal fun defaultSelectableDates(): ClosedRange<LocalDate> {
    val today = DateUtils.localDate

    return today..LocalDate(today.year + 1, Month.DECEMBER, 31)
}

/**
 * Можно ли нажать день. Календарь спрашивает про полночь по UTC, поэтому пояс планшета не нужен.
 * `data`, чтобы равный диапазон не перерисовывал календарь.
 */
internal data class SelectableDateRange(
    private val dates: ClosedRange<LocalDate>,
) : SelectableDates {
    override fun isSelectableDate(utcTimeMillis: Long): Boolean =
        Instant.fromEpochMilliseconds(utcTimeMillis).toLocalDateTime(TimeZone.UTC).date in dates
}
