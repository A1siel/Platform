package kz.rymbek.platform.common.core.design.foundation.components.tabrow

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.pager.PagerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import kotlinx.coroutines.launch
import kz.rymbek.platform.common.core.design.foundation.components.container.AppColumn
import kz.rymbek.platform.common.core.design.foundation.components.pager.AppHorizontalPager

@Composable
fun AppTabsWithPager(
    pagerState: PagerState,
    tabRow: @Composable (selectedTabIndex: Int, onTabClick: (index: Int) -> Unit) -> Unit,
    modifier: Modifier = Modifier,
    pageContent: @Composable (page: Int) -> Unit,
) {
    val coroutineScope = rememberCoroutineScope()

    val pageCount = pagerState.pageCount

    if (pageCount == 0) return

    AppColumn(
        modifier = modifier.fillMaxSize(),
        content = {
            tabRow(
                pagerState.currentPage.coerceIn(
                    minimumValue = 0,
                    maximumValue = pageCount - 1,
                )
            ) { index ->
                coroutineScope.launch {
                    if (index in 0 until pagerState.pageCount) {
                        pagerState.animateScrollToPage(index)
                    }
                }
            }

            AppHorizontalPager(
                state = pagerState,
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f),
                pageContent = { page -> pageContent(page) },
            )
        },
    )
}
