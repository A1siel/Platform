package kz.rymbek.platform.common.core.design.foundation.components.spacer

import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.width
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import kz.rymbek.platform.common.core.design.foundation.components.container.AppRow
import kz.rymbek.platform.common.core.design.foundation.components.text.AppText
import kz.rymbek.platform.common.core.design.foundation.constants.PlatformPaddings
import kz.rymbek.platform.common.core.design.foundation.preview.annotation.ComponentPreviews

@Composable
fun AppSpacer(
    modifier: Modifier,
) {
    Spacer(
        modifier = modifier,
    )
}

@ComponentPreviews
@Composable
private fun AppSpacerPreview() {
    AppRow {
        AppText(text = "Before")
        AppSpacer(modifier = Modifier.width(PlatformPaddings.large))
        AppText(text = "After")
    }
}
