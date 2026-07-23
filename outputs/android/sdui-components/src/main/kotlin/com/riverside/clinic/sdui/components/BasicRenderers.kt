package com.riverside.clinic.sdui.components

import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.size
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.style.TextOverflow
import com.riverside.clinic.sdui.designsystem.RiversideTokens
import com.riverside.clinic.sdui.schema.Component

@Composable
fun TextRenderer(node: Component.Text, modifier: Modifier = Modifier) {
    Text(
        text = node.value,
        style = RiversideTokens.textStyle(node.style),
        color = RiversideTokens.color(node.color),
        maxLines = node.maxLines ?: Int.MAX_VALUE,
        overflow = if (node.maxLines != null) TextOverflow.Ellipsis else TextOverflow.Clip,
        modifier = modifier,
    )
}

@Composable
fun HeadingRenderer(node: Component.Heading, modifier: Modifier = Modifier) {
    Text(
        text = node.value,
        style = RiversideTokens.textStyle(node.style),
        color = RiversideTokens.color(node.color),
        modifier = modifier,
    )
}

@Composable
fun IconRenderer(node: Component.Icon, modifier: Modifier = Modifier) {
    val size = RiversideTokens.iconSize(node.size)
    val tint = node.tint?.let { RiversideTokens.color(it) }
    val base = modifier
        .size(size)
        .semantics { contentDescription = node.asset }

    if (tint != null) {
        Icon(
            painter = painterResource(id = AssetResolver.resolve(node.asset)),
            contentDescription = null,
            tint = tint,
            modifier = base,
        )
    } else {
        Icon(
            painter = painterResource(id = AssetResolver.resolve(node.asset)),
            contentDescription = null,
            modifier = base,
        )
    }
}

@Composable
fun SpacerRenderer(node: Component.Spacer, modifier: Modifier = Modifier) {
    val size = RiversideTokens.spacing(node.size)
    Spacer(modifier = modifier.size(width = size, height = size))
}

@Composable
fun DividerRenderer(node: Component.Divider, modifier: Modifier = Modifier) {
    HorizontalDivider(
        modifier = modifier,
        color = RiversideTokens.color(node.color),
    )
}
