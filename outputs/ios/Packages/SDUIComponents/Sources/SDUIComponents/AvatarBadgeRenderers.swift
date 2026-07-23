import SwiftUI
import SDUIEngine
import DesignSystem

struct AvatarRenderer: View {
    let spec: AvatarSpec
    @Environment(\.riversideColors) private var colors

    var body: some View {
        let size = RiversideTokens.avatarSize(spec.size)
        ZStack {
            Circle().fill(RiversideTokens.color(spec.background, in: colors))
            if let imageAsset = spec.imageAsset {
                Image(systemName: RiversideAssets.symbolName(for: imageAsset))
                    .resizable()
                    .scaledToFit()
                    .frame(width: size / 2, height: size / 2)
                    .foregroundStyle(RiversideTokens.color("color.primary", in: colors))
            } else {
                Text(initials(spec.initials))
                    .font(RiversideTokens.font("type.bodySm"))
                    .foregroundStyle(RiversideTokens.color("color.primary", in: colors))
            }
        }
        .frame(width: size, height: size)
    }

    private func initials(_ raw: String?) -> String {
        guard let trimmed = raw?.trimmingCharacters(in: .whitespacesAndNewlines), !trimmed.isEmpty else {
            return "?"
        }
        return String(trimmed.prefix(2)).uppercased()
    }
}

struct BadgeRenderer: View {
    let spec: BadgeSpec
    @Environment(\.riversideColors) private var colors

    var body: some View {
        let (bg, fg): (String, String) = switch spec.tone {
        case "success": ("color.successBg", "color.success")
        case "warning": ("color.warningBg", "color.warning")
        case "danger": ("color.dangerBg", "color.danger")
        default: ("color.neutralBg", "color.neutral")
        }

        Text(spec.label)
            .font(RiversideTokens.font("type.bodySm"))
            .foregroundStyle(RiversideTokens.color(fg, in: colors))
            .padding(.horizontal, RiversideTokens.spacing("spacing.sm"))
            .padding(.vertical, RiversideTokens.spacing("spacing.xs"))
            .background(
                RiversideTokens.color(bg, in: colors),
                in: RoundedRectangle(cornerRadius: RiversideTokens.corner("radius.lg"))
            )
    }
}
