package kz.rymbek.platform.common.core.design.foundation.preview.wrapper

import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.PreviewWrapperProvider
import kz.rymbek.platform.common.core.design.foundation.components.background.AppBackground
import kz.rymbek.platform.common.core.design.foundation.theme.AppTheme

/**
 * Provides the default Platform environment for screen previews.
 *
 * Includes:
 * - AppTheme
 * - PreviewImages
 * - Full-size AppBackground
 *
 * Does not constrain screen layout or add component padding.
 *
 * Must have a public zero-argument constructor.
 */
class AppScreenPreviewWrapper : PreviewWrapperProvider {

    @Composable
    override fun Wrap(content: @Composable () -> Unit) {
        AppTheme {
            PreviewImages {
                AppBackground {
                    content()
                }
            }
        }
    }
}
