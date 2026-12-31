package kz.rymbek.platform.common.feature.settings.theme.viewmodel.event

internal sealed interface SettingsThemeSideEffect {
    data object NavigateBack : SettingsThemeSideEffect
}
