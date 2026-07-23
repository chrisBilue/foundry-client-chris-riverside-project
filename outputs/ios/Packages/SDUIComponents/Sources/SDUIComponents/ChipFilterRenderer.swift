import SwiftUI
import SDUIEngine
import DesignSystem

/// A horizontally-scrollable row of single-select pill chips (e.g. Appointments' clinic filter:
/// "All clinics" / "Central" / "North" / "East"). Structurally identical to `TabGroupRenderer`
/// (every group carries its own full content; selection is local UI state, never a dispatched
/// `Action`) but a visually/interactionally distinct primitive — see `docs/SCHEMA.md`.
struct ChipFilterRenderer: View {
    let spec: ChipFilterSpec
    let dispatch: (Action) -> Void
    @Environment(\.riversideColors) private var colors
    @State private var selected: Int

    init(spec: ChipFilterSpec, dispatch: @escaping (Action) -> Void) {
        self.spec = spec
        self.dispatch = dispatch
        _selected = State(initialValue: spec.groups.indices.contains(spec.selectedIndex) ? spec.selectedIndex : 0)
    }

    var body: some View {
        VStack(alignment: .leading, spacing: RiversideTokens.spacing("spacing.md")) {
            ScrollView(.horizontal, showsIndicators: false) {
                HStack(spacing: RiversideTokens.spacing("spacing.sm")) {
                    ForEach(Array(spec.groups.enumerated()), id: \.offset) { index, group in
                        let isSelected = selected == index
                        Text(group.label)
                            .font(RiversideTokens.font("type.bodySm"))
                            .foregroundStyle(
                                isSelected
                                    ? RiversideTokens.color("color.onPrimary", in: colors)
                                    : RiversideTokens.color("color.textPrimary", in: colors)
                            )
                            .padding(.horizontal, RiversideTokens.spacing("spacing.md"))
                            .padding(.vertical, RiversideTokens.spacing("spacing.sm"))
                            .background(
                                isSelected
                                    ? RiversideTokens.color("color.primary", in: colors)
                                    : RiversideTokens.color("color.surface", in: colors),
                                in: Capsule()
                            )
                            .onTapGesture { selected = index }
                    }
                }
            }

            VStack(alignment: .leading, spacing: RiversideTokens.spacing("spacing.sm")) {
                ForEach(spec.groups.indices.contains(selected) ? spec.groups[selected].content : [], id: \.self) { child in
                    ComponentView(component: child, dispatch: dispatch)
                }
            }
        }
        .frame(maxWidth: .infinity, alignment: .leading)
    }
}
