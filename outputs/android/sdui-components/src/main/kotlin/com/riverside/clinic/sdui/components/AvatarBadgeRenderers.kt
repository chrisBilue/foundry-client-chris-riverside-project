package com.riverside.clinic.sdui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.painterResource
import com.riverside.clinic.sdui.designsystem.RiversideTokens
import com.riverside.clinic.sdui.schema.Component

@Composable
fun AvatarRenderer(node: Component.Avatar, modifier: Modifier = Modifier) {
    val size = RiversideTokens.avatarSize(node.size)
    val background = RiversideTokens.color(node.background)

    Box(
        modifier = modifier
            .size(size)
            .clip(CircleShape)
            .background(background),
        contentAlignment = Alignment.Center,
    ) {
        val imageAsset = node.imageAsset
        if (imageAsset != null) {
            Icon(
                painter = painterResource(id = AssetResolver.resolve(imageAsset)),
                contentDescription = null,
                tint = RiversideTokens.color("color.primary"),
                modifier = Modifier.size(size / 2),
            )
        } else {
            Text(
                text = initialsOf(node.initials),
                style = RiversideTokens.textStyle("type.bodySm"),
                color = RiversideTokens.color("color.primary"),
            )
        }
    }
}

private fun initialsOf(initials: String?): String =
    initials?.trim()?.take(2)?.uppercase().takeUnless { it.isNullOrBlank() } ?: "?"

@Composable
fun BadgeRenderer(node: Component.Badge, modifier: Modifier = Modifier) {
    val (bg, fg) = when (node.tone) {
        "success" -> "color.successBg" to "color.success"
        "warning" -> "color.warningBg" to "color.warning"
        "danger" -> "color.dangerBg" to "color.danger"
        else -> "color.neutralBg" to "color.neutral"
    }

    Text(
        text = node.label,
        style = RiversideTokens.textStyle("type.bodySm"),
        color = RiversideTokens.color(fg),
        modifier = modifier
            .clip(RoundedCornerShape(RiversideTokens.corner("radius.lg")))
            .background(RiversideTokens.color(bg))
            .padding(
                horizontal = RiversideTokens.spacing("spacing.sm"),
                vertical = RiversideTokens.spacing("spacing.xs"),
            ),
    )
}
