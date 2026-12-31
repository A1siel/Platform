package kz.rymbek.platform.common.core.design.foundation.components.bottomsheet

import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.BottomSheet
import androidx.compose.material3.BottomSheetDefaults
import androidx.compose.material3.SheetState
import androidx.compose.material3.SheetValue
import androidx.compose.material3.SheetValue.Hidden
import androidx.compose.material3.contentColorFor
import androidx.compose.material3.rememberBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import kz.rymbek.platform.common.core.design.foundation.components.container.AppBox
import kz.rymbek.platform.common.core.design.foundation.components.text.AppText
import kz.rymbek.platform.common.core.design.foundation.constants.PlatformPaddings
import kz.rymbek.platform.common.core.design.foundation.preview.annotation.ScreenPreviews

@Composable
fun AppBottomSheet(
    modifier: Modifier = Modifier,
    state: SheetState = rememberBottomSheetState(initialValue = Hidden),
    onDismissRequest: () -> Unit = {},
    maxWidth: Dp = BottomSheetDefaults.SheetMaxWidth,
    gesturesEnabled: Boolean = true,
    backHandlerEnabled: Boolean = true,
    dragHandle: @Composable (() -> Unit)? = { BottomSheetDefaults.DragHandle() },
    contentWindowInsets: @Composable () -> WindowInsets =
        { BottomSheetDefaults.standardWindowInsets },
    shape: Shape = BottomSheetDefaults.ExpandedShape,
    containerColor: Color = BottomSheetDefaults.ContainerColor,
    contentColor: Color = contentColorFor(containerColor),
    tonalElevation: Dp = BottomSheetDefaults.Elevation,
    shadowElevation: Dp = 0.dp,
    content: @Composable ColumnScope.() -> Unit,
) {
    BottomSheet(
        modifier = modifier,
        state = state,
        onDismissRequest = onDismissRequest,
        maxWidth = maxWidth,
        gesturesEnabled = gesturesEnabled,
        backHandlerEnabled = backHandlerEnabled,
        dragHandle = dragHandle,
        contentWindowInsets = contentWindowInsets,
        shape = shape,
        containerColor = containerColor,
        contentColor = contentColor,
        tonalElevation = tonalElevation,
        shadowElevation = shadowElevation,
        content = content,
    )
}

@ScreenPreviews
@Composable
private fun AppBottomSheetPreview() {
    AppBox(contentAlignment = Alignment.BottomCenter) {
        AppBottomSheet(state = rememberBottomSheetState(initialValue = SheetValue.Expanded)) {
            AppText(
                text = "Sheet content",
                modifier = Modifier.padding(PlatformPaddings.section),
            )
        }
    }
}
