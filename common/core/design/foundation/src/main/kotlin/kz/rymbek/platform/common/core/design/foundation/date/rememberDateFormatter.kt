package kz.rymbek.platform.common.core.design.foundation.date

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.content.IntentFilter
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.platform.LocalContext
import kotlinx.datetime.TimeZone
import kz.rymbek.platform.common.core.date.DateUtils
import java.util.Locale

/**
 * Форматтер на языке приложения. Его раздаёт `AppTheme`, а значение по умолчанию нужно превью без
 * темы. На экране напрямую нужен только для лямбды без `@Composable`, например `itemLabel` в списке.
 */
val LocalAppDateFormatter = staticCompositionLocalOf { DateFormatter() }

/** Сменили язык или пояс: форматтер новый, и все даты на открытом экране обновляются. */
@Composable
internal fun rememberDateFormatter(locale: Locale): DateFormatter {
    val timeZone = rememberTimeZone()

    return remember(locale, timeZone) { DateFormatter(locale, timeZone) }
}

@Composable
private fun rememberTimeZone(): TimeZone {
    val context = LocalContext.current
    var timeZone by remember { mutableStateOf(DateUtils.timeZone) }

    DisposableEffect(context) {
        val receiver = object : BroadcastReceiver() {
            override fun onReceive(
                context: Context,
                intent: Intent,
            ) {
                timeZone = DateUtils.timeZone
            }
        }
        context.registerReceiver(receiver, IntentFilter(Intent.ACTION_TIMEZONE_CHANGED))

        onDispose { context.unregisterReceiver(receiver) }
    }

    return timeZone
}
