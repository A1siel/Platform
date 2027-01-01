package kz.rymbek.platform.common.core.design.foundation.components.snackbar

import androidx.compose.material3.SnackbarData
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.WindowInsetsRulers
import androidx.compose.ui.layout.layout
import kotlin.math.roundToInt

/** Встаёт над открытой клавиатурой, сам экран при этом не сдвигается. */
@Composable
fun AppSnackbarHost(
    hostState: SnackbarHostState,
    modifier: Modifier = Modifier,
    snackbar: @Composable (SnackbarData) -> Unit = { AppSnackbar(it) },
) {
    SnackbarHost(
        hostState = hostState,
        modifier = modifier.aboveKeyboard(),
        snackbar = snackbar,
    )
}

/**
 * Поднимает ровно на столько, на сколько закрывает клавиатура. С `imePadding()` вышло бы выше:
 * `Scaffold` уже отступил от круглой кнопки и нижней панели.
 */
private fun Modifier.aboveKeyboard() = layout { measurable, constraints ->
    val placeable = measurable.measure(constraints)
    layout(
        width = placeable.width,
        height = placeable.height,
    ) {
        val bottom = placeable.height.toFloat()
        val keyboardTop = WindowInsetsRulers.Ime.current.bottom.current(bottom)
        placeable.place(
            x = 0,
            y = minOf(keyboardTop - bottom, 0f).roundToInt(),
        )
    }
}
