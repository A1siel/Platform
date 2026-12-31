package kz.rymbek.platform.common.core.design.foundation.preview.annotation

import androidx.compose.ui.tooling.preview.PreviewScreenSizes
import androidx.compose.ui.tooling.preview.PreviewWrapper
import kz.rymbek.platform.common.core.design.foundation.preview.wrapper.AppScreenPreviewWrapper

/**
 * Extended responsive screen previews.
 *
 * Includes:
 * - Light and dark themes
 * - Enlarged font scales
 * - Right-to-left layout
 * - Reference screen sizes
 *
 * Use for screens with adaptive or responsive layouts.
 *
 * This profile does not generate every possible combination of configurations.
 */
@MustBeDocumented
@Retention(AnnotationRetention.BINARY)
@Target(AnnotationTarget.FUNCTION)
@ThemePreviews
@FontScalePreviews
@RtlPreviews
@PreviewScreenSizes
@PreviewWrapper(
    wrapper = AppScreenPreviewWrapper::class,
)
annotation class ResponsiveScreenPreviews
