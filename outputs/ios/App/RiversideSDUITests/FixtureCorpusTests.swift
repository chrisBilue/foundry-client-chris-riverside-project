import Foundation
import Testing
@testable import SDUIEngine

/// The decode/corpus gate: every bundled fixture must decode against `SDUIEngine.Screen` without
/// throwing, and the Appointments fixture specifically must not silently fall back to
/// `.unknown` anywhere (that would mean a typo'd `type` string in real content). Mirrors
/// Android's `FixtureCorpusTest` over the SAME fixture files (`fixtures/screens/*.json`,
/// bundled into this test target via `project.yml`).
///
/// NOT YET RUN in this environment — no Xcode/iOS SDK installed here to build the app target
/// this test target links against (see the final report's environment-gap note).
@Suite("Fixture corpus")
struct FixtureCorpusTests {

    private let fixtureRoutes = ["appointments", "book", "messages", "profile"]

    private func readFixture(_ route: String) throws -> Data {
        guard let url = Bundle(for: BundleToken.self).url(
            forResource: route,
            withExtension: "json",
            subdirectory: "sdui/screens"
        ) else {
            throw TestFixtureError.missing(route)
        }
        return try Data(contentsOf: url)
    }

    @Test("every bundled fixture decodes without throwing and its route matches its id")
    func everyFixtureDecodes() throws {
        for route in fixtureRoutes {
            let screen = try JSONDecoder().decode(Screen.self, from: try readFixture(route))
            #expect(screen.route == route)
            #expect(screen.id == route)
            #expect(screen.schemaVersion == 1)
        }
    }

    @Test("the appointments fixture uses only catalogue component types, none fall back to .unknown")
    func appointmentsHasNoUnknownComponents() throws {
        let screen = try JSONDecoder().decode(Screen.self, from: try readFixture("appointments"))
        var unknownTypes: [String] = []

        func walk(_ component: Component) {
            if case .unknown(let type) = component {
                unknownTypes.append(type)
            }
            switch component {
            case .verticalStack(let spec), .horizontalStack(let spec):
                spec.children.forEach(walk)
            case .card(let spec):
                spec.children.forEach(walk)
            case .tabGroup(let spec):
                spec.tabs.forEach { $0.content.forEach(walk) }
            case .chipFilter(let spec):
                spec.groups.forEach { $0.content.forEach(walk) }
            default:
                break
            }
        }

        screen.header?.components.forEach(walk)
        screen.sections.forEach { $0.components.forEach(walk) }

        #expect(unknownTypes.isEmpty, "unexpected .unknown component type(s) found: \(unknownTypes)")
    }

    @Test("an unrecognised component type is skipped at decode time, its siblings still decode")
    func unrecognisedTypeIsSkipped() throws {
        let json = """
        {"schemaVersion":1,"id":"t","route":"t","background":"color.surface","sections":[
          {"id":"s","components":[
            {"type":"text","value":"before"},
            {"type":"futureWidget"},
            {"type":"text","value":"after"}
          ]}
        ]}
        """
        let screen = try JSONDecoder().decode(Screen.self, from: Data(json.utf8))
        let components = screen.sections[0].components

        #expect(components.count == 3)
        guard case .text = components[0] else { Issue.record("expected .text"); return }
        guard case .unknown = components[1] else { Issue.record("expected .unknown"); return }
        guard case .text = components[2] else { Issue.record("expected .text"); return }
    }
}

private enum TestFixtureError: Error {
    case missing(String)
}

private final class BundleToken {}
