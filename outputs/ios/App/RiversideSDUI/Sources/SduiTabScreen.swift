import SwiftUI
import SDUIEngine
import SDUIComponents
import ScreenTransport
import DesignSystem

/// The generic "load route → render payload" glue every tab shares (no per-feature view) — each
/// tab instance owns its own `SduiScreenViewModel`, so all 4 tabs get independent state for free.
struct SduiTabScreen: View {
    let route: String
    let dispatch: (Action) -> Void
    @State private var viewModel: SduiScreenViewModel

    init(route: String, dispatch: @escaping (Action) -> Void, screenService: ScreenService) {
        self.route = route
        self.dispatch = dispatch
        _viewModel = State(initialValue: SduiScreenViewModel(screenService: screenService))
    }

    var body: some View {
        Group {
            switch viewModel.state {
            case .loading:
                LoadingStateView()
            case .content(let screen):
                SduiScreen(screen: screen, dispatch: localDispatch)
            case .error(let message):
                ErrorStateView(message: message, onRetry: {
                    Task { await viewModel.load(route: route) }
                })
            }
        }
        .task(id: route) {
            await viewModel.load(route: route)
        }
    }

    // `refresh` is intercepted here (this tab knows its own route + view model); everything else
    // is forwarded to the shell's dispatcher (navigate / noop / unknown).
    private func localDispatch(_ action: Action) {
        if case .refresh = action {
            Task { await viewModel.refresh(route: route) }
        } else {
            dispatch(action)
        }
    }
}

private struct LoadingStateView: View {
    @Environment(\.riversideColors) private var colors

    var body: some View {
        ProgressView()
            .tint(RiversideTokens.color("color.primary", in: colors))
            .frame(maxWidth: .infinity, maxHeight: .infinity)
    }
}

private struct ErrorStateView: View {
    let message: String
    let onRetry: () -> Void
    @Environment(\.riversideColors) private var colors

    var body: some View {
        VStack(spacing: RiversideTokens.spacing("spacing.sm")) {
            Text("Something went wrong")
                .font(RiversideTokens.font("type.headingSm"))
                .foregroundStyle(RiversideTokens.color("color.textPrimary", in: colors))
            Text(message)
                .font(RiversideTokens.font("type.bodySm"))
                .foregroundStyle(RiversideTokens.color("color.textSecondary", in: colors))
                .multilineTextAlignment(.center)
            Button("Retry", action: onRetry)
                .buttonStyle(.borderedProminent)
                .tint(RiversideTokens.color("color.primary", in: colors))
        }
        .padding(RiversideTokens.spacing("spacing.lg"))
        .frame(maxWidth: .infinity, maxHeight: .infinity)
    }
}
