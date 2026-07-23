import Foundation
import Testing
@testable import ScreenTransport

private struct StubError: Error {}

@Suite("MockScreenService")
struct MockScreenServiceTests {

    private let validScreenJSON = """
    {"schemaVersion":1,"id":"appointments","route":"appointments","background":"color.surfaceMuted","sections":[]}
    """

    @Test("reads and decodes the asset for the requested route")
    func readsAndDecodesRequestedRoute() async throws {
        let json = validScreenJSON
        let service = MockScreenService { path in
            #expect(path == "sdui/screens/appointments")
            return json
        }

        let result = await service.screen(route: "appointments")

        switch result {
        case .success(let screen):
            #expect(screen.route == "appointments")
        case .failure(let error):
            Issue.record("expected success, got \(error)")
        }
    }

    @Test("a missing or malformed asset surfaces as a failure, never a thrown exception")
    func missingAssetSurfacesAsFailure() async {
        let service = MockScreenService { _ in throw StubError() }

        let result = await service.screen(route: "does-not-exist")

        switch result {
        case .success:
            Issue.record("expected failure")
        case .failure:
            break
        }
    }
}
