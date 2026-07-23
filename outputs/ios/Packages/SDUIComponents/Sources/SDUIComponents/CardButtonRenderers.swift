import SwiftUI
import SDUIEngine
import DesignSystem

struct CardRenderer: View {
    let spec: CardSpec
    let dispatch: (Action) -> Void
    @Environment(\.riversideColors) private var colors

    var body: some View {
        let shape = RoundedRectangle(cornerRadius: RiversideTokens.corner(spec.corner))

        VStack(alignment: .leading, spacing: RiversideTokens.spacing("spacing.sm")) {
            ForEach(spec.children, id: \.self) { child in
                ComponentView(component: child, dispatch: dispatch)
            }
        }
        .frame(maxWidth: .infinity, alignment: .leading)
        .padding(RiversideTokens.spacing(spec.padding))
        .background(RiversideTokens.color(spec.background, in: colors), in: shape)
        .shadow(
            color: .black.opacity(RiversideTokens.elevation(spec.elevation) > 0 ? 0.12 : 0),
            radius: RiversideTokens.elevation(spec.elevation)
        )
        .modifier(CardTapModifier(action: spec.action, shape: shape, dispatch: dispatch))
    }
}

/// Applies the whole-card tap target only when `action` is present — an inert card (the common
/// case) attaches no gesture recognizer at all, so it never competes with a child `button`'s own
/// tap handling.
private struct CardTapModifier: ViewModifier {
    let action: Action?
    let shape: RoundedRectangle
    let dispatch: (Action) -> Void

    func body(content: Content) -> some View {
        if let action {
            content
                .contentShape(shape)
                .onTapGesture { dispatch(action) }
        } else {
            content
        }
    }
}

struct ButtonRenderer: View {
    let spec: ButtonSpec
    let dispatch: (Action) -> Void
    @Environment(\.riversideColors) private var colors

    var body: some View {
        // Every documented style variant gets its own branch — never a shared fallback that
        // reproduces the wrong styling for a style the fixture explicitly named.
        switch spec.style {
        case "primary":
            Button(spec.label) { dispatch(spec.action) }
                .font(RiversideTokens.font("type.bodySm"))
                .disabled(!spec.enabled)
                .buttonStyle(.borderedProminent)
                .tint(RiversideTokens.color("color.primary", in: colors))

        case "destructive":
            Button(spec.label) { dispatch(spec.action) }
                .font(RiversideTokens.font("type.bodySm"))
                .disabled(!spec.enabled)
                .buttonStyle(.borderedProminent)
                .tint(RiversideTokens.color("color.dangerBg", in: colors))
                .foregroundStyle(RiversideTokens.color("color.danger", in: colors))

        default:
            // "secondary" and any unrecognised style both land here — a visually-neutral
            // fallback, never silently promoted to the loud primary/destructive treatment.
            Button(spec.label) { dispatch(spec.action) }
                .font(RiversideTokens.font("type.bodySm"))
                .disabled(!spec.enabled)
                .buttonStyle(.bordered)
                .tint(RiversideTokens.color("color.primary", in: colors))
        }
    }
}
