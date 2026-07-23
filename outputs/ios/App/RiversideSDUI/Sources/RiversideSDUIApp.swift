import SwiftUI
import ScreenTransport
import DesignSystem

@main
struct RiversideSDUIApp: App {
    private let screenService: ScreenService = MockScreenService(
        assetReader: bundleScreenAssetReader(bundle: .main)
    )

    var body: some Scene {
        WindowGroup {
            RiversideTheme {
                RiversideApp(screenService: screenService)
            }
        }
    }
}
