package kz.rymbek.platform.common.core.design.foundation.preview.provider

/**
 * Provides expanded and collapsed states.
 */
class ExpandedStateProvider : BooleanPreviewParameterProvider(
    firstValue = true,
    firstLabel = "Expanded",
    secondLabel = "Collapsed",
)
