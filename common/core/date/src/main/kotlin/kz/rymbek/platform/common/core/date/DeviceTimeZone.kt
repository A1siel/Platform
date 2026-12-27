package kz.rymbek.platform.common.core.date

import kotlinx.datetime.TimeZone
import kotlinx.datetime.TimeZoneContext
import kotlinx.datetime.zoneinfo.Bundled
import java.util.concurrent.ConcurrentHashMap

private val timeZones = ConcurrentHashMap<String, TimeZone>()

/**
 * Пояс из настроек устройства, но по свежим правилам из `kotlinx-datetime-zoneinfo`.
 *
 * Правила самого устройства стареют вместе с Android: на старых планшетах в Алматы до сих пор
 * UTC+6, хотя с 1 марта 2024 года там UTC+5. Правила читаются из файла, поэтому пояс запоминаем.
 */
internal fun deviceTimeZone(): TimeZone {
    val id = TimeZoneContext.System.currentTimeZoneId()
    return timeZones.getOrPut(id) {
        TimeZoneContext.Bundled.getOrNull(id) ?: TimeZoneContext.System.currentTimeZone()
    }
}
