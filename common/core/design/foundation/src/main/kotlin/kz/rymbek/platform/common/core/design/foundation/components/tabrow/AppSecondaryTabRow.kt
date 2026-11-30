package kz.rymbek.platform.common.core.design.foundation.components.tabrow

import androidx.compose.foundation.pager.PagerState
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.SecondaryTabRow
import androidx.compose.material3.TabIndicatorScope
import androidx.compose.material3.TabRowDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color

@Composable
fun AppSecondaryTabRow(
    selectedTabIndex: Int,
    modifier: Modifier = Modifier,
    containerColor: Color = TabRowDefaults.secondaryContainerColor,
    contentColor: Color = TabRowDefaults.secondaryContentColor,
    indicator: @Composable TabIndicatorScope.() -> Unit =
        @Composable {
            TabRowDefaults.SecondaryIndicator(
                Modifier.tabIndicatorOffset(selectedTabIndex, matchContentSize = false)
            )
        },
    divider: @Composable () -> Unit = @Composable { HorizontalDivider() },
    tabs: @Composable () -> Unit,
) {
    SecondaryTabRow(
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
fun <T> AppSecondaryTabsWithPager(
    tabItems: List<T>,
    tabTitle: (T) -> String,
    modifier: Modifier = Modifier,
    pagerState: PagerState = rememberPagerState {
        tabItems.size
    },
    pageContent: @Composable (page: Int) -> Unit,
) {
    AppTabsWithPager(
        pagerState = pagerState,
        modifier = modifier,
        tabRow = { selectedTabIndex, onTabClick ->
            AppSecondaryTabRow(
                selectedTabIndex = selectedTabIndex,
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

