package kz.rymbek.platform.common.feature.settings.theme.ui

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.selected
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import kotlinx.coroutines.launch
import kz.rymbek.platform.common.business.model.ui.enums.design.AppThemeBrand
import kz.rymbek.platform.common.business.model.ui.enums.design.ModeConfig
import kz.rymbek.platform.common.core.design.foundation.components.card.AppCard
import kz.rymbek.platform.common.core.design.foundation.components.container.AppBox
import kz.rymbek.platform.common.core.design.foundation.components.container.AppColumn
import kz.rymbek.platform.common.core.design.foundation.components.icon.AppIcon
import kz.rymbek.platform.common.core.design.foundation.components.list.lazy.row.AppLazyRow
import kz.rymbek.platform.common.core.design.foundation.components.segmentedbutton.AppSingleChoiceSegmentedButtonRow
import kz.rymbek.platform.common.core.design.foundation.components.text.AppText
import kz.rymbek.platform.common.core.design.foundation.constants.PlatformAspectRatio
import kz.rymbek.platform.common.core.design.foundation.constants.PlatformBorders
import kz.rymbek.platform.common.core.design.foundation.constants.PlatformElevations
import kz.rymbek.platform.common.core.design.foundation.constants.PlatformItemWidth
import kz.rymbek.platform.common.core.design.foundation.constants.PlatformPaddings
import kz.rymbek.platform.common.core.design.foundation.constants.PlatformSpacing
import kz.rymbek.platform.common.core.design.foundation.icons.PlatformIcons
import kz.rymbek.platform.common.core.design.foundation.theme.AppTheme
import kz.rymbek.platform.common.feature.settings.theme.viewmodel.event.SettingsThemeEvent
import kz.rymbek.platform.common.feature.settings.theme.viewmodel.state.SettingsThemeUiState

@Composable
internal fun SettingsThemeContent(
    scaffoldPadding: PaddingValues,
    uiState: SettingsThemeUiState,
    onEvent: (SettingsThemeEvent) -> Unit,
) {
    val listState = rememberLazyListState()
    val coroutineScope = rememberCoroutineScope()

    AppColumn(
        modifier = Modifier
            .fillMaxWidth()
            .verticalScroll(rememberScrollState())
            .padding(scaffoldPadding)
            .padding(vertical = PlatformPaddings.default),
        verticalArrangement = Arrangement.spacedBy(PlatformPaddings.default),
    ) {
        AppText(
            text = "Тема",
            modifier = Modifier.padding(horizontal = PlatformPaddings.default),
            style = MaterialTheme.typography.titleMedium,
        )
        AppSingleChoiceSegmentedButtonRow(
            items = ModeConfig.entries,
            selectedIndex = uiState.appData.modeConfig.ordinal,
            onItemSelected = { onEvent(SettingsThemeEvent.ModeConfigSelected(it)) },
            label = { modeConfig ->
                AppText(
                    text = modeConfig.label,
                    style = MaterialTheme.typography.bodyMedium,
                )
            },
            modifier = Modifier.padding(horizontal = PlatformPaddings.default),
        )
        AppLazyRow(
            state = listState,
            contentPadding = PaddingValues(horizontal = PlatformPaddings.default),
        ) {
            itemsIndexed(
                items = uiState.themes,
                key = { _, appThemeBrand -> appThemeBrand.name },
            ) { index, appThemeBrand ->
                ThemeItem(
                    appThemeBrand = appThemeBrand,
                    modeConfig = uiState.appData.modeConfig,
                    isSelected = appThemeBrand == uiState.appData.appThemeBrand,
                    onClick = {
                        onEvent(SettingsThemeEvent.ThemeBrandSelected(appThemeBrand))
                        coroutineScope.launch { listState.animateScrollToItem(index) }
                    },
                )
            }
        }
    }
}

/** Экран в миниатюре, нарисованный цветами самой темы. */
@Composable
private fun ThemeItem(
    appThemeBrand: AppThemeBrand,
    modeConfig: ModeConfig,
    isSelected: Boolean,
    onClick: () -> Unit,
) {
    AppTheme(
        modeConfig = modeConfig,
        appThemeBrand = appThemeBrand,
    ) {
        AppColumn(
            verticalArrangement = Arrangement.spacedBy(PlatformPaddings.element),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            AppCard(
                onClick = onClick,
                modifier = Modifier
                    .width(PlatformItemWidth.narrow)
                    .aspectRatio(PlatformAspectRatio.PORTRAIT_STORY)
                    .semantics {
                        contentDescription = appThemeBrand.title
                        selected = isSelected
                    },
                shape = MaterialTheme.shapes.medium,
                elevation = CardDefaults.cardElevation(PlatformElevations.default),
                border = if (isSelected) {
                    BorderStroke(
                        width = PlatformBorders.thick,
                        color = MaterialTheme.colorScheme.primary,
                    )
                } else {
                    null
                },
            ) {
                AppBox {
                    ThemePreview()
                    if (isSelected) {
                        AppIcon(
                            imageVector = PlatformIcons.FilledCheckCircle,
                            modifier = Modifier
                                .align(Alignment.TopEnd)
                                .padding(PlatformPaddings.default),
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.primary,
                        )
                    }
                }
            }
            AppText(
                text = appThemeBrand.title,
                style = MaterialTheme.typography.titleSmall,
            )
        }
    }
}

/** Четыре карточки списка, вторая с картинкой и двумя строками, нижняя панель и кнопка. */
@Composable
private fun ThemePreview() {
    val colorScheme = MaterialTheme.colorScheme

    Canvas(modifier = Modifier.fillMaxSize()) {
        repeat(4) { index ->
            drawBlock(
                color = colorScheme.surfaceVariant,
                left = 0.1f,
                top = 0.03f + 0.23f * index,
                width = 0.8f,
                height = 0.2f,
                cornerRadius = PlatformSpacing.space_3x,
            )
        }
        drawBlock(
            color = colorScheme.inversePrimary,
            left = 0.12f,
            top = 0.29f,
            width = 0.12f,
            height = 0.126f,
        )
        drawBlock(
            color = colorScheme.tertiary,
            left = 0.26f,
            top = 0.29f,
            width = 0.6f,
            height = 0.05f,
        )
        drawBlock(
            color = colorScheme.secondary,
            left = 0.26f,
            top = 0.37f,
            width = 0.6f,
            height = 0.05f,
        )
        drawBlock(
            color = colorScheme.surfaceContainer,
            left = 0f,
            top = 0.85f,
            width = 1f,
            height = 0.15f,
            cornerRadius = PlatformSpacing.space_0,
        )
        repeat(3) { index ->
            drawBlock(
                color = colorScheme.primary,
                left = 0.15f + 0.3f * index,
                top = 0.89f,
                width = 0.107f,
                height = 0.06f,
            )
        }
        drawBlock(
            color = colorScheme.primary,
            left = 0.75f,
            top = 0.72f,
            width = 0.107f,
            height = 0.06f,
        )
    }
}

/** Место и размер заданы долями от размера рисунка. */
private fun DrawScope.drawBlock(
    color: Color,
    left: Float,
    top: Float,
    width: Float,
    height: Float,
    cornerRadius: Dp = PlatformPaddings.element,
) {
    drawRoundRect(
        color = color,
        topLeft = Offset(
            x = size.width * left,
            y = size.height * top,
        ),
        size = Size(
            width = size.width * width,
            height = size.height * height,
        ),
        cornerRadius = CornerRadius(cornerRadius.toPx()),
    )
}

@Preview(showBackground = true)
@Composable
private fun SettingsThemeContentPreview() {
    AppTheme {
        SettingsThemeContent(
            scaffoldPadding = PaddingValues(),
            uiState = SettingsThemeUiState(),
            onEvent = {},
        )
    }
}
