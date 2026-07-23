import Observation
import SDUIEngine
import ScreenTransport

enum UiState {
    case loading
    case content(Screen)
    case error(String)
}

/// `@Observable`, not `ObservableObject`/`@Published` (V36) — one instance per tab's own nav
/// destination, matching Android's `hiltViewModel()` per-back-stack-entry scoping so all 4 tabs
/// get independent state for free.
@Observable
@MainActor
final class SduiScreenViewModel {
    private(set) var state: UiState = .loading
    private let screenService: ScreenService

    init(screenService: ScreenService) {
        self.screenService = screenService
    }

    func load(route: String) async {
        state = .loading
        await fetch(route: route)
    }

    func refresh(route: String) async {
        await fetch(route: route)
    }

    private func fetch(route: String) async {
        switch await screenService.screen(route: route) {
        case .success(let screen): state = .content(screen)
        case .failure(let error): state = .error(error.localizedDescription)
        }
    }
}
