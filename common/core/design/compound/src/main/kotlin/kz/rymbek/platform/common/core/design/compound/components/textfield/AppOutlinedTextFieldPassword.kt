package kz.rymbek.platform.common.core.design.compound.components.textfield

import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.text.input.KeyboardActionHandler
import androidx.compose.foundation.text.input.TextFieldState
import androidx.compose.foundation.text.input.TextObfuscationMode
import androidx.compose.foundation.text.input.rememberTextFieldState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import kz.rymbek.platform.common.core.design.foundation.components.icon.AppIcon
import kz.rymbek.platform.common.core.design.foundation.components.iconbutton.AppIconButton
import kz.rymbek.platform.common.core.design.foundation.components.textfield.base.SecureTextFieldKeyboardOptions
import kz.rymbek.platform.common.core.design.foundation.components.textfield.base.TextFieldLabel
import kz.rymbek.platform.common.core.design.foundation.components.textfield.secure.AppOutlinedSecureTextField
import kz.rymbek.platform.common.core.design.foundation.icons.PlatformIcons
import kz.rymbek.platform.common.core.design.foundation.preview.annotation.ComponentPreviews

@Composable
fun AppOutlinedTextFieldPassword(
    state: TextFieldState,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    label: String = "Пароль",
    supportingText: @Composable (() -> Unit)? = null,
    isError: Boolean = false,
    keyboardOptions: KeyboardOptions = SecureTextFieldKeyboardOptions,
    onKeyboardAction: KeyboardActionHandler? = null,
) {
    var passwordHidden by rememberSaveable { mutableStateOf(true) }

    AppOutlinedSecureTextField(
        state = state,
        modifier = modifier,
        enabled = enabled,
        label = { TextFieldLabel(text = label) },
        trailingIcon = {
            AppIconButton(
                onClick = { passwordHidden = !passwordHidden },
                enabled = enabled,
            ) {
                AppIcon(
                    imageVector = if (passwordHidden) {
                        PlatformIcons.OutlinedVisibilityOff
                    } else {
                        PlatformIcons.OutlinedVisibility
                    },
                    contentDescription = if (passwordHidden) "Показать пароль" else "Скрыть пароль",
                )
            }
        },
        supportingText = supportingText,
        isError = isError,
        textObfuscationMode = if (passwordHidden) {
            TextObfuscationMode.RevealLastTyped
        } else {
            TextObfuscationMode.Visible
        },
        keyboardOptions = keyboardOptions,
        onKeyboardAction = onKeyboardAction,
    )
}

@ComponentPreviews
@Composable
private fun AppOutlinedTextFieldPasswordPreview() {
    AppOutlinedTextFieldPassword(state = rememberTextFieldState(initialText = "password"))
}
