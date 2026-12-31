package kz.rymbek.platform.common.core.design.foundation.components.dropdownmenu.base

import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.selected
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.tooling.preview.PreviewParameter
import kz.rymbek.platform.common.core.design.foundation.components.container.AppRow
import kz.rymbek.platform.common.core.design.foundation.components.divider.AppHorizontalDivider
import kz.rymbek.platform.common.core.design.foundation.components.dropdownmenu.AppDropdownMenuItem
import kz.rymbek.platform.common.core.design.foundation.components.icon.AppIcon
import kz.rymbek.platform.common.core.design.foundation.components.image.AppAsyncImage
import kz.rymbek.platform.common.core.design.foundation.components.text.AppText
import kz.rymbek.platform.common.core.design.foundation.constants.PlatformImageSize
import kz.rymbek.platform.common.core.design.foundation.constants.PlatformPaddings
import kz.rymbek.platform.common.core.design.foundation.icons.PlatformIcons
import kz.rymbek.platform.common.core.design.foundation.preview.annotation.ComponentPreviews
import kz.rymbek.platform.common.core.design.foundation.preview.provider.SelectedStateProvider

/** Строка меню и окна с поиском. Выбранная отмечена галочкой, под последней нет линии. */
@Composable
internal fun DropdownMenuRow(
    text: String,
    isSelected: Boolean,
    isLast: Boolean,
    onClick: () -> Unit,
    image: Any? = null,
) {
    AppDropdownMenuItem(
        text = {
            AppText(
                text = text,
                modifier = Modifier.padding(vertical = PlatformPaddings.default),
            )
        },
        onClick = onClick,
        modifier = Modifier.semantics { selected = isSelected },
        trailingIcon = if (isSelected || image != null) {
            {
                AppRow {
                    if (isSelected) {
                        AppIcon(
                            imageVector = PlatformIcons.FilledCheck,
                            contentDescription = null,
                        )
                    }
                    if (image != null) {
                        AppAsyncImage(
                            model = image,
                            modifier = Modifier.size(PlatformImageSize.lg),
                        )
                    }
                }
            }
        } else {
            null
        },
        contentPadding = ExposedDropdownMenuDefaults.ItemContentPadding,
    )
    if (!isLast) {
        AppHorizontalDivider(
            modifier = Modifier.padding(horizontal = PlatformPaddings.default),
        )
    }
}

@ComponentPreviews
@Composable
private fun DropdownMenuRowPreview(
    @PreviewParameter(SelectedStateProvider::class)
    selected: Boolean,
) {
    DropdownMenuRow(
        text = "Item",
        isSelected = selected,
        isLast = false,
        onClick = {},
    )
}
