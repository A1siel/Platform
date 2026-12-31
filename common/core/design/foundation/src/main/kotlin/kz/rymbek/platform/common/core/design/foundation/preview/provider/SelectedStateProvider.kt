package kz.rymbek.platform.common.core.design.foundation.preview.provider

/**
 * Provides unselected and selected states.
 */
class SelectedStateProvider : BooleanPreviewParameterProvider(
    firstValue = false,
    firstLabel = "Unselected",
    secondLabel = "Selected",
)
