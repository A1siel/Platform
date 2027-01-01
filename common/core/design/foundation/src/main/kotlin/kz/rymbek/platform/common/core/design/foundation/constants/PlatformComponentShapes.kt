package kz.rymbek.platform.common.core.design.foundation.constants

import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.ReadOnlyComposable
import androidx.compose.ui.graphics.Shape

/**
 * Углы компонентов, которые у нас отличаются от Material. Шкала лежит в [MaterialTheme.shapes],
 * здесь только выбор шага для компонента. Остальные обёртки берут форму из `XDefaults`.
 */
object PlatformComponentShapes {
    val button: Shape // 8dp
        @Composable
        @ReadOnlyComposable
        get() = MaterialTheme.shapes.small

    val iconButton: Shape // 8dp
        @Composable
        @ReadOnlyComposable
        get() = MaterialTheme.shapes.small

    val card: Shape // 4dp
        @Composable
        @ReadOnlyComposable
        get() = MaterialTheme.shapes.extraSmall
}
