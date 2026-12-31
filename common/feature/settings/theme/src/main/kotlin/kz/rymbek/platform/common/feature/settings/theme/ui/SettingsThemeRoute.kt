package kz.rymbek.platform.common.feature.settings.theme.ui

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import kz.rymbek.platform.common.feature.settings.theme.viewmodel.SettingsThemeViewModel
import kz.rymbek.platform.common.feature.settings.theme.viewmodel.event.SettingsThemeSideEffect
import org.orbitmvi.orbit.compose.collectAsState
import org.orbitmvi.orbit.compose.collectSideEffect

@Composable
internal fun SettingsThemeRoute(
    onNavigateBack: () -> Unit,
    viewModel: SettingsThemeViewModel,
) {
    val uiState by viewModel.collectAsState()

    viewModel.collectSideEffect { sideEffect ->
        when (sideEffect) {
            SettingsThemeSideEffect.NavigateBack -> onNavigateBack()
        }
    }

    SettingsThemeScreen(
        uiState = uiState,
        onEvent = viewModel::onEvent,
        onSideEffect = viewModel::onSideEffect,
    )
}
