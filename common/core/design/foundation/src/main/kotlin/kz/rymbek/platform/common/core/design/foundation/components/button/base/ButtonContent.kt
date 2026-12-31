package kz.rymbek.platform.common.core.design.foundation.components.button.base

import androidx.compose.runtime.Composable
import kz.rymbek.platform.common.core.design.foundation.components.text.AppText
import kz.rymbek.platform.common.core.design.foundation.preview.annotation.ComponentPreviews

@Composable
fun ButtonContent(
    text: String,
) {
    AppText(
        text = text,
    )
}

@ComponentPreviews
@Composable
private fun ButtonContentPreview() {
    ButtonContent(text = "Continue")
}
