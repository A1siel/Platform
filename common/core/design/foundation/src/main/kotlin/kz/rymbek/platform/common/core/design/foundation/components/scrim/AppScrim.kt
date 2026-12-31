package kz.rymbek.platform.common.core.design.foundation.components.scrim

import androidx.compose.foundation.layout.size
import androidx.compose.material3.Scrim
import androidx.compose.material3.ScrimDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import kz.rymbek.platform.common.core.design.foundation.components.container.AppBox
import kz.rymbek.platform.common.core.design.foundation.components.text.AppText
import kz.rymbek.platform.common.core.design.foundation.constants.PlatformImageSize
import kz.rymbek.platform.common.core.design.foundation.preview.annotation.ComponentPreviews

@Composable
fun AppScrim(
    contentDescription: String?,
    modifier: Modifier = Modifier,
    onClick: (() -> Unit)? = {},
    alpha: () -> Float = { 1f },
    color: Color = ScrimDefaults.color,
) {
    Scrim(
        contentDescription = contentDescription,
        modifier = modifier,
        onClick = onClick,
        alpha = alpha,
        color = color,
    )
}

@ComponentPreviews
@Composable
private fun AppScrimPreview() {
    AppBox(modifier = Modifier.size(PlatformImageSize.xl)) {
        AppText(text = "Content")
        AppScrim(contentDescription = null)
    }
}
