package kz.rymbek.platform.common.core.design.foundation.preview.provider

/**
 * Provides unchecked and checked states.
 */
class CheckedStateProvider : BooleanPreviewParameterProvider(
    firstValue = false,
    firstLabel = "Unchecked",
    secondLabel = "Checked",
)
