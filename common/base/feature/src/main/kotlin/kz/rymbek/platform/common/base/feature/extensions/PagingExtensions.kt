package kz.rymbek.platform.common.base.feature.extensions

import androidx.paging.PagingData
import androidx.paging.map
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

fun <T : Any, R : Any> Flow<PagingData<T>>.mapPaging(
    transform: (T) -> R,
): Flow<PagingData<R>> = map { pagingData ->
    pagingData.map(transform)
}
