import Foundation
import SDUIEngine

/// Serves bundled fixtures from `sdui/screens/<route>.json`. Bound as the default `ScreenService`
/// in the app target until a real server exists.
public final class MockScreenService: ScreenService {
    private let assetReader: ScreenAssetReader

    public init(assetReader: @escaping ScreenAssetReader) {
        self.assetReader = assetReader
    }

    public func screen(route: String) async -> Result<Screen, Error> {
        do {
            let raw = try await assetReader("sdui/screens/\(route)")
            let screen = try JSONDecoder().decode(Screen.self, from: Data(raw.utf8))
            return .success(screen)
        } catch {
            return .failure(error)
        }
    }
}
