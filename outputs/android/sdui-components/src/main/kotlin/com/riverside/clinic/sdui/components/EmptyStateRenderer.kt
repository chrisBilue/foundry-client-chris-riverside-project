package com.riverside.clinic.sdui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import com.riverside.clinic.sdui.designsystem.RiversideTokens
import com.riverside.clinic.sdui.schema.Action
import com.riverside.clinic.sdui.schema.Component

@Composable
fun EmptyStateRenderer(
    node: Component.EmptyState,
    dispatch: (Action) -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(vertical = RiversideTokens.spacing("spacing.xl")),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(RiversideTokens.spacing("spacing.sm")),
    ) {
        Icon(
            painter = painterResource(id = AssetResolver.resolve(node.icon)),
            contentDescription = null,
            tint = RiversideTokens.color("color.textSecondary"),
            modifier = Modifier.size(RiversideTokens.iconSize("icon.lg")),
        )
        Text(
            text = node.heading,
            style = RiversideTokens.textStyle("type.headingSm"),
            color = RiversideTokens.color("color.textPrimary"),
            textAlign = TextAlign.Center,
        )
        node.text?.let {
            Text(
                text = it,
                style = RiversideTokens.textStyle("type.bodySm"),
                color = RiversideTokens.color("color.textSecondary"),
                textAlign = TextAlign.Center,
            )
        }
        val label = node.buttonLabel
        val action = node.buttonAction
        if (label != null && action != null) {
            Spacer(modifier = Modifier.height(RiversideTokens.spacing("spacing.sm")))
            Button(
                onClick = { dispatch(action) },
                colors = ButtonDefaults.buttonColors(
                    containerColor = RiversideTokens.color("color.primary"),
                    contentColor = RiversideTokens.color("color.onPrimary"),
                ),
            ) {
                Text(label, style = RiversideTokens.textStyle("type.bodySm"))
            }
        }
    }
}
