package com.riverside.clinic.sdui.designsystem

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.ReadOnlyComposable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

/**
 * String-token → concrete value resolution, used by every `:sdui-components` renderer. An
 * unrecognised token name resolves to a safe neutral default — never a crash (`DESIGN.md`).
 */
object RiversideTokens {

    @Composable
    @ReadOnlyComposable
    fun color(token: String?): Color {
        val c = LocalRiversideColors.current
        return when (token) {
            "color.primary" -> c.primary
            "color.primaryMuted" -> c.primaryMuted
            "color.onPrimary" -> c.onPrimary
            "color.surface" -> c.surface
            "color.surfaceMuted" -> c.surfaceMuted
            "color.textPrimary" -> c.textPrimary
            "color.textSecondary" -> c.textSecondary
            "color.divider" -> c.divider
            "color.success" -> c.success
            "color.successBg" -> c.successBg
            "color.warning" -> c.warning
            "color.warningBg" -> c.warningBg
            "color.neutral" -> c.neutral
            "color.neutralBg" -> c.neutralBg
            "color.danger" -> c.danger
            "color.dangerBg" -> c.dangerBg
            else -> c.textPrimary
        }
    }

    fun spacing(token: String?): Dp = when (token) {
        "spacing.xs" -> 4.dp
        "spacing.sm" -> 8.dp
        "spacing.md" -> 16.dp
        "spacing.lg" -> 24.dp
        "spacing.xl" -> 32.dp
        null -> 0.dp
        else -> 16.dp
    }

    fun corner(token: String?): Dp = when (token) {
        "radius.sm" -> 8.dp
        "radius.md" -> 12.dp
        "radius.lg" -> 20.dp
        else -> 12.dp
    }

    fun cornerShape(token: String?) = RoundedCornerShape(corner(token))

    fun elevation(token: String?): Dp = when (token) {
        "elevation.none" -> 0.dp
        "elevation.sm" -> 1.dp
        "elevation.md" -> 3.dp
        else -> 0.dp
    }

    fun iconSize(token: String?): Dp = when (token) {
        "icon.sm" -> 16.dp
        "icon.md" -> 24.dp
        "icon.lg" -> 48.dp
        else -> 24.dp
    }

    fun avatarSize(token: String?): Dp = when (token) {
        "avatar.sm" -> 32.dp
        "avatar.md" -> 40.dp
        "avatar.lg" -> 56.dp
        else -> 40.dp
    }

    @Composable
    @ReadOnlyComposable
    fun textStyle(token: String?): TextStyle {
        val base = MaterialTheme.typography
        return when (token) {
            "type.headingLg" -> base.headlineSmall.copy(fontSize = 22.sp, fontWeight = FontWeight.SemiBold)
            "type.headingSm" -> base.titleMedium.copy(fontSize = 16.sp, fontWeight = FontWeight.SemiBold)
            "type.bodyMd" -> base.bodyLarge.copy(fontSize = 15.sp, fontWeight = FontWeight.Normal)
            "type.bodySm" -> base.bodyMedium.copy(fontSize = 13.sp, fontWeight = FontWeight.Normal)
            "type.labelSm" -> base.labelSmall.copy(fontSize = 10.sp, fontWeight = FontWeight.Medium)
            else -> base.bodyLarge.copy(fontSize = 15.sp)
        }
    }
}
