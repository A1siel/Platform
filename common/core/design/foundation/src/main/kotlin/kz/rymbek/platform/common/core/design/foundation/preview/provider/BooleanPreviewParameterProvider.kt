package kz.rymbek.platform.common.core.design.foundation.preview.provider

import androidx.compose.ui.tooling.preview.PreviewParameterProvider

/**
 * Base provider for a reusable two-value Boolean preview state.
 *
 * The first value represents the default state.
 */
abstract class BooleanPreviewParameterProvider protected constructor(
    firstValue: Boolean,
    firstLabel: String,
    secondLabel: String,
) : PreviewParameterProvider<Boolean> {

    private val states = listOf(
        firstValue to firstLabel,
        !firstValue to secondLabel,
    )

    override val values: Sequence<Boolean> =
        states.asSequence().map { it.first }

    override fun getDisplayName(index: Int): String? =
        states.getOrNull(index)?.second
}
