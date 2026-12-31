package kz.rymbek.platform.common.core.design.compound.components.topappbar.collapsing

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.lazy.LazyListItemInfo
import androidx.compose.foundation.lazy.LazyListScope
import androidx.compose.foundation.lazy.LazyListState
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.Stable
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clipToBounds
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.layout.onSizeChanged
import androidx.compose.ui.tooling.preview.PreviewParameter
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import kz.rymbek.platform.common.core.design.compound.components.topappbar.TopAppBarNavigationIcon
import kz.rymbek.platform.common.core.design.compound.components.topappbar.TopAppBarTitle
import kz.rymbek.platform.common.core.design.foundation.components.appbar.AppTopAppBar
import kz.rymbek.platform.common.core.design.foundation.components.container.AppBox
import kz.rymbek.platform.common.core.design.foundation.components.image.AppAsyncImage
import kz.rymbek.platform.common.core.design.foundation.components.list.lazy.column.AppLazyColumn
import kz.rymbek.platform.common.core.design.foundation.components.listitem.AppListItem
import kz.rymbek.platform.common.core.design.foundation.components.listitem.base.ListItemContent
import kz.rymbek.platform.common.core.design.foundation.components.progressindicator.AppLinearProgressIndicator
import kz.rymbek.platform.common.core.design.foundation.constants.PlatformAspectRatio
import kz.rymbek.platform.common.core.design.foundation.preview.annotation.ScreenPreviews
import kz.rymbek.platform.common.core.design.foundation.preview.provider.ExpandedStateProvider

private const val HEADER_KEY = "collapsing_toolbar_header"
private const val LOADING_KEY = "collapsing_toolbar_loading"

/** Затемнение под иконками тулбара, пока они лежат на постере. */
private const val SCRIM_ALPHA = 0.4f

/**
 * Доля сворачивания, с которой иконки перекрашиваются из белого в цвет поверхности:
 * постер к этому моменту выцвел наполовину, и на светлой теме белые иконки уже теряются на фоне.
 */
private const val CONTENT_SWITCH_FRACTION = 0.5f

/** Значения по умолчанию для [AppCollapsingToolbarLazy]. */
object CollapsingToolbarDefaults {

    /** Соотношение сторон шапки (ширина / высота), как в [Modifier.aspectRatio]. */
    const val ASPECT_RATIO = PlatformAspectRatio.PORTRAIT_POSTER_7_10

    /** Потолок высоты шапки в долях от высоты окна: не даёт постеру занять весь экран в ландшафте. */
    const val MAX_HEIGHT_FRACTION = 0.7f

    /** Скорость постера относительно прокрутки: 1f — без параллакса, 0f — стоит на месте. */
    const val PARALLAX_FRACTION = 0.5f
}

/**
 * Список с шапкой-постером, которая сворачивается при прокрутке.
 *
 * Пока список не прокручен, постер виден целиком, а иконки тулбара лежат поверх него. При прокрутке
 * постер уезжает с параллаксом и исчезает; когда шапка дошла до тулбара, тулбар получает фон и [title].
 *
 * Размер шапки берётся из ограничений самого компонента, а не из размера окна.
 *
 * @param imageModel модель изображения для Coil (URL, Uri и т. д.)
 * @param onNavigateBack нажатие на кнопку «назад»
 * @param title заголовок тулбара, виден только в свёрнутом состоянии
 * @param isLoading показывать ли индикатор загрузки под шапкой
 * @param aspectRatio соотношение сторон шапки (ширина / высота)
 * @param maxHeightFraction потолок высоты шапки в долях от высоты компонента, в диапазоне (0, 1]
 * @param parallaxFraction скорость постера относительно прокрутки: 1f — без параллакса, 0f — неподвижен
 * @param lazyState состояние списка; его можно поднять наружу, чтобы управлять прокруткой
 * @param content содержимое списка, которое идёт под шапкой
 */
@Composable
fun AppCollapsingToolbarLazy(
    imageModel: Any?,
    onNavigateBack: () -> Unit,
    modifier: Modifier = Modifier,
    title: String = "",
    actions: @Composable RowScope.() -> Unit = {},
    isLoading: Boolean = false,
    aspectRatio: Float = CollapsingToolbarDefaults.ASPECT_RATIO,
    maxHeightFraction: Float = CollapsingToolbarDefaults.MAX_HEIGHT_FRACTION,
    parallaxFraction: Float = CollapsingToolbarDefaults.PARALLAX_FRACTION,
    lazyState: LazyListState = rememberLazyListState(),
    content: LazyListScope.() -> Unit,
) {
    require(aspectRatio.isFinite() && aspectRatio > 0f) { "aspectRatio must be positive: $aspectRatio" }
    require(maxHeightFraction > 0f && maxHeightFraction <= 1f) {
        "maxHeightFraction must be in (0, 1]: $maxHeightFraction"
    }
    require(parallaxFraction in 0f..1f) { "parallaxFraction must be in [0, 1]: $parallaxFraction" }

    val state = remember(lazyState) { HeaderCollapseState(lazyState) }

    BoxWithConstraints(modifier = modifier.fillMaxSize()) {
        val headerHeight = minOf(maxWidth / aspectRatio, maxHeight * maxHeightFraction)

        AppLazyColumn(
            modifier = Modifier.fillMaxSize(),
            state = lazyState,
            contentPadding = PaddingValues(0.dp),
            verticalArrangement = Arrangement.spacedBy(0.dp),
        ) {
            item(key = HEADER_KEY, contentType = HEADER_KEY) {
                CollapsingHeader(
                    imageModel = imageModel,
                    height = headerHeight,
                    parallaxFraction = parallaxFraction,
                    state = state,
                )
            }

            if (isLoading) {
                item(key = LOADING_KEY, contentType = LOADING_KEY) {
                    AppLinearProgressIndicator(Modifier.fillMaxWidth())
                }
            }

            content()
        }

        // Рисуется после списка, значит лежит поверх него.
        CollapsingToolbar(
            title = title,
            state = state,
            onNavigateBack = onNavigateBack,
            actions = actions,
        )
    }
}

@Composable
private fun CollapsingHeader(
    imageModel: Any?,
    height: Dp,
    parallaxFraction: Float,
    state: HeaderCollapseState,
) {
    AppBox(
        // clipToBounds: сдвинутый параллаксом постер не должен выходить за границы шапки
        // и просвечивать из-под контента.
        modifier = Modifier
            .fillMaxWidth()
            .height(height)
            .clipToBounds(),
    ) {
        AppAsyncImage(
            model = imageModel,
            modifier = Modifier
                .fillMaxSize()
                .graphicsLayer {
                    // Состояние читается здесь, в фазе отрисовки, а не в композиции.
                    alpha = 1f - state.fraction
                    // Шапка уезжает вверх вместе со списком на scrolledPx. Сдвигаем постер обратно
                    // на долю этого пути, чтобы он двигался медленнее: это и есть параллакс.
                    // Берём реальный сдвиг в пикселях, а не fraction: у fraction свой диапазон.
                    translationY = state.scrolledPx * (1f - parallaxFraction)
                },
            // Fit (дефолт Coil) оставляет пустые поля по бокам, если пропорции картинки
            // и шапки не совпадают. Crop заполняет шапку целиком, TopCenter не режет верх постера.
            contentScale = ContentScale.Crop,
            alignment = Alignment.TopCenter,
        )
    }
}

@Composable
private fun CollapsingToolbar(
    title: String,
    state: HeaderCollapseState,
    onNavigateBack: () -> Unit,
    actions: @Composable RowScope.() -> Unit,
) {
    val surface = MaterialTheme.colorScheme.surface
    val onSurface = MaterialTheme.colorScheme.onSurface

    // Одна анимированная величина на фон и заголовок. Читается в draw/layer-фазе, без рекомпозиции.
    val collapseAlpha by animateFloatAsState(
        targetValue = if (state.isCollapsed) 1f else 0f,
        label = "CollapsingToolbarAlpha",
    )
    // Оба цвета непрозрачные, поэтому переход между ними не проходит через тёмные оттенки.
    val contentColor by animateColorAsState(
        targetValue = if (state.isPosterFaded) onSurface else Color.White,
        label = "CollapsingToolbarContentColor",
    )
    val scrim = remember {
        Brush.verticalGradient(listOf(Color.Black.copy(alpha = SCRIM_ALPHA), Color.Transparent))
    }

    AppTopAppBar(
        modifier = Modifier
            .onSizeChanged { state.toolbarHeightPx = it.height }
            .drawBehind {
                // Scrim прибит к тулбару, а не к шапке: он не уезжает при прокрутке
                // и угасает вместе с постером.
                drawRect(brush = scrim, alpha = 1f - state.fraction)
                drawRect(color = surface, alpha = collapseAlpha)
            },
        title = {
            AppBox(modifier = Modifier.graphicsLayer { alpha = collapseAlpha }) {
                TopAppBarTitle(title)
            }
        },
        navigationIcon = { TopAppBarNavigationIcon(onNavigateBack) },
        actions = actions,
        colors = TopAppBarDefaults.topAppBarColors(
            containerColor = Color.Transparent,
            scrolledContainerColor = Color.Transparent,
            navigationIconContentColor = contentColor,
            titleContentColor = contentColor,
            actionIconContentColor = contentColor,
        ),
    )
}

/**
 * Связывает прокрутку списка с шапкой (по смыслу близко к `TopAppBarState` из Material3).
 *
 * Шапка считается свёрнутой, когда её нижний край дошёл до нижней границы тулбара, а не когда она
 * целиком ушла за экран: иначе последние ~100 dp контент едет под ещё прозрачным тулбаром.
 *
 * [fraction] и [scrolledPx] читать только в layout/draw-фазе (graphicsLayer, drawBehind).
 * В композиции использовать [isCollapsed] и [isPosterFaded]: они меняются один раз за весь скролл.
 */
@Stable
private class HeaderCollapseState(private val listState: LazyListState) {

    /** Высота тулбара вместе со статус-баром, px. Заполняется после первого измерения. */
    var toolbarHeightPx by mutableIntStateOf(0)

    private val headerInfo: LazyListItemInfo?
        get() = listState.layoutInfo.visibleItemsInfo.firstOrNull { it.index == 0 }

    /** Сколько пикселей шапки уже ушло за верх экрана. */
    val scrolledPx: Float
        get() = headerInfo?.let { (-it.offset).coerceAtLeast(0).toFloat() } ?: 0f

    /** 0f — шапка видна целиком, 1f — дошла до тулбара. */
    val fraction: Float
        get() {
            // Доступно сразу, в том числе при восстановлении прокрутки до первого измерения.
            if (listState.firstVisibleItemIndex > 0) return 1f

            val header = headerInfo?.takeIf { it.size > 0 } ?: return 0f
            val range = (header.size - toolbarHeightPx).coerceAtLeast(1)
            return (-header.offset / range.toFloat()).coerceIn(0f, 1f)
        }

    /** Шапка свёрнута: тулбар получает фон и заголовок. */
    val isCollapsed: Boolean by derivedStateOf { fraction >= 1f }

    /** Постер выцвел наполовину: иконки пора перекрашивать из белого в цвет поверхности. */
    val isPosterFaded: Boolean by derivedStateOf { fraction >= CONTENT_SWITCH_FRACTION }
}

@ScreenPreviews
@Composable
private fun AppCollapsingToolbarLazyPreview(
    @PreviewParameter(ExpandedStateProvider::class)
    expanded: Boolean,
) {
    AppCollapsingToolbarLazy(
        imageModel = "photo",
        onNavigateBack = {},
        title = "Title",
        lazyState = rememberLazyListState(
            initialFirstVisibleItemIndex = if (expanded) 0 else 1,
        ),
    ) {
        items(20) { index ->
            AppListItem {
                ListItemContent(text = "Item ${index + 1}")
            }
        }
    }
}
