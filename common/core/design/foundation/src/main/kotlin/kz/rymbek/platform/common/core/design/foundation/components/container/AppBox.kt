package kz.rymbek.platform.common.core.design.foundation.components.container

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import kz.rymbek.platform.common.core.design.foundation.components.text.AppText
import kz.rymbek.platform.common.core.design.foundation.constants.PlatformImageSize
import kz.rymbek.platform.common.core.design.foundation.preview.annotation.ComponentPreviews

@Composable
fun AppBox(
    modifier: Modifier = Modifier,
    contentAlignment: Alignment = Alignment.TopStart,
    propagateMinConstraints: Boolean = false,
    content: @Composable BoxScope.() -> Unit,
) {
    Box(
        modifier = modifier,
        contentAlignment = contentAlignment,
        propagateMinConstraints = propagateMinConstraints,
        content = content,
    )
}

@Composable
fun AppBox(
    modifier: Modifier = Modifier,
) {
    Box(
        modifier = modifier,
    )
}

@ComponentPreviews
@Composable
private fun AppBoxPreview() {
    AppBox(
        modifier = Modifier.size(PlatformImageSize.xl),
        contentAlignment = Alignment.Center,
    ) {
        AppText(text = "Content")
    }
}
