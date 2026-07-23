import SDUIEngine

/// The data layer's only public API for fetching a screen payload (one per nav route).
public protocol ScreenService: Sendable {
    func screen(route: String) async -> Result<Screen, Error>
}
