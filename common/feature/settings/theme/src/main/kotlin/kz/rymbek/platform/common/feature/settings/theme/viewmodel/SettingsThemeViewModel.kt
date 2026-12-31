package kz.rymbek.platform.common.feature.settings.theme.viewmodel

import kz.rymbek.platform.common.base.feature.viewmodel.SimpleMviViewModel
import kz.rymbek.platform.common.business.data.app.interfaces.AppRepositoryInterface
import kz.rymbek.platform.common.business.model.ui.enums.design.AppThemeBrand
import kz.rymbek.platform.common.business.model.ui.enums.design.ModeConfig
import kz.rymbek.platform.common.feature.settings.theme.viewmodel.event.SettingsThemeEvent
import kz.rymbek.platform.common.feature.settings.theme.viewmodel.event.SettingsThemeSideEffect
import kz.rymbek.platform.common.feature.settings.theme.viewmodel.state.SettingsThemeUiState
import org.koin.core.annotation.KoinViewModel
import org.orbitmvi.orbit.syntax.Syntax

@KoinViewModel
internal class SettingsThemeViewModel(
    private val appRepository: AppRepositoryInterface,
) : SimpleMviViewModel<SettingsThemeUiState, SettingsThemeEvent, SettingsThemeSideEffect>(
    initialState = SettingsThemeUiState(),
) {
    override fun onEvent(event: SettingsThemeEvent) {
        when (event) {
            is SettingsThemeEvent.ModeConfigSelected -> saveModeConfig(event.modeConfig)
            is SettingsThemeEvent.ThemeBrandSelected -> saveThemeBrand(event.appThemeBrand)
        }
    }

    override suspend fun Syntax<SettingsThemeUiState, SettingsThemeSideEffect>.onCreate() {
        observeSettings()
    }

    private suspend fun observeSettings() = subIntent {
        appRepository.getSettings().collect { appData ->
            reduce { state.copy(appData = appData) }
        }
    }

    private fun saveModeConfig(modeConfig: ModeConfig) = intent {
        appRepository.setModeConfig(modeConfig)
    }

    private fun saveThemeBrand(appThemeBrand: AppThemeBrand) = intent {
        appRepository.setThemeBrand(appThemeBrand)
    }
}
