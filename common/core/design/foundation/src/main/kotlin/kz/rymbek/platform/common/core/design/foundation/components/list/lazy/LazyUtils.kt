package kz.rymbek.platform.common.core.design.foundation.components.list.lazy

import androidx.compose.foundation.lazy.LazyItemScope
import androidx.compose.foundation.lazy.LazyListScope
import androidx.compose.foundation.lazy.grid.GridItemSpan
import androidx.compose.foundation.lazy.grid.LazyGridItemScope
import androidx.compose.foundation.lazy.grid.LazyGridItemSpanScope
import androidx.compose.foundation.lazy.grid.LazyGridScope
import androidx.compose.runtime.Composable
import androidx.paging.compose.LazyPagingItems
import androidx.paging.compose.itemContentType
import androidx.paging.compose.itemKey

fun <T : Any> LazyListScope.pagingItems(
    items: LazyPagingItems<T>,
    key: (item: T) -> Any,
    contentType: ((item: T) -> Any?)? = null,
    itemContent: @Composable LazyItemScope.(index: Int, item: T) -> Unit,
) {
    items(
        count = items.itemCount,
        key = items.itemKey(key),
        contentType = items.itemContentType(contentType),
    ) { index ->
        val item = items[index] ?: return@items
        itemContent(index, item)
    }
}


fun <T : Any> LazyGridScope.pagingItems(
    items: LazyPagingItems<T>,
    key: (item: T) -> Any,
    span: (LazyGridItemSpanScope.(index: Int) -> GridItemSpan)? = null,
    contentType: ((item: T) -> Any?)? = null,
    itemContent: @Composable LazyGridItemScope.(index: Int, item: T) -> Unit,
) {
    items(
        count = items.itemCount,
        key = items.itemKey(key),
        span = span,
        contentType = items.itemContentType(contentType),
    ) { index ->
        val item = items[index] ?: return@items
        itemContent(index, item)
    }
}
