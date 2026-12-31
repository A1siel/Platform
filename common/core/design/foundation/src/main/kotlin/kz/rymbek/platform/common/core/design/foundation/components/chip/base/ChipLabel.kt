package kz.rymbek.platform.common.core.design.foundation.components.chip.base

import androidx.compose.runtime.Composable
import kz.rymbek.platform.common.core.design.foundation.components.text.AppText
import kz.rymbek.platform.common.core.design.foundation.preview.annotation.ComponentPreviews

@Composable
fun ChipLabel(
    text: String,
) {
    AppText(text = text)
}

@ComponentPreviews
@Composable
private fun ChipLabelPreview() {
    ChipLabel(text = "Label")
}
