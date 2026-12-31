package kz.rymbek.platform.common.core.design.compound.components.loading

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.window.DialogProperties
import kz.rymbek.platform.common.core.design.foundation.components.card.AppElevatedCard
import kz.rymbek.platform.common.core.design.foundation.components.container.AppColumn
import kz.rymbek.platform.common.core.design.foundation.components.dialog.AppDialog
import kz.rymbek.platform.common.core.design.foundation.components.progressindicator.AppCircularProgressIndicator
import kz.rymbek.platform.common.core.design.foundation.components.text.AppText
import kz.rymbek.platform.common.core.design.foundation.constants.PlatformPaddings
import kz.rymbek.platform.common.core.design.foundation.constants.PlatformSpacing
import kz.rymbek.platform.common.core.design.foundation.preview.annotation.ScreenPreviews

/** Окно ожидания. Закрыть его нельзя, оно пропадает вместе с загрузкой. */
@Composable
fun LoadingDialog(
    message: String? = null,
) {
    AppDialog(
        onDismissRequest = {},
        properties = DialogProperties(
            dismissOnBackPress = false,
            dismissOnClickOutside = false,
        ),
    ) {
        AppElevatedCard {
            AppColumn(
                modifier = Modifier.padding(PlatformPaddings.content),
                verticalArrangement = Arrangement.spacedBy(PlatformPaddings.section),
                horizontalAlignment = Alignment.CenterHorizontally,
            ) {
                AppCircularProgressIndicator(
                    modifier = Modifier.size(PlatformSpacing.space_24x),
                )
                if (!message.isNullOrBlank()) {
                    AppText(
                        text = message,
                        style = MaterialTheme.typography.bodyMedium,
                    )
                }
            }
        }
    }
}

@ScreenPreviews
@Composable
private fun LoadingDialogPreview() {
    LoadingDialog(message = "Synchronizing")
}
