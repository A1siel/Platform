package kz.rymbek.platform.common.core.design.foundation.components.dialog

import androidx.compose.material3.AlertDialog
import androidx.compose.material3.AlertDialogDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.window.DialogProperties
import kz.rymbek.platform.common.core.design.foundation.components.button.AppOutlinedButton
import kz.rymbek.platform.common.core.design.foundation.components.button.AppTextButton
import kz.rymbek.platform.common.core.design.foundation.components.button.base.ButtonContent
import kz.rymbek.platform.common.core.design.foundation.components.icon.AppIcon
import kz.rymbek.platform.common.core.design.foundation.components.text.AppText
import kz.rymbek.platform.common.core.design.foundation.icons.PlatformIcons
import kz.rymbek.platform.common.core.design.foundation.preview.annotation.ScreenPreviews

@Composable
fun AppAlertDialog(
    onDismissRequest: () -> Unit,
    confirmButton: @Composable () -> Unit,
    modifier: Modifier = Modifier,
    dismissButton: @Composable (() -> Unit)? = null,
    icon: @Composable (() -> Unit)? = null,
    title: @Composable (() -> Unit)? = null,
    text: @Composable (() -> Unit)? = null,
    shape: Shape = AlertDialogDefaults.shape,
    containerColor: Color = AlertDialogDefaults.containerColor,
    iconContentColor: Color = AlertDialogDefaults.iconContentColor,
    titleContentColor: Color = AlertDialogDefaults.titleContentColor,
    textContentColor: Color = AlertDialogDefaults.textContentColor,
    tonalElevation: Dp = AlertDialogDefaults.TonalElevation,
    properties: DialogProperties = DialogProperties(),
) {
    AlertDialog(
        onDismissRequest = onDismissRequest,
        confirmButton = confirmButton,
        modifier = modifier,
        dismissButton = dismissButton,
        icon = icon,
        title = title,
        text = text,
        shape = shape,
        containerColor = containerColor,
        iconContentColor = iconContentColor,
        titleContentColor = titleContentColor,
        textContentColor = textContentColor,
        tonalElevation = tonalElevation,
        properties = properties,
    )
}

/** Готовый вариант: заголовок и две кнопки задаются текстом. */
@Composable
fun AppAlertDialog(
    onDismissRequest: () -> Unit,
    onConfirmationClick: () -> Unit,
    modifier: Modifier = Modifier,
    title: String? = null,
    confirmButtonText: String = "Подтвердить",
    dismissButtonText: String = "Отменить",
    icon: @Composable (() -> Unit)? = null,
    shape: Shape = AlertDialogDefaults.shape,
    containerColor: Color = AlertDialogDefaults.containerColor,
    iconContentColor: Color = AlertDialogDefaults.iconContentColor,
    titleContentColor: Color = AlertDialogDefaults.titleContentColor,
    textContentColor: Color = AlertDialogDefaults.textContentColor,
    tonalElevation: Dp = AlertDialogDefaults.TonalElevation,
    properties: DialogProperties = DialogProperties(),
    content: @Composable (() -> Unit)? = null,
) {
    AppAlertDialog(
        onDismissRequest = onDismissRequest,
        confirmButton = {
            AppOutlinedButton(
                onClick = onConfirmationClick,
            ) {
                ButtonContent(text = confirmButtonText)
            }
        },
        modifier = modifier,
        dismissButton = {
            AppOutlinedButton(
                onClick = onDismissRequest,
            ) {
                ButtonContent(text = dismissButtonText)
            }
        },
        icon = icon,
        title = title?.let {
            {
                AppText(
                    text = it,
                    style = MaterialTheme.typography.titleMedium,
                )
            }
        },
        text = content,
        shape = shape,
        containerColor = containerColor,
        iconContentColor = iconContentColor,
        titleContentColor = titleContentColor,
        textContentColor = textContentColor,
        tonalElevation = tonalElevation,
        properties = properties,
    )
}

@ScreenPreviews
@Composable
private fun AppAlertDialogPreview() {
    AppAlertDialog(
        onDismissRequest = {},
        onConfirmationClick = {},
        title = "Title",
    ) {
        AppText(text = "Supporting text")
    }
}

@ScreenPreviews
@Composable
private fun AppAlertDialogSlotsPreview() {
    AppAlertDialog(
        onDismissRequest = {},
        confirmButton = {
            AppTextButton(onClick = {}) {
                ButtonContent(text = "Confirm")
            }
        },
        dismissButton = {
            AppTextButton(onClick = {}) {
                ButtonContent(text = "Cancel")
            }
        },
        icon = { AppIcon(imageVector = PlatformIcons.FilledCheck) },
        title = { AppText(text = "Title") },
        text = { AppText(text = "Supporting text") },
    )
}
