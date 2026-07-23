package com.riverside.clinic.sdui.components

import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import com.riverside.clinic.sdui.designsystem.RiversideTokens
import com.riverside.clinic.sdui.schema.Action
import com.riverside.clinic.sdui.schema.Component

/**
 * A horizontally-scrollable row of single-select pill chips (e.g. Appointments' clinic filter:
 * "All clinics" / "Central" / "North" / "East"). Structurally identical to [TabGroupRenderer]
 * (every group carries its own full content; selection is local UI state, never a dispatched
 * Action) but a visually/interactionally distinct primitive — see `catalogue.md`.
 */
@Composable
fun ChipFilterRenderer(
    node: Component.ChipFilter,
    dispatch: (Action) -> Unit,
    modifier: Modifier = Modifier,
) {
    var selected by remember(node.groups) {
        mutableIntStateOf(node.selectedIndex.coerceIn(node.groups.indices))
    }

    Column(modifier = modifier.fillMaxWidth()) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .horizontalScroll(rememberScrollState()),
            horizontalArrangement = Arrangement.spacedBy(RiversideTokens.spacing("spacing.sm")),
        ) {
            node.groups.forEachIndexed { index, group ->
                val isSelected = selected == index
                FilterChip(
                    selected = isSelected,
                    onClick = { selected = index },
                    label = {
                        Text(
                            text = group.label,
                            style = RiversideTokens.textStyle("type.bodySm"),
                        )
                    },
                    colors = FilterChipDefaults.filterChipColors(
                        containerColor = RiversideTokens.color("color.surface"),
                        labelColor = RiversideTokens.color("color.textPrimary"),
                        selectedContainerColor = RiversideTokens.color("color.primary"),
                        selectedLabelColor = RiversideTokens.color("color.onPrimary"),
                    ),
                )
            }
        }

        Spacer(modifier = Modifier.height(RiversideTokens.spacing("spacing.md")))

        Column(verticalArrangement = Arrangement.spacedBy(RiversideTokens.spacing("spacing.sm"))) {
            node.groups.getOrNull(selected)?.content.orEmpty().forEach { child ->
                ComponentView(component = child, dispatch = dispatch)
            }
        }
    }
}
