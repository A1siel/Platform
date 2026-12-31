package kz.rymbek.platform.common.core.design.foundation.components.searchbar

import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.text.input.rememberTextFieldState
import androidx.compose.material3.ExpandedFullScreenContainedSearchBar
import androidx.compose.material3.SearchBarColors
import androidx.compose.material3.SearchBarDefaults
import androidx.compose.material3.SearchBarState
import androidx.compose.material3.SearchBarValue
import androidx.compose.material3.rememberSearchBarState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.window.DialogProperties
import kz.rymbek.platform.common.core.design.foundation.components.icon.AppIcon
import kz.rymbek.platform.common.core.design.foundation.components.listitem.AppListItem
import kz.rymbek.platform.common.core.design.foundation.components.listitem.base.ListItemContent
import kz.rymbek.platform.common.core.design.foundation.components.text.AppText
import kz.rymbek.platform.common.core.design.foundation.icons.PlatformIcons
import kz.rymbek.platform.common.core.design.foundation.preview.annotation.ScreenPreviews

@Composable
fun AppExpandedFullScreenContainedSearchBar(
    state: SearchBarState,
    inputField: @Composable () -> Unit,
    modifier: Modifier = Modifier,
    collapsedShape: Shape = SearchBarDefaults.inputFieldShape,
    colors: SearchBarColors = SearchBarDefaults.containedColors(state = state),
    tonalElevation: Dp = SearchBarDefaults.TonalElevation,
    shadowElevation: Dp = SearchBarDefaults.ShadowElevation,
    windowInsets: @Composable () -> WindowInsets = { SearchBarDefaults.fullScreenWindowInsets },
    properties: DialogProperties = DialogProperties(),
    content: @Composable ColumnScope.() -> Unit,
) {
    ExpandedFullScreenContainedSearchBar(
        state = state,
        inputField = inputField,
        modifier = modifier,
        collapsedShape = collapsedShape,
        colors = colors,
        tonalElevation = tonalElevation,
        shadowElevation = shadowElevation,
        windowInsets = windowInsets,
        properties = properties,
        content = content,
    )
}

@ScreenPreviews
@Composable
private fun AppExpandedFullScreenContainedSearchBarPreview() {
    val searchBarState = rememberSearchBarState(initialValue = SearchBarValue.Expanded)

    AppExpandedFullScreenContainedSearchBar(
        state = searchBarState,
        inputField = {
            AppSearchBarInputField(
                textFieldState = rememberTextFieldState(),
                searchBarState = searchBarState,
                onSearch = {},
                placeholder = { AppText(text = "Search") },
                leadingIcon = { AppIcon(imageVector = PlatformIcons.OutlinedSearch) },
            )
        },
    ) {
        repeat(3) { index ->
            AppListItem {
                ListItemContent(text = "Result ${index + 1}")
            }
        }
    }
}
