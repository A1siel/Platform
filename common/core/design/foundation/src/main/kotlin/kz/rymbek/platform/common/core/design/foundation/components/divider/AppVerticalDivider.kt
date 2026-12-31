package kz.rymbek.platform.common.core.design.foundation.components.divider

import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.height
import androidx.compose.material3.DividerDefaults
import androidx.compose.material3.VerticalDivider
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.Dp
import kz.rymbek.platform.common.core.design.foundation.components.container.AppRow
import kz.rymbek.platform.common.core.design.foundation.components.text.AppText
import kz.rymbek.platform.common.core.design.foundation.preview.annotation.ComponentPreviews

@Composable
fun AppVerticalDivider(
    modifier: Modifier = Modifier,
    thickness: Dp = DividerDefaults.Thickness,
    color: Color = DividerDefaults.color,
) {
    VerticalDivider(
        modifier = modifier,
        thickness = thickness,
        color = color,
    )
}

@ComponentPreviews
@Composable
private fun AppVerticalDividerPreview() {
    AppRow(modifier = Modifier.height(IntrinsicSize.Min)) {
        AppText(text = "Before")
        AppVerticalDivider()
        AppText(text = "After")
    }
}
