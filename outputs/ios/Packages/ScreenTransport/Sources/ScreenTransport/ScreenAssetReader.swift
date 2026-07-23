import Foundation

/// Reads a bundled text asset by path. Kept as a plain async-closure abstraction (rather than
/// hardcoding `Bundle.main`) so tests can substitute an in-memory reader without touching disk.
public typealias ScreenAssetReader = @Sendable (String) async throws -> String

/// Reads `"<path>"` (e.g. `"sdui/screens/appointments"`) as `<path>.json` from a bundle's
/// resources. The default reader `MockScreenService` is wired with in the app target.
public func bundleScreenAssetReader(bundle: Bundle) -> ScreenAssetReader {
    { path in
        let components = path.split(separator: "/")
        let name = String(components.last ?? "")
        let subdirectory = components.dropLast().joined(separator: "/")
        guard let url = bundle.url(
            forResource: name,
            withExtension: "json",
            subdirectory: subdirectory.isEmpty ? nil : subdirectory
        ) else {
            throw CocoaError(.fileNoSuchFile)
        }
        return try String(contentsOf: url, encoding: .utf8)
    }
}
