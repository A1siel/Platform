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
import kz.rymbek.platform.common.core.design.foundation.components.container.AppColumn
import kz.rymbek.platform.common.core.design.foundation.components.text.AppText
import kz.rymbek.platform.common.core.design.foundation.preview.annotation.ComponentPreviews
import kz.rymbek.platform.common.core.design.foundation.preview.annotation.ScreenPreviews

@Composable
fun AppSecondaryTabRow(
    selectedTabIndex: Int,
    modifier: Modifier = Modifier,
    containerColor: Color = TabRowDefaults.secondaryContainerColor,
    contentColor: Color = TabRowDefaults.secondaryContentColor,
    indicator: @Composable TabIndicatorScope.() -> Unit = @Composable {
        TabRowDefaults.SecondaryIndicator(
            Modifier.tabIndicatorOffset(selectedTabIndex, matchContentSize = false),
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
    tab: @Composable (item: T, selected: Boolean, onClick: () -> Unit) -> Unit,
    modifier: Modifier = Modifier,
    pagerState: PagerState = rememberPagerState { tabItems.size },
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
private fun AppSecondaryTabRowPreview() {
    AppSecondaryTabRow(selectedTabIndex = 0) {
        repeat(3) { index ->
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
private fun AppSecondaryTabsWithPagerPreview() {
    AppColumn {
        AppSecondaryTabsWithPager(
            tabItems = List(3) { index -> "Tab ${index + 1}" },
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
