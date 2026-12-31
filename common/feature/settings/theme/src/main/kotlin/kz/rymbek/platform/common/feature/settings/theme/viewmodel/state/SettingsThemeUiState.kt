package kz.rymbek.platform.common.feature.settings.theme.viewmodel.state

import kz.rymbek.platform.common.business.model.ui.enums.design.AppThemeBrand
import kz.rymbek.platform.common.business.model.ui.models.AppData
import kz.rymbek.platform.common.core.design.foundation.theme.supportsDynamicTheming

internal data class SettingsThemeUiState(
    val appData: AppData = AppData(),
) {
    /** Динамическая тема берёт цвета обоев, до Android 12 система их не отдаёт. */
    val themes: List<AppThemeBrand>
        get() = AppThemeBrand.entries.filter {
            it != AppThemeBrand.DYNAMIC || supportsDynamicTheming()
        }
}
