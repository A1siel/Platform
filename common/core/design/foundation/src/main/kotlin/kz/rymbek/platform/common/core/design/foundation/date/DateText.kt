package kz.rymbek.platform.common.core.design.foundation.date

import androidx.compose.runtime.Composable
import androidx.compose.runtime.ReadOnlyComposable
import kotlinx.datetime.LocalDate
import kotlinx.datetime.LocalDateTime
import kotlin.time.Instant

// Тексты дат для экранов. Работают как `stringResource`: язык берут из `AppTheme`, а в модели
// базы и во ViewModel их не вызвать. Если даты нет, получится пустая строка.

/** `24.12.2026` */
@Composable
@ReadOnlyComposable
fun LocalDate?.toDateText(style: DateStyle = DateStyle.SHORT): String =
    LocalAppDateFormatter.current.date(this, style)

/** Период: `(act.dateStart..act.dateEnd).toDateText()`, это `24.12.2026 – 28.12.2026`. */
@Composable
@ReadOnlyComposable
fun ClosedRange<LocalDate>?.toDateText(style: DateStyle = DateStyle.SHORT): String =
    LocalAppDateFormatter.current.date(this, style)

/** `24.12.2026, 16:18` */
@Composable
@ReadOnlyComposable
fun Instant?.toDateTimeText(style: DateStyle = DateStyle.SHORT): String =
    LocalAppDateFormatter.current.dateTime(this, style)

/** Время, которое сервер прислал без пояса, показываем как есть: `24.12.2026, 16:18`. */
@Composable
@ReadOnlyComposable
fun LocalDateTime?.toDateTimeText(style: DateStyle = DateStyle.SHORT): String =
    LocalAppDateFormatter.current.dateTime(this, style)
