package kz.rymbek.platform.common.core.design.foundation.preview.provider

import androidx.compose.ui.tooling.preview.PreviewParameterProvider

/**
 * Reusable checked and enabled state combination.
 *
 * Suitable for Checkbox, Switch, RadioButton and toggle buttons.
 */
data class CheckedEnabledState(
    val checked: Boolean,
    val enabled: Boolean,
) {

    val displayName: String
        get() = "${if (enabled) "Enabled" else "Disabled"} · " +
                if (checked) "Checked" else "Unchecked"
}

/**
 * Provides all four checked and enabled combinations.
 */
class CheckedEnabledStateProvider :
    PreviewParameterProvider<CheckedEnabledState> {

    private val states = listOf(
        CheckedEnabledState(
            checked = false,
            enabled = true,
        ),
        CheckedEnabledState(
            checked = true,
            enabled = true,
        ),
        CheckedEnabledState(
            checked = false,
            enabled = false,
        ),
        CheckedEnabledState(
            checked = true,
            enabled = false,
        ),
    )

    override val values: Sequence<CheckedEnabledState> =
        states.asSequence()

    override fun getDisplayName(index: Int): String? =
        states.getOrNull(index)?.displayName
}