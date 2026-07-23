package com.riverside.clinic.sdui.designsystem

import androidx.compose.ui.graphics.Color

/** Token values — see `DESIGN.md`. Light + dark variants; the app follows system dark mode. */
data class RiversideColorTokens(
    val primary: Color,
    val primaryMuted: Color,
    val onPrimary: Color,
    val surface: Color,
    val surfaceMuted: Color,
    val textPrimary: Color,
    val textSecondary: Color,
    val divider: Color,
    val success: Color,
    val successBg: Color,
    val warning: Color,
    val warningBg: Color,
    val neutral: Color,
    val neutralBg: Color,
    val danger: Color,
    val dangerBg: Color,
)

val LightRiversideColors = RiversideColorTokens(
    // Deep forest/pine green — matches the filled "All clinics" chip and selected bottom-nav
    // indicator in RFH Test app design.pdf (corrected from an earlier teal-blue guess made
    // before any design reference existed).
    primary = Color(0xFF1E6B4B),
    primaryMuted = Color(0xFFDCEFE3),
    onPrimary = Color(0xFFFFFFFF),
    surface = Color(0xFFFFFFFF),
    surfaceMuted = Color(0xFFF2F5F5),
    textPrimary = Color(0xFF16232A),
    textSecondary = Color(0xFF5B6B70),
    divider = Color(0xFFE1E7E8),
    success = Color(0xFF1E8E5A),
    successBg = Color(0xFFE3F5EC),
    warning = Color(0xFFB26A00),
    warningBg = Color(0xFFFCEFDD),
    neutral = Color(0xFF5B6B70),
    neutralBg = Color(0xFFECEFF0),
    danger = Color(0xFFB3261E),
    dangerBg = Color(0xFFFBE9E7),
)

val DarkRiversideColors = RiversideColorTokens(
    primary = Color(0xFF6FCB9A),
    primaryMuted = Color(0xFF1B3A2A),
    onPrimary = Color(0xFF00391F),
    surface = Color(0xFF1D2325),
    surfaceMuted = Color(0xFF14181A),
    textPrimary = Color(0xFFE7ECED),
    textSecondary = Color(0xFFAFC0C3),
    divider = Color(0xFF31393B),
    success = Color(0xFF8FD9AE),
    successBg = Color(0xFF1B3A2A),
    warning = Color(0xFFF2C186),
    warningBg = Color(0xFF3D2E15),
    neutral = Color(0xFFAFC0C3),
    neutralBg = Color(0xFF2A3234),
    danger = Color(0xFFF2B8B2),
    dangerBg = Color(0xFF3B1F1C),
)
