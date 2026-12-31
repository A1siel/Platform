package kz.rymbek.platform.common.core.design.foundation.preview.annotation

import androidx.compose.ui.tooling.preview.Preview

/**
 * Generates a right-to-left layout preview.
 */
@MustBeDocumented
@Retention(AnnotationRetention.BINARY)
@Target(
    AnnotationTarget.ANNOTATION_CLASS,
    AnnotationTarget.FUNCTION,
)
@Preview(
    name = "RTL",
    group = "Layout direction",
    locale = "ar",
)
annotation class RtlPreviews
