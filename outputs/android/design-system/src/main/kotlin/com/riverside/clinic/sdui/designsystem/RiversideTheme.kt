package com.riverside.clinic.sdui.designsystem

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.staticCompositionLocalOf

val LocalRiversideColors = staticCompositionLocalOf { LightRiversideColors }

/**
 * Installs the token set into [MaterialTheme] (so plain Material3 components — e.g. `NavigationBar`
 * — pick up the same palette) AND exposes it via [LocalRiversideColors] for [RiversideTokens] to
 * resolve fixture token strings against.
 */
@Composable
fun RiversideTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit,
) {
    val tokens = if (darkTheme) DarkRiversideColors else LightRiversideColors
    val colorScheme = if (darkTheme) {
        darkColorScheme(
            primary = tokens.primary,
            onPrimary = tokens.onPrimary,
            surface = tokens.surface,
            background = tokens.surfaceMuted,
            onSurface = tokens.textPrimary,
            onBackground = tokens.textPrimary,
            error = tokens.danger,
        )
    } else {
        lightColorScheme(
            primary = tokens.primary,
            onPrimary = tokens.onPrimary,
            surface = tokens.surface,
            background = tokens.surfaceMuted,
            onSurface = tokens.textPrimary,
            onBackground = tokens.textPrimary,
            error = tokens.danger,
        )
    }

    CompositionLocalProvider(LocalRiversideColors provides tokens) {
        MaterialTheme(
            colorScheme = colorScheme,
            content = content,
        )
    }
}
