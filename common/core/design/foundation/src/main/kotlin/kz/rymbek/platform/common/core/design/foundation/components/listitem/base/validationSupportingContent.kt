package kz.rymbek.platform.common.core.design.foundation.components.listitem.base

import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable

/** Ошибка под строкой списка. Для поля ввода есть `validationSupportingText`. */
@Composable
fun validationSupportingContent(error: String?): (@Composable () -> Unit)? = error?.let {
    {
        ListItemSupportingContent(
            text = it,
            color = MaterialTheme.colorScheme.error,
        )
    }
}
