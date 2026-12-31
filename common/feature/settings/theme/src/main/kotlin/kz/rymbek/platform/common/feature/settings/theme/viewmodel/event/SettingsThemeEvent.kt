package kz.rymbek.platform.common.feature.settings.theme.viewmodel.event

import kz.rymbek.platform.common.business.model.ui.enums.design.AppThemeBrand
import kz.rymbek.platform.common.business.model.ui.enums.design.ModeConfig

internal sealed interface SettingsThemeEvent {
    data class ModeConfigSelected(val modeConfig: ModeConfig) : SettingsThemeEvent
    data class ThemeBrandSelected(val appThemeBrand: AppThemeBrand) : SettingsThemeEvent
}
