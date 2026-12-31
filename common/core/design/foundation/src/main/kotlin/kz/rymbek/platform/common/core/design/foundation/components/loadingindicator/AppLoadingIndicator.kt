package kz.rymbek.platform.common.core.design.foundation.components.loadingindicator

import androidx.compose.material3.ExperimentalMaterial3ExpressiveApi
import androidx.compose.material3.LoadingIndicator
import androidx.compose.material3.LoadingIndicatorDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.graphics.shapes.RoundedPolygon
import kz.rymbek.platform.common.core.design.foundation.preview.annotation.ComponentPreviews

@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Composable
fun AppLoadingIndicator(
    progress: () -> Float,
    modifier: Modifier = Modifier,
    color: Color = LoadingIndicatorDefaults.indicatorColor,
    polygons: List<RoundedPolygon> = LoadingIndicatorDefaults.DeterminateIndicatorPolygons,
) {
    LoadingIndicator(
        progress = progress,
        modifier = modifier,
        color = color,
        polygons = polygons,
    )
}

@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Composable
fun AppLoadingIndicator(
    modifier: Modifier = Modifier,
    color: Color = LoadingIndicatorDefaults.indicatorColor,
    polygons: List<RoundedPolygon> = LoadingIndicatorDefaults.IndeterminateIndicatorPolygons,
) {
    LoadingIndicator(
        modifier = modifier,
        color = color,
        polygons = polygons,
    )
}

@ComponentPreviews
@Composable
private fun AppLoadingIndicatorPreview() {
    AppLoadingIndicator()
}

@ComponentPreviews
@Composable
private fun AppLoadingIndicatorProgressPreview() {
    AppLoadingIndicator(progress = { 0.7f })
}
