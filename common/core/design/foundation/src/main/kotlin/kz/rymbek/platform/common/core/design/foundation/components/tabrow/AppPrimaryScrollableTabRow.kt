package kz.rymbek.platform.common.core.design.foundation.components.tabrow

import androidx.compose.foundation.ScrollState
import androidx.compose.foundation.pager.PagerState
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.PrimaryScrollableTabRow
import androidx.compose.material3.TabIndicatorScope
import androidx.compose.material3.TabRowDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.Dp

@Composable
fun AppPrimaryScrollableTabRow(
    selectedTabIndex: Int,
    modifier: Modifier = Modifier,
    scrollState: ScrollState = rememberScrollState(),
    containerColor: Color = TabRowDefaults.primaryContainerColor,
    contentColor: Color = TabRowDefaults.primaryContentColor,
    edgePadding: Dp = TabRowDefaults.ScrollableTabRowEdgeStartPadding,
    indicator: @Composable TabIndicatorScope.() -> Unit =
        @Composable {
            TabRowDefaults.PrimaryIndicator(
                Modifier.tabIndicatorOffset(selectedTabIndex, matchContentSize = true),
                width = Dp.Unspecified,
            )
        },
    divider: @Composable () -> Unit = @Composable { HorizontalDivider() },
    minTabWidth: Dp = TabRowDefaults.ScrollableTabRowMinTabWidth,
    tabs: @Composable () -> Unit,
) {
    PrimaryScrollableTabRow(
        selectedTabIndex = selectedTabIndex,
        modifier = modifier,
        scrollState = scrollState,
        containerColor = containerColor,
        contentColor = contentColor,
        edgePadding = edgePadding,
        indicator = indicator,
        divider = divider,
        minTabWidth = minTabWidth,
        tabs = tabs,
    )
}

@Composable
fun <T> AppPrimaryScrollableTabsWithPager(
    tabItems: List<T>,
    tabTitle: (T) -> String,
    modifier: Modifier = Modifier,
    pagerState: PagerState = rememberPagerState {
        tabItems.size
    },
    scrollState: ScrollState = rememberScrollState(),
    pageContent: @Composable (page: Int) -> Unit,
) {
    AppTabsWithPager(
        pagerState = pagerState,
        modifier = modifier,
        tabRow = { selectedTabIndex, onTabClick ->
            AppPrimaryScrollableTabRow(
                selectedTabIndex = selectedTabIndex,
                scrollState = scrollState,
                tabs = {
                    tabItems.forEachIndexed { index, item ->
                        AppTab(
                            selected = selectedTabIndex == index,
                            onClick = { onTabClick(index) },
                            title = tabTitle(item),
                        )
                    }
                },
            )
        },
        pageContent = pageContent,
    )
}
