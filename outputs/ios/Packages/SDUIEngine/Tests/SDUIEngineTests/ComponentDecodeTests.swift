import Foundation
import Testing
@testable import SDUIEngine

@Suite("Component decode")
struct ComponentDecodeTests {

    private func decode(_ json: String) throws -> Component {
        try JSONDecoder().decode(Component.self, from: Data(json.utf8))
    }

    @Test("every catalogue type decodes to its own case, not .unknown")
    func everyCatalogueTypeDecodes() throws {
        let samples: [String: String] = [
            "text": #"{"type":"text","value":"hi"}"#,
            "heading": #"{"type":"heading","value":"hi"}"#,
            "icon": #"{"type":"icon","asset":"icon-calendar"}"#,
            "avatar": #"{"type":"avatar","initials":"AB"}"#,
            "badge": #"{"type":"badge","label":"Confirmed","tone":"success"}"#,
            "spacer": #"{"type":"spacer"}"#,
            "divider": #"{"type":"divider"}"#,
            "verticalStack": #"{"type":"verticalStack","children":[]}"#,
            "horizontalStack": #"{"type":"horizontalStack","children":[]}"#,
            "card": #"{"type":"card","children":[]}"#,
            "button": #"{"type":"button","label":"Go","action":{"type":"refresh"}}"#,
            "tabGroup": #"{"type":"tabGroup","tabs":[{"title":"A","content":[]}]}"#,
            "chipFilter": #"{"type":"chipFilter","groups":[{"label":"All clinics","content":[]}]}"#,
            "emptyState": #"{"type":"emptyState","icon":"icon-inbox","heading":"Empty"}"#,
        ]

        #expect(Set(samples.keys) == ComponentTypes.all)

        for (type, json) in samples {
            let decoded = try decode(json)
            if case .unknown = decoded {
                Issue.record("\(type) decoded to .unknown, expected its own case")
            }
        }
    }

    @Test("an unrecognised type decodes to .unknown instead of throwing")
    func unrecognisedTypeDecodesToUnknown() throws {
        let decoded = try decode(#"{"type":"futureWidget","someField":"x"}"#)
        guard case .unknown(let type) = decoded else {
            Issue.record("expected .unknown, got \(decoded)")
            return
        }
        #expect(type == "futureWidget")
    }

    @Test("a node with no type at all decodes to .unknown instead of throwing")
    func missingTypeDecodesToUnknown() throws {
        let decoded = try decode(#"{"value":"no type here"}"#)
        guard case .unknown = decoded else {
            Issue.record("expected .unknown, got \(decoded)")
            return
        }
    }

    @Test("nested children decode recursively through the same polymorphic decode path")
    func nestedChildrenDecodeRecursively() throws {
        let decoded = try decode(
            #"""
            {"type":"horizontalStack","alignment":"spaceBetween","children":[
                {"type":"text","value":"left"},
                {"type":"badge","label":"right","tone":"neutral"}
            ]}
            """#
        )
        guard case .horizontalStack(let stack) = decoded else {
            Issue.record("expected .horizontalStack, got \(decoded)")
            return
        }
        #expect(stack.children.count == 2)
        guard case .text = stack.children[0] else {
            Issue.record("expected first child .text, got \(stack.children[0])")
            return
        }
        guard case .badge = stack.children[1] else {
            Issue.record("expected second child .badge, got \(stack.children[1])")
            return
        }
    }

    @Test("avatar with neither initials nor imageAsset fails fast (contract bug)")
    func avatarMissingBothFieldsThrows() throws {
        #expect(throws: (any Error).self) {
            try decode(#"{"type":"avatar"}"#)
        }
    }

    @Test("emptyState with buttonLabel but no buttonAction fails fast (contract bug)")
    func emptyStateHalfButtonThrows() throws {
        #expect(throws: (any Error).self) {
            try decode(#"{"type":"emptyState","icon":"icon-inbox","heading":"Empty","buttonLabel":"Go"}"#)
        }
    }
}

@Suite("Action decode")
struct ActionDecodeTests {

    private func decode(_ json: String) throws -> Action {
        try JSONDecoder().decode(Action.self, from: Data(json.utf8))
    }

    @Test("navigate decodes its route")
    func navigateDecodesRoute() throws {
        let decoded = try decode(#"{"type":"navigate","route":"book"}"#)
        guard case .navigate(let route) = decoded else {
            Issue.record("expected .navigate, got \(decoded)")
            return
        }
        #expect(route == "book")
    }

    @Test("refresh and noop decode to their bare cases")
    func refreshAndNoopDecode() throws {
        guard case .refresh = try decode(#"{"type":"refresh"}"#) else {
            Issue.record("expected .refresh")
            return
        }
        guard case .noop = try decode(#"{"type":"noop"}"#) else {
            Issue.record("expected .noop")
            return
        }
    }

    @Test("removed action types (reschedule/cancelAppointment/joinCall) decode to .unknown, never throw")
    func removedActionTypesDecodeToUnknown() throws {
        for removed in ["reschedule", "cancelAppointment", "joinCall"] {
            let decoded = try decode(#"{"type":"\#(removed)"}"#)
            guard case .unknown(let type) = decoded else {
                Issue.record("expected .unknown for removed type \(removed), got \(decoded)")
                return
            }
            #expect(type == removed)
        }
    }
}
