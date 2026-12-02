package kz.rymbek.platform.common.core.design.compound.components.topappbar.collapsing

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.lazy.LazyListScope
import androidx.compose.foundation.lazy.LazyListState
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clipToBounds
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.LocalWindowInfo
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import kz.rymbek.platform.common.core.design.compound.components.topappbar.TopAppBarNavigationIcon
import kz.rymbek.platform.common.core.design.compound.components.topappbar.TopAppBarTitle
import kz.rymbek.platform.common.core.design.foundation.components.container.AppBox
import kz.rymbek.platform.common.core.design.foundation.components.image.AppAsyncImage
import kz.rymbek.platform.common.core.design.foundation.components.list.lazy.column.AppLazyColumn
import kz.rymbek.platform.common.core.design.foundation.components.progressindicator.AppLinearProgressIndicator
import kz.rymbek.platform.common.core.design.foundation.components.topappbar.AppTopAppBar
import kz.rymbek.platform.common.core.design.foundation.constants.PlatformAspectRatio

private const val HEADER_KEY = "collapsing_toolbar_header"
private const val LOADING_KEY = "collapsing_toolbar_loading"

/** Значения по умолчанию для [AppCollapsingToolbarLazy]. */
object CollapsingToolbarDefaults {

    /** Соотношение сторон шапки (ширина / высота), как в [Modifier.aspectRatio]. */
    const val AspectRatio = PlatformAspectRatio.PORTRAIT_POSTER

    /** Потолок высоты шапки в долях от высоты окна: не даёт постеру занять весь экран в ландшафте. */
    const val MaxHeightFraction = 0.6f

    /** Скорость постера относительно прокрутки: 1f — без параллакса, 0f — стоит на месте. */
    const val ParallaxFraction = 0.5f
}

/**
 * Список с шапкой-постером, которая сворачивается при прокрутке.
 *
 * Пока список не прокручен, постер виден целиком. При прокрутке он уезжает с параллаксом
 * и плавно исчезает, а когда шапка свернулась полностью, тулбар получает фон и показывает [title].
 *
 * @param imageModel модель изображения для Coil (URL, Uri и т. д.)
 * @param onNavigateBack нажатие на кнопку «назад»
 * @param title заголовок тулбара, виден только в свёрнутом состоянии
 * @param isLoading показывать ли индикатор загрузки под шапкой
 * @param aspectRatio соотношение сторон шапки (ширина / высота)
 * @param maxHeightFraction потолок высоты шапки в долях от высоты окна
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
    aspectRatio: Float = CollapsingToolbarDefaults.AspectRatio,
    maxHeightFraction: Float = CollapsingToolbarDefaults.MaxHeightFraction,
    parallaxFraction: Float = CollapsingToolbarDefaults.ParallaxFraction,
    lazyState: LazyListState = rememberLazyListState(),
    content: LazyListScope.() -> Unit
) {
    val headerHeight = rememberHeaderHeight(aspectRatio, maxHeightFraction)

    // Меняется один раз за весь скролл, поэтому рекомпозиции на каждом кадре нет.
    val isCollapsed by remember(lazyState) {
        derivedStateOf { lazyState.headerCollapsedFraction >= 1f }
    }

    AppBox(
        modifier = modifier.fillMaxSize(),
        content = {
            AppLazyColumn(
                modifier = Modifier.fillMaxSize(),
                state = lazyState,
                contentPadding = PaddingValues(0.dp),
                verticalArrangement = Arrangement.spacedBy(0.dp),
                content = {
                    item(key = HEADER_KEY, contentType = HEADER_KEY) {
                        CollapsingHeader(
                            imageModel = imageModel,
                            height = headerHeight,
                            parallaxFraction = parallaxFraction,
                            collapsedFraction = { lazyState.headerCollapsedFraction }
                        )
                    }

                    if (isLoading) {
                        item(key = LOADING_KEY, contentType = LOADING_KEY) {
                            AppLinearProgressIndicator(Modifier.fillMaxWidth())
                        }
                    }

                    content()
                }
            )

            // Рисуется после списка, значит лежит поверх него.
            CollapsingToolbar(
                title = title,
                isCollapsed = isCollapsed,
                onNavigateBack = onNavigateBack,
                actions = actions
            )
        }
    )
}

@Composable
private fun CollapsingHeader(
    imageModel: Any?,
    height: Dp,
    parallaxFraction: Float,
    collapsedFraction: () -> Float
) {
    AppBox(
        // clipToBounds: сдвинутый параллаксом постер не должен выходить за границы шапки
        // и просвечивать из-под контента.
        modifier = Modifier
            .fillMaxWidth()
            .height(height)
            .clipToBounds(),
        content = {
            AppAsyncImage(
                model = imageModel,
                modifier = Modifier
                    .fillMaxSize()
                    .graphicsLayer {
                        // Состояние читается здесь, в фазе отрисовки, а не в композиции.
                        val fraction = collapsedFraction()
                        alpha = 1f - fraction
                        // Шапка уезжает вверх вместе со списком на (size.height * fraction).
                        // Сдвигаем постер обратно, чтобы он двигался медленнее — это и есть параллакс.
                        translationY = size.height * fraction * (1f - parallaxFraction)
                    },
                contentScale = ContentScale.Crop,
            )
        }
    )
}

@Composable
private fun CollapsingToolbar(
    title: String,
    isCollapsed: Boolean,
    onNavigateBack: () -> Unit,
    actions: @Composable RowScope.() -> Unit
) {
    val surface = MaterialTheme.colorScheme.surface

    // Анимируем alpha того же цвета, а не переход от Color.Transparent: это чёрный с alpha = 0,
    // и по пути к surface цвет проходит через тёмные полупрозрачные оттенки.
    val containerColor by animateColorAsState(
        targetValue = if (isCollapsed) surface else surface.copy(alpha = 0f),
        label = "CollapsingToolbarContainerColor"
    )
    val titleAlpha by animateFloatAsState(
        targetValue = if (isCollapsed) 1f else 0f,
        label = "CollapsingToolbarTitleAlpha"
    )

    AppTopAppBar(
        title = {
            AppBox(
                modifier = Modifier.graphicsLayer { alpha = titleAlpha },
                content = { TopAppBarTitle(title) }
            )
        },
        navigationIcon = { TopAppBarNavigationIcon(onNavigateBack) },
        actions = actions,
        colors = TopAppBarDefaults.topAppBarColors(containerColor = containerColor)
    )
}

/** Высота шапки по соотношению сторон, но не больше [maxHeightFraction] высоты окна. */
@Composable
private fun rememberHeaderHeight(aspectRatio: Float, maxHeightFraction: Float): Dp {
    val windowSize = LocalWindowInfo.current.containerSize
    val density = LocalDensity.current

    return remember(windowSize, density, aspectRatio, maxHeightFraction) {
        val heightPx = minOf(
            windowSize.width / aspectRatio,
            windowSize.height * maxHeightFraction
        )
        with(density) { heightPx.toDp() }
    }
}

/**
 * Насколько свернулась шапка (первый item списка): 0f — видна целиком, 1f — ушла за экран.
 *
 * Считается по реально измеренным offset и size, поэтому не зависит от того, как высота шапки
 * была вычислена. Читать нужно в layout/draw-фазе или внутри derivedStateOf, не в композиции.
 */
private val LazyListState.headerCollapsedFraction: Float
    get() {
        // Доступно сразу, в том числе при восстановлении прокрутки до первого измерения.
        if (firstVisibleItemIndex > 0) return 1f

        val header = layoutInfo.visibleItemsInfo.firstOrNull()?.takeIf { it.size > 0 } ?: return 0f
        return (-header.offset / header.size.toFloat()).coerceIn(0f, 1f)
    }