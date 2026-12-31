package kz.rymbek.platform.common.core.design.foundation.components.searchbar

import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.text.input.rememberTextFieldState
import androidx.compose.material3.ExpandedDockedSearchBarWithGap
import androidx.compose.material3.SearchBarColors
import androidx.compose.material3.SearchBarDefaults
import androidx.compose.material3.SearchBarState
import androidx.compose.material3.SearchBarValue
import androidx.compose.material3.rememberSearchBarState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.window.PopupProperties
import kz.rymbek.platform.common.core.design.foundation.components.icon.AppIcon
import kz.rymbek.platform.common.core.design.foundation.components.listitem.AppListItem
import kz.rymbek.platform.common.core.design.foundation.components.listitem.base.ListItemContent
import kz.rymbek.platform.common.core.design.foundation.components.text.AppText
import kz.rymbek.platform.common.core.design.foundation.icons.PlatformIcons
import kz.rymbek.platform.common.core.design.foundation.preview.annotation.ScreenPreviews

@Composable
fun AppExpandedDockedSearchBarWithGap(
    state: SearchBarState,
    inputField: @Composable () -> Unit,
    modifier: Modifier = Modifier,
    shape: Shape = SearchBarDefaults.dockedShape,
    dropdownShape: Shape = SearchBarDefaults.dockedDropdownShape,
    dropdownGapSize: Dp = SearchBarDefaults.dockedDropdownGapSize,
    dropdownScrimColor: Color = SearchBarDefaults.dockedDropdownScrimColor,
    colors: SearchBarColors = SearchBarDefaults.colors(),
    tonalElevation: Dp = SearchBarDefaults.TonalElevation,
    shadowElevation: Dp = SearchBarDefaults.ShadowElevation,
    properties: PopupProperties = PopupProperties(focusable = true, clippingEnabled = false),
    content: @Composable ColumnScope.() -> Unit,
) {
    ExpandedDockedSearchBarWithGap(
        state = state,
        inputField = inputField,
        modifier = modifier,
        shape = shape,
        dropdownShape = dropdownShape,
        dropdownGapSize = dropdownGapSize,
        dropdownScrimColor = dropdownScrimColor,
        colors = colors,
        tonalElevation = tonalElevation,
        shadowElevation = shadowElevation,
        properties = properties,
        content = content,
    )
}

@ScreenPreviews
@Composable
private fun AppExpandedDockedSearchBarWithGapPreview() {
    val searchBarState = rememberSearchBarState(initialValue = SearchBarValue.Expanded)

    AppExpandedDockedSearchBarWithGap(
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
