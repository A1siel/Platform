package kz.rymbek.platform.common.core.design.foundation.date

import android.icu.text.DateIntervalFormat
import android.icu.util.DateInterval
import kotlinx.datetime.LocalDate
import kotlinx.datetime.LocalDateTime
import kotlinx.datetime.TimeZone
import kotlinx.datetime.atTime
import kotlinx.datetime.toInstant
import kotlinx.datetime.toLocalDateTime
import kz.rymbek.platform.common.core.date.DateUtils
import java.util.Locale
import java.util.concurrent.ConcurrentHashMap
import kotlin.time.Instant
import android.icu.util.TimeZone as IcuTimeZone

/** Язык дат, пока все надписи русские. При локализации сюда придёт язык, выбранный в приложении. */
internal val DEFAULT_LOCALE: Locale = Locale.forLanguageTag("ru")

/**
 * Вид даты: какие части показать. Порядок, точки и слова для каждого языка подбирает Android.
 *
 * Проект добавляет свой вид одной строкой: `val MONTH = DateStyle("yMMMM")`, это
 * `декабрь 2026 г.` Буквы как в [DateIntervalFormat], но без часов и минут: время добавляет
 * [toDateTimeText].
 */
@JvmInline
value class DateStyle(internal val skeleton: String) {
    internal fun withTime() = DateStyle(skeleton + "HHmm")

    companion object {
        /** `24.12.2026` */
        val SHORT = DateStyle("yMMdd")

        /** `24 декабря 2026 г.` */
        val LONG = DateStyle("yMMMMd")
    }
}

/**
 * Тексты дат на языке [locale] в поясе [timeZone]. Если даты нет, это пустая строка.
 *
 * На экранах его вызывают [toDateText] и [toDateTimeText]. Напрямую он нужен там, где нет Compose,
 * например в уведомлении: `DateFormatter().dateTime(act.createdAt)`.
 *
 * До экрана дата идёт типом, а не текстом: [Instant] для момента, [LocalDate] для дня,
 * [LocalDateTime] только для времени, которое сервер прислал без пояса.
 */
class DateFormatter(
    private val locale: Locale = DEFAULT_LOCALE,
    private val timeZone: TimeZone = DateUtils.timeZone,
) {
    private val formats = ConcurrentHashMap<DateStyle, DateIntervalFormat>()

    /** `24.12.2026` */
    fun date(
        value: LocalDate?,
        style: DateStyle = DateStyle.SHORT,
    ): String = format(style, value?.atTime(0, 0))

    /** Период: `24.12.2026 – 28.12.2026`, а с [DateStyle.LONG] `24–28 декабря 2026 г.` */
    fun date(
        value: ClosedRange<LocalDate>?,
        style: DateStyle = DateStyle.SHORT,
    ): String = format(style, value?.start?.atTime(0, 0), value?.endInclusive?.atTime(0, 0))

    /** `24.12.2026, 16:18` */
    fun dateTime(
        value: Instant?,
        style: DateStyle = DateStyle.SHORT,
    ): String = dateTime(value?.toLocalDateTime(timeZone), style)

    /** Время, которое сервер прислал без пояса, показываем как есть. */
    fun dateTime(
        value: LocalDateTime?,
        style: DateStyle = DateStyle.SHORT,
    ): String = format(style.withTime(), value)

    /** Одна дата это период, у которого начало совпало с концом. Так её пишет и сам Android. */
    private fun format(
        style: DateStyle,
        start: LocalDateTime?,
        end: LocalDateTime? = start,
    ): String {
        if (start == null || end == null) return ""

        val format = formats.getOrPut(style) {
            DateIntervalFormat.getInstance(style.skeleton, locale)
                .also { it.timeZone = IcuTimeZone.GMT_ZONE }
        }

        return format.format(DateInterval(start.toIcuUtcMilliseconds(), end.toIcuUtcMilliseconds()))
    }
}

/**
 * ICU принимает миллисекунды, а пояс здесь уже учтён, поэтому время условно считаем временем UTC.
 * Настоящий момент так не получить.
 */
private fun LocalDateTime.toIcuUtcMilliseconds(): Long =
    toInstant(TimeZone.UTC).toEpochMilliseconds()
