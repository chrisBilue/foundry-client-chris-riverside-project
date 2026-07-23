package com.riverside.clinic.sdui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import com.riverside.clinic.sdui.designsystem.RiversideTokens
import com.riverside.clinic.sdui.schema.Action
import com.riverside.clinic.sdui.schema.Component

/** Orientation is explicit per node (never inferred) — a row always stays a row (§ defect class). */
@Composable
fun VerticalStackRenderer(
    node: Component.VerticalStack,
    dispatch: (Action) -> Unit,
    modifier: Modifier = Modifier,
) {
    val spacing = RiversideTokens.spacing(node.spacing)
    val horizontalAlignment = when (node.alignment) {
        "center" -> Alignment.CenterHorizontally
        "end" -> Alignment.End
        else -> Alignment.Start // "start" and "stretch" both land here; stretch children fillMaxWidth individually
    }

    // "center"/"end"/"stretch" all need room to position/stretch into — "start" is the one
    // alignment that looks identical whether or not the column fills its parent, so it's the
    // only one left at wrap-content width.
    val columnModifier = if (node.alignment != "start") modifier.fillMaxWidth() else modifier

    Column(
        modifier = columnModifier,
        verticalArrangement = Arrangement.spacedBy(spacing),
        horizontalAlignment = horizontalAlignment,
    ) {
        node.children.forEach { child ->
            val childModifier = if (node.alignment == "stretch") Modifier.fillMaxWidth() else Modifier
            ComponentView(component = child, dispatch = dispatch, modifier = childModifier)
        }
    }
}

@Composable
fun HorizontalStackRenderer(
    node: Component.HorizontalStack,
    dispatch: (Action) -> Unit,
    modifier: Modifier = Modifier,
) {
    val spacing = RiversideTokens.spacing(node.spacing)
    // Any non-"start" alignment needs the row to fill its main axis, or there is no spare space
    // for "center"/"end"/"spaceBetween" to place children into (the "collapsed space-between"
    // defect class generalises to every non-default alignment, not just spaceBetween).
    val rowModifier = if (node.alignment != "start") modifier.fillMaxWidth() else modifier
    val arrangement = when (node.alignment) {
        "center" -> Arrangement.spacedBy(spacing, Alignment.CenterHorizontally)
        "end" -> Arrangement.spacedBy(spacing, Alignment.End)
        "spaceBetween" -> Arrangement.SpaceBetween
        else -> Arrangement.spacedBy(spacing, Alignment.Start)
    }

    Row(
        modifier = rowModifier,
        horizontalArrangement = arrangement,
        verticalAlignment = Alignment.CenterVertically,
    ) {
        node.children.forEach { child ->
            ComponentView(component = child, dispatch = dispatch)
        }
    }
}
