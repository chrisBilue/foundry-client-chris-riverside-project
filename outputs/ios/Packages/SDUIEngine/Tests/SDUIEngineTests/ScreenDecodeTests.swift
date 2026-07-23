import Foundation
import Testing
@testable import SDUIEngine

@Suite("Screen decode")
struct ScreenDecodeTests {

    @Test("a minimal screen with an empty sections array decodes without throwing")
    func minimalScreenDecodes() throws {
        let json = #"""
        {
            "schemaVersion": 1,
            "id": "book",
            "route": "book",
            "background": "color.surfaceMuted",
            "contentPadding": "spacing.md",
            "sections": []
        }
        """#
        let screen = try JSONDecoder().decode(Screen.self, from: Data(json.utf8))
        #expect(screen.route == "book")
        #expect(screen.header == nil)
        #expect(screen.sections.isEmpty)
    }

    @Test("a screen with a non-pinned two-line header decodes its component stack")
    func headerDecodesComponentStack() throws {
        let json = #"""
        {
            "schemaVersion": 1,
            "id": "appointments",
            "route": "appointments",
            "background": "color.surfaceMuted",
            "contentPadding": "spacing.md",
            "header": {
                "pinned": false,
                "components": [
                    {"type": "text", "value": "Hi, Sarah Whitmore", "style": "type.bodySm", "color": "color.textSecondary"},
                    {"type": "heading", "value": "Upcoming appointments", "style": "type.headingLg", "color": "color.textPrimary"}
                ]
            },
            "sections": []
        }
        """#
        let screen = try JSONDecoder().decode(Screen.self, from: Data(json.utf8))
        let header = try #require(screen.header)
        #expect(header.pinned == false)
        #expect(header.components.count == 2)
    }

    @Test("an unknown node inside a section's components is skipped, siblings still decode")
    func unknownNodeInSectionDoesNotThrow() throws {
        let json = #"""
        {
            "schemaVersion": 1,
            "id": "appointments",
            "route": "appointments",
            "background": "color.surfaceMuted",
            "contentPadding": "spacing.md",
            "sections": [
                {
                    "id": "s1",
                    "components": [
                        {"type": "text", "value": "known"},
                        {"type": "futureWidget", "someField": "x"}
                    ]
                }
            ]
        }
        """#
        let screen = try JSONDecoder().decode(Screen.self, from: Data(json.utf8))
        #expect(screen.sections[0].components.count == 2)
        guard case .unknown(let type) = screen.sections[0].components[1] else {
            Issue.record("expected second component to decode to .unknown")
            return
        }
        #expect(type == "futureWidget")
    }
}
