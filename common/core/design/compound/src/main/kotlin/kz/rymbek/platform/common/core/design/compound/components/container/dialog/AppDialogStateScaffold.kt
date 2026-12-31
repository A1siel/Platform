package kz.rymbek.platform.common.core.design.compound.components.container.dialog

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
fun AppDialogStateScaffold(
    resultFlow: ResultFlow<*>,
    modifier: Modifier = Modifier,
    message: String? = null,
    topBar: @Composable (() -> Unit) = {},
    bottomBar: @Composable () -> Unit = {},
    appSnackbarState: AppSnackbarState = rememberAppSnackbarState(),
    snackbarActionLabel: String? = null,
    onSnackbarActionClick: () -> Unit = {},
    floatingActionButton: @Composable (() -> Unit) = {},
    floatingActionButtonPosition: FabPosition = FabPosition.End,
    containerColor: Color = Color.Transparent,
    contentColor: Color = contentColorFor(containerColor),
    contentWindowInsets: WindowInsets = ScaffoldDefaults.contentWindowInsets,
    content: @Composable ((PaddingValues) -> Unit),
) {
    BaseAppDialogStateScaffold(
        state = resultFlow,
        modifier = modifier,
        message = message,
        topBar = topBar,
        bottomBar = bottomBar,
        appSnackbarState = appSnackbarState,
        snackbarActionLabel = snackbarActionLabel,
        onSnackbarActionClick = onSnackbarActionClick,
        floatingActionButton = floatingActionButton,
        floatingActionButtonPosition = floatingActionButtonPosition,
        containerColor = containerColor,
        contentColor = contentColor,
        contentWindowInsets = contentWindowInsets,
        content = content,
    )
}

@Composable
fun AppDialogStateScaffold(
    resultFlows: List<ResultFlow<*>>,
    modifier: Modifier = Modifier,
    message: String? = null,
    topBar: @Composable (() -> Unit) = {},
    bottomBar: @Composable () -> Unit = {},
    appSnackbarState: AppSnackbarState = rememberAppSnackbarState(),
    snackbarActionLabel: String? = null,
    onSnackbarActionClick: () -> Unit = {},
    floatingActionButton: @Composable (() -> Unit) = {},
    floatingActionButtonPosition: FabPosition = FabPosition.End,
    containerColor: Color = Color.Transparent,
    contentColor: Color = contentColorFor(containerColor),
    contentWindowInsets: WindowInsets = ScaffoldDefaults.contentWindowInsets,
    content: @Composable ((PaddingValues) -> Unit),
) {
    BaseAppDialogStateScaffold(
        state = resultFlows.combineStatus(),
        modifier = modifier,
        message = message,
        topBar = topBar,
        bottomBar = bottomBar,
        appSnackbarState = appSnackbarState,
        snackbarActionLabel = snackbarActionLabel,
        onSnackbarActionClick = onSnackbarActionClick,
        floatingActionButton = floatingActionButton,
        floatingActionButtonPosition = floatingActionButtonPosition,
        containerColor = containerColor,
        contentColor = contentColor,
        contentWindowInsets = contentWindowInsets,
        content = content,
    )
}

@Composable
fun AppDialogStateScaffold(
    vararg resultFlows: ResultFlow<*>,
    modifier: Modifier = Modifier,
    message: String? = null,
    topBar: @Composable (() -> Unit) = {},
    bottomBar: @Composable () -> Unit = {},
    appSnackbarState: AppSnackbarState = rememberAppSnackbarState(),
    snackbarActionLabel: String? = null,
    onSnackbarActionClick: () -> Unit = {},
    floatingActionButton: @Composable (() -> Unit) = {},
    floatingActionButtonPosition: FabPosition = FabPosition.End,
    containerColor: Color = Color.Transparent,
    contentColor: Color = contentColorFor(containerColor),
    contentWindowInsets: WindowInsets = ScaffoldDefaults.contentWindowInsets,
    content: @Composable ((PaddingValues) -> Unit),
) {
    val combined = remember(resultFlows) {
        resultFlows.toList().combineStatus()
    }

    BaseAppDialogStateScaffold(
        state = combined,
        modifier = modifier,
        message = message,
        topBar = topBar,
        bottomBar = bottomBar,
        appSnackbarState = appSnackbarState,
        snackbarActionLabel = snackbarActionLabel,
        onSnackbarActionClick = onSnackbarActionClick,
        floatingActionButton = floatingActionButton,
        floatingActionButtonPosition = floatingActionButtonPosition,
        containerColor = containerColor,
        contentColor = contentColor,
        contentWindowInsets = contentWindowInsets,
        content = content,
    )
}

@ScreenPreviews
@Composable
private fun AppDialogStateScaffoldPreview() {
    AppDialogStateScaffold(
        resultFlow = ResultFlow.Loading,
        message = "Loading",
        topBar = { AppTopAppBar(title = { TopAppBarTitle(text = "Title") }) },
    ) { scaffoldPadding ->
        AppText(
            text = "Content",
            modifier = Modifier
                .padding(scaffoldPadding)
                .padding(PlatformPaddings.section),
        )
    }
}
