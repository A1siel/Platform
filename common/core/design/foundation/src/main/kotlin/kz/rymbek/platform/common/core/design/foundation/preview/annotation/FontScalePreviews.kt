package kz.rymbek.platform.common.core.design.foundation.preview.annotation

import androidx.compose.ui.tooling.preview.Preview

/**
 * Generates previews with enlarged font scales.
 *
 * Covers common accessibility-related layout stress cases.
 */
@MustBeDocumented
@Retention(AnnotationRetention.BINARY)
@Target(
    AnnotationTarget.ANNOTATION_CLASS,
    AnnotationTarget.FUNCTION,
)
@Preview(
    name = "Font 130%",
    group = "Font scale",
    fontScale = 1.3f,
)
@Preview(
    name = "Font 200%",
    group = "Font scale",
    fontScale = 2f,
)
annotation class FontScalePreviews
