package kz.rymbek.platform.common.core.design.foundation.preview.annotation

import androidx.compose.ui.tooling.preview.PreviewWrapper
import kz.rymbek.platform.common.core.design.foundation.preview.wrapper.AppComponentPreviewWrapper

/**
 * Standard component previews.
 *
 * Generates light and dark previews with the default Platform component environment.
 *
 * Use for regular, self-contained UI components.
 */
@MustBeDocumented
@Retention(AnnotationRetention.BINARY)
@Target(AnnotationTarget.FUNCTION)
@ThemePreviews
@PreviewWrapper(
    wrapper = AppComponentPreviewWrapper::class,
)
annotation class ComponentPreviews

/**
 * Extended component previews.
 *
 * Includes:
 * - Light and dark themes
 * - Enlarged font scales
 * - Right-to-left layout
 *
 * Use for components whose layout may be affected by text scaling or layout direction.
 *
 * Do not combine with PreviewParameterProvider containing multiple states.
 */
@MustBeDocumented
@Retention(AnnotationRetention.BINARY)
@Target(AnnotationTarget.FUNCTION)
@ThemePreviews
@FontScalePreviews
@RtlPreviews
@PreviewWrapper(
    wrapper = AppComponentPreviewWrapper::class,
)
annotation class ComponentAccessibilityPreviews
