package kz.rymbek.platform.common.core.design.foundation.components.carousel

import androidx.compose.foundation.gestures.TargetedFlingBehavior
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.carousel.CarouselDefaults
import androidx.compose.material3.carousel.CarouselItemScope
import androidx.compose.material3.carousel.CarouselState
import androidx.compose.material3.carousel.HorizontalUncontainedCarousel
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.Dp
import kz.rymbek.platform.common.core.design.foundation.components.surface.AppSurface
import kz.rymbek.platform.common.core.design.foundation.components.text.AppText
import kz.rymbek.platform.common.core.design.foundation.constants.PlatformImageSize
import kz.rymbek.platform.common.core.design.foundation.constants.PlatformItemWidth
import kz.rymbek.platform.common.core.design.foundation.constants.PlatformPaddings
import kz.rymbek.platform.common.core.design.foundation.preview.annotation.ComponentPreviews

@Composable
fun AppHorizontalUncontainedCarousel(
    state: CarouselState,
    itemWidth: Dp,
    modifier: Modifier = Modifier,
    itemSpacing: Dp = CarouselDefaults.ItemSpacing,
    flingBehavior: TargetedFlingBehavior = CarouselDefaults.noSnapFlingBehavior(),
    userScrollEnabled: Boolean = true,
    contentPadding: PaddingValues = CarouselDefaults.ContentPadding,
    content: @Composable CarouselItemScope.(itemIndex: Int) -> Unit,
) {
    HorizontalUncontainedCarousel(
        modifier = modifier,
        state = state,
        itemWidth = itemWidth,
        itemSpacing = itemSpacing,
        flingBehavior = flingBehavior,
        userScrollEnabled = userScrollEnabled,
        contentPadding = contentPadding,
        content = content,
    )
}

@ComponentPreviews
@Composable
private fun AppHorizontalUncontainedCarouselPreview() {
    AppHorizontalUncontainedCarousel(
        state = rememberCarouselStateCustom(itemCount = 5),
        itemWidth = PlatformItemWidth.narrow,
    ) { itemIndex ->
        AppSurface(
            modifier = Modifier
                .fillMaxWidth()
                .height(PlatformImageSize.xl)
                .maskClip(MaterialTheme.shapes.extraLarge),
            color = MaterialTheme.colorScheme.primaryContainer,
        ) {
            AppText(
                text = "Item ${itemIndex + 1}",
                modifier = Modifier.padding(PlatformPaddings.section),
            )
        }
    }
}
