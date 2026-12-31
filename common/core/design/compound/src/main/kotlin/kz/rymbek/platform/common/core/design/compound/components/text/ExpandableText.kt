package kz.rymbek.platform.common.core.design.compound.components.text

import androidx.compose.animation.animateContentSize
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.spring
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.PreviewParameter
import kz.rymbek.platform.common.core.design.foundation.components.button.AppOutlinedButton
import kz.rymbek.platform.common.core.design.foundation.components.button.base.ButtonContent
import kz.rymbek.platform.common.core.design.foundation.components.container.AppColumn
import kz.rymbek.platform.common.core.design.foundation.components.text.AppText
import kz.rymbek.platform.common.core.design.foundation.preview.annotation.ComponentPreviews
import kz.rymbek.platform.common.core.design.foundation.preview.provider.ExpandedStateProvider

/** Столько строк видно, пока текст свёрнут. */
private const val COLLAPSED_LINES = 5

/** Кнопка под текстом появляется, только если он не помещается в свёрнутом виде. */
@Composable
fun ExpandableText(
    text: String,
    modifier: Modifier = Modifier,
    initialExpanded: Boolean = false,
) {
    var expanded by rememberSaveable { mutableStateOf(initialExpanded) }
    var canExpand by remember(text) { mutableStateOf(false) }

    AppColumn(modifier = modifier) {
        AppText(
            text = text,
            modifier = Modifier
                .fillMaxWidth()
                .animateContentSize(
                    animationSpec = spring(
                        dampingRatio = Spring.DampingRatioMediumBouncy,
                        stiffness = Spring.StiffnessLow,
                    ),
                ),
            overflow = TextOverflow.Ellipsis,
            maxLines = if (expanded) Int.MAX_VALUE else COLLAPSED_LINES,
            onTextLayout = {
                canExpand = it.hasVisualOverflow || it.lineCount > COLLAPSED_LINES
            },
            style = MaterialTheme.typography.bodySmall,
        )
        if (canExpand) {
            AppOutlinedButton(
                onClick = { expanded = !expanded },
                modifier = Modifier.fillMaxWidth(),
                border = null,
            ) {
                ButtonContent(text = if (expanded) "Скрыть" else "Показать больше")
            }
        }
    }
}

@ComponentPreviews
@Composable
private fun ExpandableTextPreview(
    @PreviewParameter(ExpandedStateProvider::class)
    expanded: Boolean,
) {
    ExpandableText(
        text = "Long text ".repeat(60),
        initialExpanded = expanded,
    )
}
