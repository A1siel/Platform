package kz.rymbek.platform.common.core.design.compound.components.topappbar

import androidx.compose.runtime.Composable
import kz.rymbek.platform.common.core.design.foundation.components.icon.AppIcon
import kz.rymbek.platform.common.core.design.foundation.components.iconbutton.AppIconButton
import kz.rymbek.platform.common.core.design.foundation.icons.PlatformIcons
import kz.rymbek.platform.common.core.design.foundation.preview.annotation.ComponentPreviews

@Composable
fun TopAppBarNavigationIcon(
    onClick: () -> Unit,
) {
    AppIconButton(onClick = onClick) {
        AppIcon(
            imageVector = PlatformIcons.FilledArrowBackIosNew,
            contentDescription = "Назад",
        )
    }
}

@ComponentPreviews
@Composable
private fun TopAppBarNavigationIconPreview() {
    TopAppBarNavigationIcon(onClick = {})
}
