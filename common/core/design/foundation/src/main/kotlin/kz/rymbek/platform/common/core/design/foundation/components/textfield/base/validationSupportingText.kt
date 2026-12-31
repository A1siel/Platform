package kz.rymbek.platform.common.core.design.foundation.components.textfield.base

import androidx.compose.runtime.Composable
import kz.rymbek.platform.common.core.design.foundation.components.text.AppText

@Composable
fun validationSupportingText(error: String?): (@Composable () -> Unit)? =
    error?.let { { AppText(it) } }
