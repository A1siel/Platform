package kz.rymbek.platform.common.core.design.foundation.preview.provider

/**
 * Provides enabled and disabled states.
 */
class EnabledStateProvider : BooleanPreviewParameterProvider(
    firstValue = true,
    firstLabel = "Enabled",
    secondLabel = "Disabled",
)
