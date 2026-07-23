import SwiftUI

/// Token values — see `DESIGN.md`. Ported verbatim (same hex values, both light + dark) from the
/// Android build's `RiversideColorTokens`/`RiversideColors.kt` so both platforms render the SAME
/// screen fixture with the same palette. The app follows system light/dark mode.
public struct RiversideColorTokens: Sendable {
    public let primary: Color
    public let primaryMuted: Color
    public let onPrimary: Color
    public let surface: Color
    public let surfaceMuted: Color
    public let textPrimary: Color
    public let textSecondary: Color
    public let divider: Color
    public let success: Color
    public let successBg: Color
    public let warning: Color
    public let warningBg: Color
    public let neutral: Color
    public let neutralBg: Color
    public let danger: Color
    public let dangerBg: Color
}

extension Color {
    init(hex: UInt32) {
        self.init(
            .sRGB,
            red: Double((hex >> 16) & 0xFF) / 255,
            green: Double((hex >> 8) & 0xFF) / 255,
            blue: Double(hex & 0xFF) / 255,
            opacity: 1
        )
    }
}

/// Deep forest/pine green — matches the filled "All clinics" chip and selected bottom-nav
/// indicator in `RFH Test app design.pdf` (corrected from an earlier teal-blue guess made before
/// any design reference existed).
public let lightRiversideColors = RiversideColorTokens(
    primary: Color(hex: 0x1E6B4B),
    primaryMuted: Color(hex: 0xDCEFE3),
    onPrimary: Color(hex: 0xFFFFFF),
    surface: Color(hex: 0xFFFFFF),
    surfaceMuted: Color(hex: 0xF2F5F5),
    textPrimary: Color(hex: 0x16232A),
    textSecondary: Color(hex: 0x5B6B70),
    divider: Color(hex: 0xE1E7E8),
    success: Color(hex: 0x1E8E5A),
    successBg: Color(hex: 0xE3F5EC),
    warning: Color(hex: 0xB26A00),
    warningBg: Color(hex: 0xFCEFDD),
    neutral: Color(hex: 0x5B6B70),
    neutralBg: Color(hex: 0xECEFF0),
    danger: Color(hex: 0xB3261E),
    dangerBg: Color(hex: 0xFBE9E7)
)

public let darkRiversideColors = RiversideColorTokens(
    primary: Color(hex: 0x6FCB9A),
    primaryMuted: Color(hex: 0x1B3A2A),
    onPrimary: Color(hex: 0x00391F),
    surface: Color(hex: 0x1D2325),
    surfaceMuted: Color(hex: 0x14181A),
    textPrimary: Color(hex: 0xE7ECED),
    textSecondary: Color(hex: 0xAFC0C3),
    divider: Color(hex: 0x31393B),
    success: Color(hex: 0x8FD9AE),
    successBg: Color(hex: 0x1B3A2A),
    warning: Color(hex: 0xF2C186),
    warningBg: Color(hex: 0x3D2E15),
    neutral: Color(hex: 0xAFC0C3),
    neutralBg: Color(hex: 0x2A3234),
    danger: Color(hex: 0xF2B8B2),
    dangerBg: Color(hex: 0x3B1F1C)
)
