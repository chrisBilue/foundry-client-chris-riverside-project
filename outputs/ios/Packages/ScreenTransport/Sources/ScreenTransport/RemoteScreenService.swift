import Foundation
import SDUIEngine

/// The real `ScreenService`, written against the same protocol as `MockScreenService` but left
/// **unbound** until there is a server to integrate with — swapping mock↔real is a one-line DI
/// change, no renderer/feature edits.
public final class RemoteScreenService: ScreenService {
    private let session: URLSession
    private let baseURL: URL

    public init(session: URLSession = .shared, baseURL: URL) {
        self.session = session
        self.baseURL = baseURL
    }

    public func screen(route: String) async -> Result<Screen, Error> {
        do {
            let url = baseURL.appendingPathComponent("screens/\(route).json")
            let (data, _) = try await session.data(from: url)
            let screen = try JSONDecoder().decode(Screen.self, from: data)
            return .success(screen)
        } catch {
            return .failure(error)
        }
    }
}
