package kz.rymbek.platform.common.core.design.foundation.components.tabrow

import androidx.compose.foundation.pager.PagerState
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.PrimaryTabRow
import androidx.compose.material3.TabIndicatorScope
import androidx.compose.material3.TabRowDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.Dp

@Composable
fun AppPrimaryTabRow(
    selectedTabIndex: Int,
    modifier: Modifier = Modifier,
    containerColor: Color = TabRowDefaults.primaryContainerColor,
    contentColor: Color = TabRowDefaults.primaryContentColor,
    indicator: @Composable TabIndicatorScope.() -> Unit = {
        TabRowDefaults.PrimaryIndicator(
            modifier = Modifier.tabIndicatorOffset(selectedTabIndex, matchContentSize = true),
            width = Dp.Unspecified,
        )
    },
    divider: @Composable () -> Unit = @Composable { HorizontalDivider() },
    tabs: @Composable () -> Unit,
) {
    PrimaryTabRow(
        selectedTabIndex = selectedTabIndex,
        modifier = modifier,
        containerColor = containerColor,
        contentColor = contentColor,
        indicator = indicator,
        divider = divider,
        tabs = tabs,
    )
}

@Composable
fun <T> AppPrimaryTabsWithPager(
    tabItems: List<T>,
    tab: @Composable (item: T, selected: Boolean, onClick: () -> Unit) -> Unit,
    modifier: Modifier = Modifier,
    pagerState: PagerState = rememberPagerState { tabItems.size },
    pageContent: @Composable (page: Int) -> Unit,
) {
    AppTabsWithPager(
        pagerState = pagerState,
        modifier = modifier,
        tabRow = { selectedTabIndex, onTabClick ->
            AppPrimaryTabRow(
                selectedTabIndex = selectedTabIndex,
                tabs = {
                    tabItems.forEachIndexed { index, item ->
                        tab(item, selectedTabIndex == index) { onTabClick(index) }
                    }
                },
            )
        },
        pageContent = pageContent,
    )
}
