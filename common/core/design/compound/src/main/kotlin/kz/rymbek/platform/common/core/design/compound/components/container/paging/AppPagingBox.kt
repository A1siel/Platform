package kz.rymbek.platform.common.core.design.compound.components.container.paging

import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyListScope
import androidx.compose.foundation.lazy.grid.GridItemSpan
import androidx.compose.foundation.lazy.grid.LazyGridItemSpanScope
import androidx.compose.foundation.lazy.grid.LazyGridScope
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.paging.LoadState
import androidx.paging.LoadStates
import androidx.paging.PagingData
import androidx.paging.compose.LazyPagingItems
import androidx.paging.compose.collectAsLazyPagingItems
import kotlinx.coroutines.flow.MutableStateFlow
import kz.rymbek.platform.common.core.design.foundation.components.button.AppTextButton
import kz.rymbek.platform.common.core.design.foundation.components.button.base.ButtonContent
import kz.rymbek.platform.common.core.design.foundation.components.container.AppBox
import kz.rymbek.platform.common.core.design.foundation.components.container.AppColumn
import kz.rymbek.platform.common.core.design.foundation.components.container.AppRow
import kz.rymbek.platform.common.core.design.foundation.components.list.lazy.column.AppLazyColumn
import kz.rymbek.platform.common.core.design.foundation.components.list.lazy.pagingItems
import kz.rymbek.platform.common.core.design.foundation.components.listitem.AppListItem
import kz.rymbek.platform.common.core.design.foundation.components.listitem.base.ListItemContent
import kz.rymbek.platform.common.core.design.foundation.components.progressindicator.AppCircularProgressIndicator
import kz.rymbek.platform.common.core.design.foundation.components.pullrefresh.AppPullToRefreshBox
import kz.rymbek.platform.common.core.design.foundation.components.snackbar.AppSnackbarState
import kz.rymbek.platform.common.core.design.foundation.components.snackbar.rememberAppSnackbarState
import kz.rymbek.platform.common.core.design.foundation.components.text.AppText
import kz.rymbek.platform.common.core.design.foundation.constants.PlatformIconSize
import kz.rymbek.platform.common.core.design.foundation.constants.PlatformPaddings
import kz.rymbek.platform.common.core.design.foundation.preview.annotation.ComponentPreviews
import kz.rymbek.platform.common.core.design.foundation.preview.annotation.ScreenPreviews

@Composable
fun <T : Any> AppPagingBox(
    items: LazyPagingItems<T>,
    modifier: Modifier = Modifier,
    appSnackbarState: AppSnackbarState,
    emptyContent: @Composable () -> Unit = { ScreenEmptyContent() },
    loadingContent: @Composable () -> Unit = { InitialLoadingContent() },
    content: @Composable () -> Unit,
) {
    val state = items.toPagingUiState()
    SideEffect(state.refreshError) {
        val error = state.refreshError ?: return@SideEffect
        if (state.hasContent) {
            appSnackbarState.showSnackbar(
                message = "Ошибка: ${error.localizedMessage}",
                actionLabel = "Повторить",
                onActionClick = { items.retry() },
            )
        }
    }

    AppPullToRefreshBox(
        isRefreshing = state.isRefreshing,
        onRefresh = { items.refresh() },
        modifier = modifier.fillMaxSize(),
    ) {
        when {
            state.isInitialLoading -> {
                loadingContent()
            }

            state.isEmptyWithError -> {
                PullableBox {
                    ErrorContentColumn(
                        text = "Ошибка загрузки.\nПотяните вниз или нажмите «Повторить»",
                        onClick = { items.retry() },
                    )
                }
            }

            state.isEmpty -> {
                PullableBox {
                    emptyContent()
                }
            }

            else -> {
                content()
            }
        }
    }
}

/** Прокрутка нужна жесту обновления: неподвижное содержимое вниз не потянуть. */
@Composable
internal fun PullableBox(content: @Composable () -> Unit) {
    AppBox(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState()),
        contentAlignment = Alignment.Center,
    ) {
        content()
    }
}

fun LazyListScope.pagingAppendItem(
    state: PagingUiState,
    onRetry: () -> Unit,
) {
    when {
        state.isAppendLoading -> item(key = "paging_append_loading") {
            AppendLoadingContent()
        }

        state.appendError != null -> item(key = "paging_append_error") {
            ErrorContentRow(onClick = onRetry)
        }
    }
}

fun LazyGridScope.pagingAppendItem(
    state: PagingUiState,
    onRetry: () -> Unit,
    span: (LazyGridItemSpanScope.() -> GridItemSpan)? = { GridItemSpan(maxLineSpan) },
) {
    when {
        state.isAppendLoading -> item(
            key = "paging_append_loading",
            span = span,
        ) {
            AppendLoadingContent()
        }

        state.appendError != null -> item(
            key = "paging_append_error",
            span = span,
        ) {
            ErrorContentRow(onClick = onRetry)
        }
    }
}

@Composable
private fun AppendLoadingContent() {
    AppBox(
        modifier = Modifier
            .fillMaxWidth()
            .padding(PlatformPaddings.default),
        contentAlignment = Alignment.Center,
    ) {
        AppCircularProgressIndicator(
            modifier = Modifier.size(PlatformIconSize.lg),
        )
    }
}

@Composable
fun ScreenEmptyContent(
    text: String = "Данных нет",
) {
    AppBox(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center,
    ) {
        AppText(
            text = text,
            style = MaterialTheme.typography.titleMedium,
        )
    }
}

@Composable
fun InitialLoadingContent(
    content: @Composable (BoxScope.() -> Unit) = {
        AppCircularProgressIndicator()
    },
) {
    AppBox(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center,
        content = content,
    )
}

@Composable
fun ErrorContentRow(
    onClick: () -> Unit,
) {
    AppRow {
        AppText(
            text = "Ошибка загрузки",
            modifier = Modifier.weight(1f),
            color = MaterialTheme.colorScheme.outline,
            textAlign = TextAlign.Center,
        )

        AppTextButton(onClick = onClick) {
            ButtonContent(text = "Повторить")
        }
    }
}

@Composable
fun ErrorContentColumn(
    text: String = "Ошибка загрузки",
    onClick: () -> Unit,
) {
    AppColumn(horizontalAlignment = Alignment.CenterHorizontally) {
        AppText(
            text = text,
            color = MaterialTheme.colorScheme.outline,
        )

        AppTextButton(onClick = onClick) {
            ButtonContent(text = "Повторить попытку")
        }
    }
}

@ScreenPreviews
@Composable
private fun AppPagingBoxPreview() {
    val pages = remember {
        MutableStateFlow(
            PagingData.from(
                data = List(3) { "Item ${it + 1}" },
                sourceLoadStates = LoadStates(
                    refresh = LoadState.NotLoading(endOfPaginationReached = false),
                    prepend = LoadState.NotLoading(endOfPaginationReached = true),
                    append = LoadState.Error(IllegalStateException()),
                ),
            ),
        )
    }
    val items = pages.collectAsLazyPagingItems()

    AppPagingBox(
        items = items,
        appSnackbarState = rememberAppSnackbarState(),
    ) {
        AppLazyColumn {
            pagingItems(
                items = items,
                key = { it },
            ) { _, item ->
                AppListItem {
                    ListItemContent(text = item)
                }
            }

            pagingAppendItem(
                state = items.toPagingUiState(),
                onRetry = {},
            )
        }
    }
}

@ScreenPreviews
@Composable
private fun ScreenEmptyContentPreview() {
    ScreenEmptyContent()
}

@ScreenPreviews
@Composable
private fun InitialLoadingContentPreview() {
    InitialLoadingContent()
}

@ComponentPreviews
@Composable
private fun ErrorContentRowPreview() {
    ErrorContentRow(onClick = {})
}

@ComponentPreviews
@Composable
private fun ErrorContentColumnPreview() {
    ErrorContentColumn(onClick = {})
}
