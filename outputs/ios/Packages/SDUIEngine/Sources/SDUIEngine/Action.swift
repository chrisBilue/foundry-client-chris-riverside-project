import Foundation

/// Behaviour is DATA, never executable code (shared SDUI invariant #7) — dispatched by the app
/// shell's single handler to a pre-registered native effect. Decode-only: the client never
/// re-encodes an `Action` back to the wire, so no `type` discriminator lives on the cases
/// themselves. Mirrors `com.riverside.clinic.sdui.schema.Action` on the Android side field-for-field
/// (the same fixture JSON decodes through both) — see `port/contract/schema.md`'s Action taxonomy.
public enum Action: Sendable, Hashable {
    case navigate(route: String)
    case refresh
    case noop

    /// An `Action.type` outside the closed taxonomy (V33: explicit `.unknown` arm, never a bare
    /// `default:` that swallows a new server case). The dispatcher treats this identically to
    /// `.noop` (safe no-op) but keeps the raw type around for telemetry.
    case unknown(type: String)
}

extension Action: Decodable {
    private enum CodingKeys: String, CodingKey {
        case type
        case route
    }

    public init(from decoder: Decoder) throws {
        let container = try decoder.container(keyedBy: CodingKeys.self)
        let type = try container.decodeIfPresent(String.self, forKey: .type) ?? ""
        switch type {
        case "navigate":
            let route = try container.decode(String.self, forKey: .route)
            self = .navigate(route: route)
        case "refresh":
            self = .refresh
        case "noop":
            self = .noop
        default:
            self = .unknown(type: type)
        }
    }
}
