package kz.rymbek.platform.common.core.design.foundation.preview.annotation

import androidx.compose.ui.tooling.preview.PreviewWrapper
import kz.rymbek.platform.common.core.design.foundation.preview.wrapper.AppScreenPreviewWrapper

/**
 * Standard screen previews.
 *
 * Generates light and dark previews with the default Platform screen environment.
 *
 * Use for screens, scaffolds and everything drawn in its own window: dialogs, sheets, menus and
 * tooltips. The component environment is as small as its content, so it cuts such windows off.
 */
@MustBeDocumented
@Retention(AnnotationRetention.BINARY)
@Target(AnnotationTarget.FUNCTION)
@ThemePreviews
@PreviewWrapper(
    wrapper = AppScreenPreviewWrapper::class,
)
annotation class ScreenPreviews
