package kz.rymbek.platform.common.core.design.foundation.components.appbar

import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.material3.AppBarMenuState
import androidx.compose.material3.AppBarOverflowIndicator
import androidx.compose.material3.IconButtonColors
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Shape

@Composable
fun AppAppBarOverflowIndicator(
    menuState: AppBarMenuState,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    shape: Shape = IconButtonDefaults.standardShape,
    colors: IconButtonColors = IconButtonDefaults.iconButtonColors(),
    interactionSource: MutableInteractionSource? = null,
) {
    AppBarOverflowIndicator(
        menuState = menuState,
        modifier = modifier,
        enabled = enabled,
        shape = shape,
        colors = colors,
        interactionSource = interactionSource,
    )
}
