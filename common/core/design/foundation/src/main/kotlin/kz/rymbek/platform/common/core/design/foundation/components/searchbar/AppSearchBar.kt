package kz.rymbek.platform.common.core.design.foundation.components.searchbar

import androidx.compose.foundation.text.input.rememberTextFieldState
import androidx.compose.material3.SearchBar
import androidx.compose.material3.SearchBarColors
import androidx.compose.material3.SearchBarDefaults
import androidx.compose.material3.SearchBarState
import androidx.compose.material3.rememberSearchBarState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.unit.Dp
import kz.rymbek.platform.common.core.design.foundation.components.icon.AppIcon
import kz.rymbek.platform.common.core.design.foundation.components.text.AppText
import kz.rymbek.platform.common.core.design.foundation.icons.PlatformIcons
import kz.rymbek.platform.common.core.design.foundation.preview.annotation.ComponentPreviews

@Composable
fun AppSearchBar(
    state: SearchBarState,
    inputField: @Composable () -> Unit,
    modifier: Modifier = Modifier,
    shape: Shape = SearchBarDefaults.inputFieldShape,
    colors: SearchBarColors = SearchBarDefaults.colors(),
    tonalElevation: Dp = SearchBarDefaults.TonalElevation,
    shadowElevation: Dp = SearchBarDefaults.ShadowElevation,
) {
    SearchBar(
        state = state,
        inputField = inputField,
        modifier = modifier,
        shape = shape,
        colors = colors,
        tonalElevation = tonalElevation,
        shadowElevation = shadowElevation,
    )
}

@ComponentPreviews
@Composable
private fun AppSearchBarPreview() {
    val searchBarState = rememberSearchBarState()

    AppSearchBar(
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
    )
}
