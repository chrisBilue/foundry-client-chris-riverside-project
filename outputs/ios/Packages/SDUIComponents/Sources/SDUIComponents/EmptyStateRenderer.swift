import SwiftUI
import SDUIEngine
import DesignSystem

struct EmptyStateRenderer: View {
    let spec: EmptyStateSpec
    let dispatch: (Action) -> Void
    @Environment(\.riversideColors) private var colors

    var body: some View {
        VStack(spacing: RiversideTokens.spacing("spacing.sm")) {
            Image(systemName: RiversideAssets.symbolName(for: spec.icon))
                .resizable()
                .scaledToFit()
                .frame(width: RiversideTokens.iconSize("icon.lg"), height: RiversideTokens.iconSize("icon.lg"))
                .foregroundStyle(RiversideTokens.color("color.textSecondary", in: colors))
                .accessibilityHidden(true)

            Text(spec.heading)
                .font(RiversideTokens.font("type.headingSm"))
                .foregroundStyle(RiversideTokens.color("color.textPrimary", in: colors))
                .multilineTextAlignment(.center)

            if let text = spec.text {
                Text(text)
                    .font(RiversideTokens.font("type.bodySm"))
                    .foregroundStyle(RiversideTokens.color("color.textSecondary", in: colors))
                    .multilineTextAlignment(.center)
            }

            if let label = spec.buttonLabel, let action = spec.buttonAction {
                Button(label) { dispatch(action) }
                    .font(RiversideTokens.font("type.bodySm"))
                    .buttonStyle(.borderedProminent)
                    .tint(RiversideTokens.color("color.primary", in: colors))
                    .padding(.top, RiversideTokens.spacing("spacing.sm"))
            }
        }
        .frame(maxWidth: .infinity)
        .padding(.vertical, RiversideTokens.spacing("spacing.xl"))
    }
}
