package kz.rymbek.platform.common.core.design.foundation.components.tabrow

import androidx.compose.foundation.ScrollState
import androidx.compose.foundation.pager.PagerState
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.SecondaryScrollableTabRow
import androidx.compose.material3.TabIndicatorScope
import androidx.compose.material3.TabRowDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.Dp
import kz.rymbek.platform.common.core.design.foundation.components.container.AppColumn
import kz.rymbek.platform.common.core.design.foundation.components.text.AppText
import kz.rymbek.platform.common.core.design.foundation.preview.annotation.ComponentPreviews
import kz.rymbek.platform.common.core.design.foundation.preview.annotation.ScreenPreviews

@Composable
fun AppSecondaryScrollableTabRow(
    selectedTabIndex: Int,
    modifier: Modifier = Modifier,
    scrollState: ScrollState = rememberScrollState(),
    containerColor: Color = TabRowDefaults.secondaryContainerColor,
    contentColor: Color = TabRowDefaults.secondaryContentColor,
    edgePadding: Dp = TabRowDefaults.ScrollableTabRowEdgeStartPadding,
    indicator: @Composable TabIndicatorScope.() -> Unit =
        @Composable {
            TabRowDefaults.SecondaryIndicator(
                Modifier.tabIndicatorOffset(selectedTabIndex, matchContentSize = false),
            )
        },
    divider: @Composable () -> Unit = @Composable { HorizontalDivider() },
    minTabWidth: Dp = TabRowDefaults.ScrollableTabRowMinTabWidth,
    tabs: @Composable () -> Unit,
) {
    SecondaryScrollableTabRow(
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
fun <T> AppSecondaryScrollableTabsWithPager(
    tabItems: List<T>,
    tab: @Composable (item: T, selected: Boolean, onClick: () -> Unit) -> Unit,
    modifier: Modifier = Modifier,
    pagerState: PagerState = rememberPagerState { tabItems.size },
    scrollState: ScrollState = rememberScrollState(),
    pageContent: @Composable (page: Int) -> Unit,
) {
    AppTabsWithPager(
        pagerState = pagerState,
        modifier = modifier,
        tabRow = { selectedTabIndex, onTabClick ->
            AppSecondaryScrollableTabRow(
                selectedTabIndex = selectedTabIndex,
                scrollState = scrollState,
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

@ComponentPreviews
@Composable
private fun AppSecondaryScrollableTabRowPreview() {
    AppSecondaryScrollableTabRow(selectedTabIndex = 0) {
        repeat(6) { index ->
            AppTab(
                selected = index == 0,
                onClick = {},
                text = { AppText(text = "Tab ${index + 1}") },
            )
        }
    }
}

@ScreenPreviews
@Composable
private fun AppSecondaryScrollableTabsWithPagerPreview() {
    AppColumn {
        AppSecondaryScrollableTabsWithPager(
            tabItems = List(6) { index -> "Tab ${index + 1}" },
            tab = { item, selected, onClick ->
                AppTab(
                    selected = selected,
                    onClick = onClick,
                    text = { AppText(text = item) },
                )
            },
        ) { page ->
            AppText(text = "Page ${page + 1}")
        }
    }
}
