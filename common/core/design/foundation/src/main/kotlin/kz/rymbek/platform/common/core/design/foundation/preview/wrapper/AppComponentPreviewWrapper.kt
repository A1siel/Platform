package kz.rymbek.platform.common.core.design.foundation.preview.wrapper

import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.PreviewWrapperProvider
import kz.rymbek.platform.common.core.design.foundation.components.background.AppBackgroundSurface
import kz.rymbek.platform.common.core.design.foundation.components.container.AppBox
import kz.rymbek.platform.common.core.design.foundation.constants.PlatformPaddings
import kz.rymbek.platform.common.core.design.foundation.theme.AppTheme

/**
 * Provides the default Platform environment for component previews.
 *
 * Includes:
 * - AppTheme
 * - PreviewImages
 * - AppBackgroundSurface
 * - Component preview padding
 *
 * Must have a public zero-argument constructor.
 */
class AppComponentPreviewWrapper : PreviewWrapperProvider {
    @Composable
    override fun Wrap(content: @Composable () -> Unit) {
        AppTheme {
            PreviewImages {
                AppBackgroundSurface {
                    AppBox(
                        modifier = Modifier.padding(PlatformPaddings.section),
                    ) {
                        content()
                    }
                }
            }
        }
    }
}
