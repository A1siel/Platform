package kz.rymbek.platform.common.core.design.foundation.components.background

import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import kz.rymbek.platform.common.core.design.foundation.preview.annotation.ThemePreviews
import kz.rymbek.platform.common.core.design.foundation.theme.AppTheme

@ThemePreviews
@Composable
private fun AppBackgroundPreview() {
    AppTheme {
        AppBackground(
            modifier = Modifier.size(100.dp),
            content = {},
        )
    }
}

@ThemePreviews
@Composable
private fun AppGradientBackgroundPreview() {
    AppTheme {
        AppGradientBackground(
            modifier = Modifier.size(100.dp),
            content = {},
        )
    }
}
