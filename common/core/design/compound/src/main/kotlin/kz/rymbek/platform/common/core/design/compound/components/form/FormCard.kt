package kz.rymbek.platform.common.core.design.compound.components.form

import androidx.compose.foundation.ScrollState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import kz.rymbek.platform.common.core.design.foundation.components.card.AppElevatedCard
import kz.rymbek.platform.common.core.design.foundation.components.container.AppColumn
import kz.rymbek.platform.common.core.design.foundation.constants.PlatformPaddings

/** Прокручиваемая карточка с полями формы. Отступ от каркаса передаёт экран через [modifier]. */
@Composable
fun FormCard(
    modifier: Modifier = Modifier,
    scrollState: ScrollState = rememberScrollState(),
    content: @Composable ColumnScope.() -> Unit,
) {
    AppElevatedCard(
        modifier = modifier
            .padding(PlatformPaddings.element)
            .verticalScroll(scrollState),
    ) {
        AppColumn(
            modifier = Modifier.padding(PlatformPaddings.default),
            verticalArrangement = Arrangement.spacedBy(PlatformPaddings.default),
            content = content,
        )
    }
}
