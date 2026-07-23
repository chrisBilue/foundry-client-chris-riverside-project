import SwiftUI
import SDUIEngine
import ScreenTransport
import DesignSystem

/// The app shell: the 4-tab `TabView` in the real order, and the ONE dispatcher every screen's
/// Actions flow through at the shell level — the only place that knows about tab selection.
struct RiversideApp: View {
    let screenService: ScreenService
    @State private var selectedTab: String = tabs.first?.route ?? "appointments"

    var body: some View {
        TabView(selection: $selectedTab) {
            ForEach(tabs) { tab in
                SduiTabScreen(route: tab.route, dispatch: dispatch, screenService: screenService)
                    .tabItem {
                        Label(tab.label, systemImage: RiversideAssets.symbolName(for: tab.logicalIcon))
                    }
                    .tag(tab.route)
            }
        }
    }

    // `navigate` switches tabs (this app has no deeper nav stack — every route is a tab).
    // `refresh` is handled locally by `SduiTabScreen`; reaching here for anything else (`noop`,
    // `unknown`) is a safe no-op rather than a crash.
    private func dispatch(_ action: Action) {
        if case .navigate(let route) = action {
            selectedTab = route
        }
    }
}
