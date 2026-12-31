package kz.rymbek.platform.common.core.design.foundation.theme.color

import android.content.Context
import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.material3.ColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import kz.rymbek.platform.common.core.design.foundation.theme.color.base.BaseColorScheme

/** Цвета обоев телефона. Читаем только нужную из двух палитр, каждая берёт десятки ресурсов. */
@RequiresApi(Build.VERSION_CODES.S)
internal class DynamicColorScheme(
    context: Context,
) : BaseColorScheme() {
    override val darkScheme: ColorScheme by lazy { dynamicDarkColorScheme(context) }
    override val lightScheme: ColorScheme by lazy { dynamicLightColorScheme(context) }
}
