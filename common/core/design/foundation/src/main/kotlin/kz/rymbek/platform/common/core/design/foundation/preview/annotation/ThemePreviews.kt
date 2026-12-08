package kz.rymbek.platform.common.core.design.foundation.preview.annotation

import android.content.res.Configuration
import androidx.compose.ui.tooling.preview.Preview

/**
 * Light and dark previews without an automatically configured environment.
 *
 * The preview function is responsible for its own theme,
 * background and layout.
 *
 * Use for screens, backgrounds, dialogs and scaffolds.
 * For regular UI components use [ComponentPreviews].
 */
@MustBeDocumented
@Retention(AnnotationRetention.BINARY)
@Target(
    AnnotationTarget.ANNOTATION_CLASS,
    AnnotationTarget.FUNCTION,
)
@Preview(
    uiMode = Configuration.UI_MODE_NIGHT_NO,
    name = "Light theme",
)
@Preview(
    uiMode = Configuration.UI_MODE_NIGHT_YES,
    name = "Dark theme",
)
annotation class ThemePreviews
