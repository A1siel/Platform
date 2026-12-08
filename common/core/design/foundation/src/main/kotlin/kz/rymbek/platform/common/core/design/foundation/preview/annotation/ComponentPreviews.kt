package kz.rymbek.platform.common.core.design.foundation.preview.annotation

import androidx.compose.ui.tooling.preview.PreviewWrapper
import kz.rymbek.platform.common.core.design.foundation.preview.AppComponentPreviewWrapper

/**
 * Light and dark previews with the default Platform component environment.
 *
 * Automatically applies [kz.rymbek.platform.common.core.design.foundation.preview.AppComponentPreviewWrapper].
 *
 * Use for regular, self-contained UI components.
 * Do not use for screens, dialogs, scaffolds or components
 * that manage their own background and layout.
 */
@MustBeDocumented
@Retention(AnnotationRetention.BINARY)
@Target(AnnotationTarget.FUNCTION)
@ThemePreviews
@PreviewWrapper(
    wrapper = AppComponentPreviewWrapper::class,
)
annotation class ComponentPreviews
