package kz.rymbek.platform.common.core.design.foundation.components.textfield.base

import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import kz.rymbek.platform.common.core.design.foundation.components.text.AppText
import kz.rymbek.platform.common.core.design.foundation.preview.annotation.ComponentPreviews

@Composable
fun TextFieldLabel(
    text: String,
    modifier: Modifier = Modifier,
    color: Color = Color.Unspecified,
    style: TextStyle = MaterialTheme.typography.labelMedium,
) {
    AppText(
        text = text,
        modifier = modifier,
        color = color,
        style = style,
    )
}

@ComponentPreviews
@Composable
private fun TextFieldLabelPreview() {
    TextFieldLabel(text = "Label")
}
