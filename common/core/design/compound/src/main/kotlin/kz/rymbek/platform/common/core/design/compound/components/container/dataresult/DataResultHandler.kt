package kz.rymbek.platform.common.core.design.compound.components.container.dataresult

import androidx.compose.runtime.Composable
import kz.rymbek.platform.common.core.architecture.DataResult
import kz.rymbek.platform.common.core.design.foundation.components.container.AppColumn
import kz.rymbek.platform.common.core.design.foundation.components.text.AppText
import kz.rymbek.platform.common.core.design.foundation.preview.annotation.ComponentPreviews

@Composable
fun <T> DataResultHandler(
    result: DataResult<T>,
    loading: @Composable () -> Unit = {}, // Убрали T?, так как данных тут нет
    error: @Composable (exception: Throwable) -> Unit = {},
    empty: @Composable () -> Unit = {},
    initial: @Composable () -> Unit = {},
    success: @Composable (T) -> Unit = {}, // Теперь строго T
) {
    when (result) {
        is DataResult.Initial -> initial()

        is DataResult.Empty -> empty()

        is DataResult.Loading -> {
            // Если данные в Loading есть — вызываем success, если нет — loading
            result.data?.let { success(it) } ?: loading()
        }

        is DataResult.Error -> {
            // Если данные в Error есть — показываем их и вызываем ошибку (снекбар)
            result.data?.let {
                success(it)
                error(result.exception)
            } ?: error(result.exception)
        }

        is DataResult.Success -> success(result.data)
    }
}

@ComponentPreviews
@Composable
private fun DataResultHandlerPreview() {
    AppColumn {
        listOf<DataResult<String>>(
            DataResult.Initial,
            DataResult.Loading(),
            DataResult.Empty,
            DataResult.Error(exception = IllegalStateException()),
            DataResult.Success(data = "Success"),
        ).forEach { result ->
            DataResultHandler(
                result = result,
                loading = { AppText(text = "Loading") },
                error = { AppText(text = "Error") },
                empty = { AppText(text = "Empty") },
                initial = { AppText(text = "Initial") },
                success = { AppText(text = it) },
            )
        }
    }
}
