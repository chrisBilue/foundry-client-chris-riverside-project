import SwiftUI
import SDUIEngine
import DesignSystem

/// Orientation is explicit per node (never inferred) — a row always stays a row.
///
/// `ForEach` keys children by content (`id: \.self`, `Component` is `Hashable`), never by array
/// index/offset — index-keyed identity mis-tracks state and animations across a reordered or
/// partially-inserted server refresh.
struct VerticalStackRenderer: View {
    let spec: StackSpec
    let dispatch: (Action) -> Void

    // "center"/"end"/"stretch" all need room to position/stretch into — "start" is the one
    // alignment that looks identical whether or not the stack fills its parent, so it's the only
    // one left at wrap-content width.
    private var fillsWidth: Bool { spec.alignment != "start" }

    private var horizontalAlignment: HorizontalAlignment {
        switch spec.alignment {
        case "center": .center
        case "end": .trailing
        default: .leading // "start" and "stretch" both land here; stretch children expand individually
        }
    }

    var body: some View {
        VStack(alignment: horizontalAlignment, spacing: RiversideTokens.spacing(spec.spacing)) {
            ForEach(spec.children, id: \.self) { child in
                ComponentView(component: child, dispatch: dispatch)
                    .frame(maxWidth: spec.alignment == "stretch" ? .infinity : nil, alignment: .leading)
            }
        }
        .frame(maxWidth: fillsWidth ? .infinity : nil, alignment: horizontalFrameAlignment)
    }

    private var horizontalFrameAlignment: Alignment {
        switch spec.alignment {
        case "center": .center
        case "end": .trailing
        default: .leading
        }
    }
}

struct HorizontalStackRenderer: View {
    let spec: StackSpec
    let dispatch: (Action) -> Void

    // Any non-"start" alignment needs the row to fill its main axis, or there is no spare space
    // for "center"/"end"/"spaceBetween" to place children into.
    private var fillsWidth: Bool { spec.alignment != "start" }

    var body: some View {
        Group {
            if spec.alignment == "spaceBetween" {
                HStack(spacing: 0) {
                    ForEach(spec.children, id: \.self) { child in
                        ComponentView(component: child, dispatch: dispatch)
                        if child != spec.children.last {
                            SwiftUI.Spacer(minLength: RiversideTokens.spacing(spec.spacing))
                        }
                    }
                }
            } else {
                HStack(alignment: .center, spacing: RiversideTokens.spacing(spec.spacing)) {
                    ForEach(spec.children, id: \.self) { child in
                        ComponentView(component: child, dispatch: dispatch)
                    }
                }
                .frame(maxWidth: fillsWidth ? .infinity : nil, alignment: horizontalFrameAlignment)
            }
        }
    }

    private var horizontalFrameAlignment: Alignment {
        switch spec.alignment {
        case "center": .center
        case "end": .trailing
        default: .leading
        }
    }
}
