import SwiftUI
import SDUIEngine
import DesignSystem

/// The top-level SDUI entry point: Screen → Section → Component. The body is always a scrollable
/// vertical container (every screen must scroll — a clipped, non-scrolling screen is a defect). A
/// `pinned` header stays fixed above the scroll area; a non-pinned header is just the first thing
/// inside it.
public struct SduiScreen: View {
    let screen: Screen
    let dispatch: (Action) -> Void
    @Environment(\.riversideColors) private var colors

    public init(screen: Screen, dispatch: @escaping (Action) -> Void) {
        self.screen = screen
        self.dispatch = dispatch
    }

    public var body: some View {
        let backgroundColor = RiversideTokens.color(screen.background, in: colors)
        let contentPadding = RiversideTokens.spacing(screen.contentPadding)
        let header = screen.header
        let headerIsPinned = header?.pinned ?? false

        VStack(spacing: 0) {
            if let header, header.pinned {
                HeaderView(header: header, dispatch: dispatch)
                    .padding(.horizontal, contentPadding)
                    .padding(.vertical, RiversideTokens.spacing("spacing.sm"))
                    .frame(maxWidth: .infinity, alignment: .leading)
                    .background(backgroundColor)
            }

            ScrollView(.vertical, showsIndicators: true) {
                VStack(alignment: .leading, spacing: RiversideTokens.spacing("spacing.md")) {
                    if let header, !header.pinned {
                        HeaderView(header: header, dispatch: dispatch)
                    }

                    ForEach(screen.sections, id: \.id) { section in
                        SectionView(section: section, dispatch: dispatch)
                    }
                }
                .padding(.horizontal, contentPadding)
                .padding(.top, headerIsPinned ? RiversideTokens.spacing("spacing.sm") : contentPadding)
                .padding(.bottom, contentPadding)
                .frame(maxWidth: .infinity, alignment: .leading)
            }
        }
        .frame(maxWidth: .infinity, maxHeight: .infinity)
        .background(backgroundColor)
    }
}

/// A vertical stack (e.g. a small greeting above a big title heading) — see `docs/SCHEMA.md`.
private struct HeaderView: View {
    let header: Header
    let dispatch: (Action) -> Void

    var body: some View {
        VStack(alignment: .leading, spacing: RiversideTokens.spacing("spacing.xs")) {
            ForEach(header.components, id: \.self) { component in
                ComponentView(component: component, dispatch: dispatch)
            }
        }
        .frame(maxWidth: .infinity, alignment: .leading)
    }
}

private struct SectionView: View {
    let section: SDUIEngine.Section
    let dispatch: (Action) -> Void

    var body: some View {
        VStack(alignment: .leading, spacing: RiversideTokens.spacing(section.spacing)) {
            ForEach(section.components, id: \.self) { component in
                ComponentView(component: component, dispatch: dispatch)
            }
        }
        .frame(maxWidth: .infinity, alignment: .leading)
    }
}
