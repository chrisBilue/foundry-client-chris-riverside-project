import SwiftUI
import SDUIEngine

/// The component registry — expressed as a compiler-exhaustive `switch` over the `Component`
/// enum rather than a runtime string→renderer map: the closed set and its completeness are
/// enforced by the Swift compiler itself (a missing arm is a build error). `.unknown` (any
/// `type` string outside the catalogue) is the neutral fallback: it renders nothing and its
/// siblings render normally — never an error screen.
public struct ComponentView: View {
    let component: Component
    let dispatch: (Action) -> Void

    public init(component: Component, dispatch: @escaping (Action) -> Void) {
        self.component = component
        self.dispatch = dispatch
    }

    public var body: some View {
        switch component {
        case .text(let spec): TextRenderer(spec: spec)
        case .heading(let spec): HeadingRenderer(spec: spec)
        case .icon(let spec): IconRenderer(spec: spec)
        case .avatar(let spec): AvatarRenderer(spec: spec)
        case .badge(let spec): BadgeRenderer(spec: spec)
        case .spacer(let spec): SpacerRenderer(spec: spec)
        case .divider(let spec): DividerRenderer(spec: spec)
        case .verticalStack(let spec): VerticalStackRenderer(spec: spec, dispatch: dispatch)
        case .horizontalStack(let spec): HorizontalStackRenderer(spec: spec, dispatch: dispatch)
        case .card(let spec): CardRenderer(spec: spec, dispatch: dispatch)
        case .button(let spec): ButtonRenderer(spec: spec, dispatch: dispatch)
        case .tabGroup(let spec): TabGroupRenderer(spec: spec, dispatch: dispatch)
        case .chipFilter(let spec): ChipFilterRenderer(spec: spec, dispatch: dispatch)
        case .emptyState(let spec): EmptyStateRenderer(spec: spec, dispatch: dispatch)
        case .unknown: EmptyView()
        }
    }
}
