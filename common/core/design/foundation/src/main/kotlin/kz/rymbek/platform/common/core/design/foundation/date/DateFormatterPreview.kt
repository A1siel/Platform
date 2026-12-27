package kz.rymbek.platform.common.core.design.foundation.date

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import kotlinx.datetime.LocalDate
import kz.rymbek.platform.common.core.design.foundation.components.container.AppColumn
import kz.rymbek.platform.common.core.design.foundation.components.text.AppText
import kz.rymbek.platform.common.core.design.foundation.constants.PlatformPaddings
import kz.rymbek.platform.common.core.design.foundation.preview.annotation.ComponentPreviews
import kz.rymbek.platform.common.core.design.foundation.theme.AppTheme
import java.util.Locale
import kotlin.time.Instant

private val previewStart = LocalDate(2026, 12, 24)
private val previewEnd = LocalDate(2026, 12, 28)
private val previewMoment = Instant.parse("2026-12-24T11:18:39Z")

/** Все виды дат. Код один, меняется только язык в `AppTheme`. */
@ComponentPreviews
@Composable
private fun DateFormatterPreview() {
    AppColumn(verticalArrangement = Arrangement.spacedBy(PlatformPaddings.section)) {
        listOf("ru", "kk", "en").forEach { language ->
            AppTheme(locale = Locale.forLanguageTag(language)) {
                DateSamples(title = language)
            }
        }
    }
}

@Composable
private fun DateSamples(title: String) {
    AppColumn {
        AppText(
            text = title,
            style = MaterialTheme.typography.titleMedium,
        )
        AppText(text = previewStart.toDateText())
        AppText(text = previewStart.toDateText(DateStyle.LONG))
        AppText(text = previewMoment.toDateTimeText())
        AppText(text = previewMoment.toDateTimeText(DateStyle.LONG))
        AppText(text = (previewStart..previewEnd).toDateText())
        AppText(text = (previewStart..previewEnd).toDateText(DateStyle.LONG))
    }
}
