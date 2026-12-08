package kz.rymbek.platform.common.core.design.foundation.preview.provider

import androidx.compose.ui.tooling.preview.PreviewParameterProvider

internal class CheckedStateProvider : PreviewParameterProvider<Boolean> {
    override val values = sequenceOf(false, true)

    override fun getDisplayName(index: Int): String =
        if (index == 0) "Unchecked" else "Checked"
}