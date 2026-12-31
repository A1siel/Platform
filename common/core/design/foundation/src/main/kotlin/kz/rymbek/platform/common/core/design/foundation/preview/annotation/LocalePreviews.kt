package kz.rymbek.platform.common.core.design.foundation.preview.annotation

import androidx.compose.ui.tooling.preview.Preview

/**
 * Generates previews for supported Platform locales.
 */
@MustBeDocumented
@Retention(AnnotationRetention.BINARY)
@Target(
    AnnotationTarget.ANNOTATION_CLASS,
    AnnotationTarget.FUNCTION,
)
@Preview(
    name = "English",
    group = "Locale",
    locale = "en",
)
@Preview(
    name = "Russian",
    group = "Locale",
    locale = "ru",
)
@Preview(
    name = "Kazakh",
    group = "Locale",
    locale = "kk",
)
annotation class LocalePreviews
