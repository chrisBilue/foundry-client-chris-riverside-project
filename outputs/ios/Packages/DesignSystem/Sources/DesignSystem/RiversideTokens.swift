import SwiftUI

/// String-token → concrete value resolution, used by every `SDUIComponents` renderer. An
/// unrecognised token name resolves to a safe neutral default — never a crash — mirroring
/// `RiversideTokens` on the Android side value-for-value (see `DESIGN.md`).
public enum RiversideTokens {

    public static func color(_ token: String?, in tokens: RiversideColorTokens) -> Color {
        switch token {
        case "color.primary": tokens.primary
        case "color.primaryMuted": tokens.primaryMuted
        case "color.onPrimary": tokens.onPrimary
        case "color.surface": tokens.surface
        case "color.surfaceMuted": tokens.surfaceMuted
        case "color.textPrimary": tokens.textPrimary
        case "color.textSecondary": tokens.textSecondary
        case "color.divider": tokens.divider
        case "color.success": tokens.success
        case "color.successBg": tokens.successBg
        case "color.warning": tokens.warning
        case "color.warningBg": tokens.warningBg
        case "color.neutral": tokens.neutral
        case "color.neutralBg": tokens.neutralBg
        case "color.danger": tokens.danger
        case "color.dangerBg": tokens.dangerBg
        default: tokens.textPrimary
        }
    }

    public static func spacing(_ token: String?) -> CGFloat {
        switch token {
        case "spacing.xs": 4
        case "spacing.sm": 8
        case "spacing.md": 16
        case "spacing.lg": 24
        case "spacing.xl": 32
        case nil: 0
        default: 16
        }
    }

    public static func corner(_ token: String?) -> CGFloat {
        switch token {
        case "radius.sm": 8
        case "radius.md": 12
        case "radius.lg": 20
        default: 12
        }
    }

    public static func elevation(_ token: String?) -> CGFloat {
        switch token {
        case "elevation.none": 0
        case "elevation.sm": 1
        case "elevation.md": 3
        default: 0
        }
    }

    public static func iconSize(_ token: String?) -> CGFloat {
        switch token {
        case "icon.sm": 16
        case "icon.md": 24
        case "icon.lg": 48
        default: 24
        }
    }

    public static func avatarSize(_ token: String?) -> CGFloat {
        switch token {
        case "avatar.sm": 32
        case "avatar.md": 40
        case "avatar.lg": 56
        default: 40
        }
    }

    public static func font(_ token: String?) -> Font {
        switch token {
        case "type.headingLg": .system(size: 22, weight: .semibold)
        case "type.headingSm": .system(size: 16, weight: .semibold)
        case "type.bodyMd": .system(size: 15, weight: .regular)
        case "type.bodySm": .system(size: 13, weight: .regular)
        case "type.labelSm": .system(size: 10, weight: .medium)
        default: .system(size: 15, weight: .regular)
        }
    }
}
