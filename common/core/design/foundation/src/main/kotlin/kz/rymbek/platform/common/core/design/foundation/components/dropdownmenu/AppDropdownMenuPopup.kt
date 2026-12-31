package kz.rymbek.platform.common.core.design.foundation.components.dropdownmenu

import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.material3.DropdownMenuPopup
import androidx.compose.material3.DropdownMenuPopupPositionProvider
import androidx.compose.material3.MenuAnchorPosition
import androidx.compose.material3.MenuDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.window.PopupProperties
import kz.rymbek.platform.common.core.design.foundation.preview.annotation.ScreenPreviews

@Composable
fun AppDropdownMenuPopup(
    expanded: Boolean,
    onDismissRequest: () -> Unit,
    modifier: Modifier = Modifier,
    popupPositionProvider: DropdownMenuPopupPositionProvider =
        MenuDefaults.rememberDropdownMenuPopupPositionProvider(MenuAnchorPosition.Below),
    properties: PopupProperties = MenuDefaults.DefaultMenuProperties,
    content: @Composable ColumnScope.() -> Unit,
) {
    DropdownMenuPopup(
        expanded = expanded,
        onDismissRequest = onDismissRequest,
        modifier = modifier,
        popupPositionProvider = popupPositionProvider,
        properties = properties,
        content = content,
    )
}

@ScreenPreviews
@Composable
private fun AppDropdownMenuPopupPreview() {
    AppDropdownMenuPopup(
        expanded = true,
        onDismissRequest = {},
    ) {
        AppDropdownMenuGroup(shapes = MenuDefaults.groupShapes()) {
            repeat(3) { index ->
                AppDropdownMenuItem(
                    text = "Item ${index + 1}",
                    onClick = {},
                )
            }
        }
    }
}
