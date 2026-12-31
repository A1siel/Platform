package kz.rymbek.platform.common.core.design.compound.components.container.regular

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.FabPosition
import androidx.compose.material3.ScaffoldDefaults
import androidx.compose.material3.contentColorFor
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import kz.rymbek.platform.common.core.architecture.ResultFlow
import kz.rymbek.platform.common.core.architecture.combineStatus
import kz.rymbek.platform.common.core.design.compound.components.topappbar.TopAppBarTitle
import kz.rymbek.platform.common.core.design.foundation.components.appbar.AppTopAppBar
import kz.rymbek.platform.common.core.design.foundation.components.snackbar.AppSnackbarState
import kz.rymbek.platform.common.core.design.foundation.components.snackbar.rememberAppSnackbarState
import kz.rymbek.platform.common.core.design.foundation.components.text.AppText
import kz.rymbek.platform.common.core.design.foundation.constants.PlatformPaddings
import kz.rymbek.platform.common.core.design.foundation.preview.annotation.ScreenPreviews

@Composable
fun <T> AppStateScaffold(
    remote: ResultFlow<*>,
    modifier: Modifier = Modifier,
    local: ResultFlow<T> = ResultFlow.Initial,
    topBar: @Composable () -> Unit = {},
    bottomBar: @Composable () -> Unit = {},
    appSnackbarState: AppSnackbarState = rememberAppSnackbarState(),
    onSnackbarClick: () -> Unit = {},
    floatingActionButton: @Composable (() -> Unit) = {},
    floatingActionButtonPosition: FabPosition = FabPosition.End,
    containerColor: Color = Color.Transparent,
    contentColor: Color = contentColorFor(containerColor),
    contentWindowInsets: WindowInsets = ScaffoldDefaults.contentWindowInsets,
    content: @Composable (PaddingValues, T) -> Unit,
) {
    BaseAppStateScaffold(
        remote = remote,
        local = local,
        modifier = modifier,
        topBar = topBar,
        bottomBar = bottomBar,
        onSnackbarClick = onSnackbarClick,
        floatingActionButton = floatingActionButton,
        floatingActionButtonPosition = floatingActionButtonPosition,
        containerColor = containerColor,
        contentColor = contentColor,
        contentWindowInsets = contentWindowInsets,
        content = content,
        appSnackbarState = appSnackbarState,
    )
}

@Composable
fun <T> AppStateScaffold(
    remote: List<ResultFlow<*>>,
    modifier: Modifier = Modifier,
    local: ResultFlow<T> = ResultFlow.Initial,
    topBar: @Composable () -> Unit = {},
    bottomBar: @Composable () -> Unit = {},
    appSnackbarState: AppSnackbarState = rememberAppSnackbarState(),
    onActionClick: () -> Unit = {},
    floatingActionButton: @Composable (() -> Unit) = {},
    floatingActionButtonPosition: FabPosition = FabPosition.End,
    containerColor: Color = Color.Transparent,
    contentColor: Color = contentColorFor(containerColor),
    contentWindowInsets: WindowInsets = ScaffoldDefaults.contentWindowInsets,
    content: @Composable (PaddingValues, T) -> Unit,
) {
    val combinedRemote = remember(remote) {
        remote.combineStatus()
    }

    BaseAppStateScaffold(
        remote = combinedRemote,
        local = local,
        modifier = modifier,
        topBar = topBar,
        bottomBar = bottomBar,
        onSnackbarClick = onActionClick,
        floatingActionButton = floatingActionButton,
        floatingActionButtonPosition = floatingActionButtonPosition,
        containerColor = containerColor,
        contentColor = contentColor,
        contentWindowInsets = contentWindowInsets,
        content = content,
        appSnackbarState = appSnackbarState,
    )
}

@Composable
fun <T> AppStateScaffold(
    vararg remote: ResultFlow<*>,
    modifier: Modifier = Modifier,
    local: ResultFlow<T> = ResultFlow.Initial,
    topBar: @Composable () -> Unit = {},
    bottomBar: @Composable () -> Unit = {},
    appSnackbarState: AppSnackbarState = rememberAppSnackbarState(),
    onActionClick: () -> Unit = {},
    floatingActionButton: @Composable (() -> Unit) = {},
    floatingActionButtonPosition: FabPosition = FabPosition.End,
    containerColor: Color = Color.Transparent,
    contentColor: Color = contentColorFor(containerColor),
    contentWindowInsets: WindowInsets = ScaffoldDefaults.contentWindowInsets,
    content: @Composable (PaddingValues, T) -> Unit,
) {
    val combinedRemote = remember(remote) {
        remote.toList().combineStatus()
    }

    BaseAppStateScaffold(
        remote = combinedRemote,
        local = local,
        modifier = modifier,
        topBar = topBar,
        bottomBar = bottomBar,
        onSnackbarClick = onActionClick,
        floatingActionButton = floatingActionButton,
        floatingActionButtonPosition = floatingActionButtonPosition,
        containerColor = containerColor,
        contentColor = contentColor,
        contentWindowInsets = contentWindowInsets,
        content = content,
        appSnackbarState = appSnackbarState,
    )
}

@ScreenPreviews
@Composable
private fun AppStateScaffoldPreview() {
    AppStateScaffold(
        remote = ResultFlow.Loading,
        local = ResultFlow.Success(data = "Content"),
        topBar = { AppTopAppBar(title = { TopAppBarTitle(text = "Title") }) },
    ) { scaffoldPadding, data ->
        AppText(
            text = data,
            modifier = Modifier
                .padding(scaffoldPadding)
                .padding(PlatformPaddings.section),
        )
    }
}
