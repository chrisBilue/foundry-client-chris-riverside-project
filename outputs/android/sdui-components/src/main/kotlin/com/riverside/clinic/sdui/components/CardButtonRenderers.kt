package com.riverside.clinic.sdui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import com.riverside.clinic.sdui.designsystem.RiversideTokens
import com.riverside.clinic.sdui.schema.Action
import com.riverside.clinic.sdui.schema.Component

@Composable
fun CardRenderer(
    node: Component.Card,
    dispatch: (Action) -> Unit,
    modifier: Modifier = Modifier,
) {
    val shape = RiversideTokens.cornerShape(node.corner)
    val background = RiversideTokens.color(node.background)
    val padding = RiversideTokens.spacing(node.padding)
    val elevation = RiversideTokens.elevation(node.elevation)
    val action = node.action

    Column(
        modifier = modifier
            .fillMaxWidth()
            .shadow(elevation, shape)
            .clip(shape)
            .background(background)
            .then(if (action != null) Modifier.clickable { dispatch(action) } else Modifier)
            .padding(padding),
        verticalArrangement = Arrangement.spacedBy(RiversideTokens.spacing("spacing.sm")),
    ) {
        node.children.forEach { child ->
            ComponentView(component = child, dispatch = dispatch)
        }
    }
}

@Composable
fun ButtonRenderer(
    node: Component.Button,
    dispatch: (Action) -> Unit,
    modifier: Modifier = Modifier,
) {
    val onClick = { dispatch(node.action) }
    val labelStyle = RiversideTokens.textStyle("type.bodySm")

    // Every documented style variant gets its own branch — never a shared `else` that reproduces
    // the wrong styling for a style the fixture explicitly named (§ unbranched-style-variants defect).
    when (node.style) {
        "primary" -> Button(
            onClick = onClick,
            enabled = node.enabled,
            modifier = modifier,
            colors = ButtonDefaults.buttonColors(
                containerColor = RiversideTokens.color("color.primary"),
                contentColor = RiversideTokens.color("color.onPrimary"),
            ),
        ) {
            Text(node.label, style = labelStyle)
        }

        "destructive" -> Button(
            onClick = onClick,
            enabled = node.enabled,
            modifier = modifier,
            colors = ButtonDefaults.buttonColors(
                containerColor = RiversideTokens.color("color.dangerBg"),
                contentColor = RiversideTokens.color("color.danger"),
            ),
        ) {
            Text(node.label, style = labelStyle)
        }

        // "secondary" and any unrecognised style both land here — a visually-neutral fallback,
        // never silently promoted to the loud primary/destructive treatment.
        else -> OutlinedButton(
            onClick = onClick,
            enabled = node.enabled,
            modifier = modifier,
            colors = ButtonDefaults.outlinedButtonColors(
                contentColor = RiversideTokens.color("color.primary"),
            ),
        ) {
            Text(node.label, style = labelStyle)
        }
    }
}
