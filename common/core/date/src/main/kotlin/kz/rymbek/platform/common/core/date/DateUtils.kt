package kz.rymbek.platform.common.core.date

import kotlinx.datetime.LocalDate
import kotlinx.datetime.LocalDateTime
import kotlinx.datetime.TimeZone
import kotlinx.datetime.TimeZoneContext
import kotlinx.datetime.toLocalDateTime
import kotlinx.datetime.zoneinfo.Bundled
import kotlin.time.Clock
import kotlin.time.Instant

/**
 * Текущее время и часовой пояс приложения.
 *
 * Тексты дат для экранов делают `toDateText` и `toDateTimeText` из `core:design:foundation`.
 */
object DateUtils {
    @Volatile
    private var projectTimeZone: TimeZone? = null

    /**
     * Пояс всех дат приложения: пояс устройства, если проект не задал свой через [setTimeZone].
     * Другие классы берут пояс только отсюда.
     */
    val timeZone: TimeZone
        get() = projectTimeZone ?: deviceTimeZone()

    /**
     * Один пояс для всего приложения, какой бы ни стоял на устройстве. Проект задаёт его один раз в
     * `Application.onCreate`: `DateUtils.setTimeZone("Asia/Almaty")`. Открытый экран более позднюю
     * смену не заметит. С `null` действует пояс устройства.
     *
     * @throws kotlinx.datetime.IllegalTimeZoneException если пояса [id] нет.
     */
    fun setTimeZone(id: String?) {
        projectTimeZone = id?.let { TimeZoneContext.Bundled.get(it) }
    }

    val instant: Instant
        get() = Clock.System.now()

    val localDateTime: LocalDateTime
        get() = instant.toLocalDateTime(timeZone)

    val localDate: LocalDate
        get() = localDateTime.date
}
