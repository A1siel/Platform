package kz.rymbek.platform.common.core.design.foundation.preview.provider

import androidx.compose.ui.tooling.preview.PreviewParameterProvider

internal class ExpandedStateProvider : PreviewParameterProvider<Boolean> {
    override val values = sequenceOf(true, false)

    override fun getDisplayName(index: Int): String =
        if (index == 0) "Expanded" else "Collapsed"
}
