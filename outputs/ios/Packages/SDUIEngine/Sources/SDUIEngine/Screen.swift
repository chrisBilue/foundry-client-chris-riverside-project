import Foundation

/// `Header.components` renders as a vertical stack (e.g. a small greeting `text` above a big
/// `heading` — Appointments' two-line title block, not a single string + trailing action row).
public struct Header: Sendable, Hashable, Decodable {
    public let components: [Component]
    /// `true` = sticky (stays while the body scrolls), `false` = scrolls with content. Always
    /// set explicitly on the wire — never inferred.
    public let pinned: Bool
}

public struct Section: Sendable, Hashable, Decodable {
    public let id: String
    /// Gap between this section's top-level components; `nil` = no extra gap beyond each
    /// child's own spacing.
    public let spacing: String?
    public let components: [Component]

    private enum CodingKeys: String, CodingKey { case id, spacing, components }

    public init(from decoder: Decoder) throws {
        let c = try decoder.container(keyedBy: CodingKeys.self)
        id = try c.decode(String.self, forKey: .id)
        spacing = try c.decodeIfPresent(String.self, forKey: .spacing)
        components = try c.decodeIfPresent([Component].self, forKey: .components) ?? []
    }
}

/// ```
/// Screen
///  ├─ header?: Header
///  └─ sections: [Section]
///       └─ components: [Component]   (type-discriminated; some types nest more Components)
/// ```
/// Decoded from `fixtures/screens/<route>.json` — the SAME fixture files the Android build
/// consumes (`port/contract/schema.md` is the shared, cross-platform source of truth).
public struct Screen: Sendable, Hashable, Decodable {
    public let schemaVersion: Int
    /// Fixture identity, equal to `route`.
    public let id: String
    /// Nav route key (`appointments`, `book`, `messages`, `profile`).
    public let route: String
    /// Not rendered directly — carried for logging/accessibility. Screen titles render via `header`.
    public let title: String?
    public let header: Header?
    /// The page background colour token — never assumed (a page in the same colour as its cards
    /// makes them invisible).
    public let background: String
    /// Outer screen-edge inset; `nil` means zero.
    public let contentPadding: String?
    public let sections: [Section]
}
