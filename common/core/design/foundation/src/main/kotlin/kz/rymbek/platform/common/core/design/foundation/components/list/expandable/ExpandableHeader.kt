package kz.rymbek.platform.common.core.design.foundation.components.list.expandable

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.PreviewParameter
import kz.rymbek.platform.common.core.design.foundation.components.container.AppRow
import kz.rymbek.platform.common.core.design.foundation.components.icon.AppIcon
import kz.rymbek.platform.common.core.design.foundation.components.text.AppText
import kz.rymbek.platform.common.core.design.foundation.constants.PlatformIconSize
import kz.rymbek.platform.common.core.design.foundation.constants.PlatformPaddings
import kz.rymbek.platform.common.core.design.foundation.icons.PlatformIcons
import kz.rymbek.platform.common.core.design.foundation.preview.annotation.ComponentPreviews
import kz.rymbek.platform.common.core.design.foundation.preview.provider.ExpandedStateProvider

@Composable
fun ExpandableHeader(
    title: String,
    isExpanded: Boolean,
    onClick: () -> Unit,
) {
    AppRow(
        modifier = Modifier
            .background(MaterialTheme.colorScheme.background)
            .clickable(onClick = onClick),
    ) {
        AppIcon(
            imageVector = if (isExpanded) {
                PlatformIcons.FilledExpandLess
            } else {
                PlatformIcons.FilledExpandMore
            },
            modifier = Modifier.size(PlatformIconSize.xxl),
            contentDescription = if (isExpanded) "Свернуть" else "Развернуть",
        )
        AppText(
            text = title,
            modifier = Modifier
                .padding(vertical = PlatformPaddings.section)
                .weight(1f),
            color = MaterialTheme.colorScheme.primary,
            style = MaterialTheme.typography.titleMedium,
        )
    }
}

@ComponentPreviews
@Composable
private fun ExpandableHeaderPreview(
    @PreviewParameter(ExpandedStateProvider::class)
    expanded: Boolean,
) {
    ExpandableHeader(
        title = "Group",
        isExpanded = expanded,
        onClick = {},
    )
}
