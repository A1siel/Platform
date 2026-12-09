package kz.rymbek.platform.common.core.design.foundation.preview.annotation

import android.content.res.Configuration
import androidx.compose.ui.tooling.preview.Preview

/**
 * Generates previews in light and dark themes.
 *
 * Does not provide an application theme, background or layout.
 */
@MustBeDocumented
@Retention(AnnotationRetention.BINARY)
@Target(
    AnnotationTarget.ANNOTATION_CLASS,
    AnnotationTarget.FUNCTION,
)
@Preview(
    name = "Light theme",
    group = "Theme",
    uiMode = Configuration.UI_MODE_NIGHT_NO,
)
@Preview(
    name = "Dark theme",
    group = "Theme",
    uiMode = Configuration.UI_MODE_NIGHT_YES,
)
annotation class ThemePreviews
