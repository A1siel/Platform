package kz.rymbek.platform.common.core.design.compound.components.loading

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import kz.rymbek.platform.common.core.design.foundation.components.button.AppButton
import kz.rymbek.platform.common.core.design.foundation.components.button.base.ButtonContent
import kz.rymbek.platform.common.core.design.foundation.components.container.AppBox
import kz.rymbek.platform.common.core.design.foundation.components.container.AppRow
import kz.rymbek.platform.common.core.design.foundation.components.progressindicator.AppCircularProgressIndicator
import kz.rymbek.platform.common.core.design.foundation.constants.PlatformIconSize
import kz.rymbek.platform.common.core.design.foundation.preview.annotation.ComponentPreviews

/** Пока [isLoading], поверх содержимого лежит затемнение с индикатором или [loadingOverlay]. */
@Composable
fun ClickWithLoading(
    modifier: Modifier = Modifier,
    isLoading: Boolean = false,
    loadingOverlay: (@Composable BoxScope.() -> Unit)? = null,
    content: @Composable BoxScope.(isLoading: Boolean) -> Unit,
) {
    AppBox(modifier = modifier) {
        content(isLoading)
        AnimatedVisibility(
            visible = isLoading,
            modifier = Modifier.matchParentSize(),
            enter = fadeIn(tween(120)),
            exit = fadeOut(tween(120)),
        ) {
            AppBox(
                modifier = Modifier.background(Color.Black.copy(alpha = 0.35f)),
                contentAlignment = Alignment.Center,
            ) {
                if (loadingOverlay != null) {
                    AppBox(modifier = Modifier.matchParentSize()) {
                        loadingOverlay()
                    }
                } else {
                    AppCircularProgressIndicator(
                        modifier = Modifier.size(PlatformIconSize.md),
                    )
                }
            }
        }
    }
}

@ComponentPreviews
@Composable
private fun ClickWithLoadingPreview() {
    AppRow {
        listOf(false, true).forEach { isLoading ->
            ClickWithLoading(isLoading = isLoading) {
                AppButton(onClick = {}) {
                    ButtonContent(text = "Button")
                }
            }
        }
    }
}
