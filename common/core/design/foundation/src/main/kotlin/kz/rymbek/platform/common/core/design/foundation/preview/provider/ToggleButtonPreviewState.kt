package kz.rymbek.platform.common.core.design.foundation.preview.provider

import androidx.compose.ui.tooling.preview.PreviewParameterProvider

internal data class ToggleButtonPreviewState(
    val checked: Boolean,
    val enabled: Boolean,
) {
    val displayName: String
        get() = "${if (enabled) "Enabled" else "Disabled"} · " +
                if (checked) "Checked" else "Unchecked"
}

internal class ToggleButtonStateProvider :
    PreviewParameterProvider<ToggleButtonPreviewState> {

    private val states = listOf(
        ToggleButtonPreviewState(
            checked = false,
            enabled = true,
        ),
        ToggleButtonPreviewState(
            checked = true,
            enabled = true,
        ),
        ToggleButtonPreviewState(
            checked = false,
            enabled = false,
        ),
        ToggleButtonPreviewState(
            checked = true,
            enabled = false,
        ),
    )

    override val values = states.asSequence()

    override fun getDisplayName(index: Int): String =
        states[index].displayName
}