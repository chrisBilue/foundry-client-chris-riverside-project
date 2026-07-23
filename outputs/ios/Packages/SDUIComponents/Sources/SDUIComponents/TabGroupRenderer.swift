import SwiftUI
import SDUIEngine
import DesignSystem

/// Switching tabs is local UI state, never a dispatched `Action` — the fixture carries every
/// tab's content, the renderer just decides which one is visible right now. `sticky` (pinning
/// the tab strip while only content scrolls) is declared in the contract for forward-compat but
/// unused by this build's fixtures (all tab strips scroll with the page).
struct TabGroupRenderer: View {
    let spec: TabGroupSpec
    let dispatch: (Action) -> Void
    @Environment(\.riversideColors) private var colors
    @State private var selected: Int

    init(spec: TabGroupSpec, dispatch: @escaping (Action) -> Void) {
        self.spec = spec
        self.dispatch = dispatch
        _selected = State(initialValue: spec.tabs.indices.contains(spec.selectedIndex) ? spec.selectedIndex : 0)
    }

    var body: some View {
        VStack(alignment: .leading, spacing: RiversideTokens.spacing("spacing.md")) {
            HStack(spacing: 0) {
                ForEach(Array(spec.tabs.enumerated()), id: \.offset) { index, tab in
                    let isSelected = selected == index
                    Text(tab.title)
                        .font(RiversideTokens.font("type.bodySm"))
                        .foregroundStyle(
                            isSelected
                                ? RiversideTokens.color("color.primary", in: colors)
                                : RiversideTokens.color("color.textSecondary", in: colors)
                        )
                        .frame(maxWidth: .infinity)
                        .padding(.vertical, RiversideTokens.spacing("spacing.sm"))
                        .overlay(alignment: .bottom) {
                            if isSelected {
                                Rectangle()
                                    .fill(RiversideTokens.color("color.primary", in: colors))
                                    .frame(height: 2)
                            }
                        }
                        .onTapGesture { selected = index }
                }
            }
            .background(RiversideTokens.color("color.surfaceMuted", in: colors))

            VStack(alignment: .leading, spacing: RiversideTokens.spacing("spacing.sm")) {
                ForEach(spec.tabs.indices.contains(selected) ? spec.tabs[selected].content : [], id: \.self) { child in
                    ComponentView(component: child, dispatch: dispatch)
                }
            }
        }
        .frame(maxWidth: .infinity, alignment: .leading)
    }
}
