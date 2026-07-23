import Foundation

/// The closed component catalogue — see `docs/SCHEMA.md` / `port/contract/catalogue.md`.
/// Discriminated on the wire by a `type` string; any type outside this closed set decodes to
/// `.unknown` instead of throwing (V5/V2), so `NodeView` can skip just that node and render its
/// siblings. Mirrors `com.riverside.clinic.sdui.schema.Component` on the Android side type-for-type
/// and field-for-field — the SAME fixture JSON under `fixtures/screens/*.json` decodes through both.
public enum Component: Sendable, Hashable {
    case text(TextSpec)
    case heading(HeadingSpec)
    case icon(IconSpec)
    case avatar(AvatarSpec)
    case badge(BadgeSpec)
    case spacer(SpacerSpec)
    case divider(DividerSpec)
    case verticalStack(StackSpec)
    case horizontalStack(StackSpec)
    case card(CardSpec)
    case button(ButtonSpec)
    case tabGroup(TabGroupSpec)
    case chipFilter(ChipFilterSpec)
    case emptyState(EmptyStateSpec)

    /// Forward-compat fallback for any `type` string outside the closed catalogue (V5).
    case unknown(type: String)
}

// MARK: - Per-type spec structs (one per catalogue entry; required fields throw when missing —
// the deliberate "malformed known field fails fast" half of the strict-vs-graceful split, matching
// the Android decoder's behaviour for this same contract).

public struct TextSpec: Sendable, Hashable, Decodable {
    public let value: String
    public let style: String
    public let color: String
    public let maxLines: Int?

    private enum CodingKeys: String, CodingKey { case value, style, color, maxLines }

    public init(from decoder: Decoder) throws {
        let c = try decoder.container(keyedBy: CodingKeys.self)
        value = try c.decode(String.self, forKey: .value)
        style = try c.decodeIfPresent(String.self, forKey: .style) ?? "type.bodyMd"
        color = try c.decodeIfPresent(String.self, forKey: .color) ?? "color.textPrimary"
        maxLines = try c.decodeIfPresent(Int.self, forKey: .maxLines)
    }
}

public struct HeadingSpec: Sendable, Hashable, Decodable {
    public let value: String
    public let style: String
    public let color: String

    private enum CodingKeys: String, CodingKey { case value, style, color }

    public init(from decoder: Decoder) throws {
        let c = try decoder.container(keyedBy: CodingKeys.self)
        value = try c.decode(String.self, forKey: .value)
        style = try c.decodeIfPresent(String.self, forKey: .style) ?? "type.headingSm"
        color = try c.decodeIfPresent(String.self, forKey: .color) ?? "color.textPrimary"
    }
}

public struct IconSpec: Sendable, Hashable, Decodable {
    public let asset: String
    public let tint: String?
    public let size: String

    private enum CodingKeys: String, CodingKey { case asset, tint, size }

    public init(from decoder: Decoder) throws {
        let c = try decoder.container(keyedBy: CodingKeys.self)
        asset = try c.decode(String.self, forKey: .asset)
        tint = try c.decodeIfPresent(String.self, forKey: .tint) ?? "color.textSecondary"
        size = try c.decodeIfPresent(String.self, forKey: .size) ?? "icon.md"
    }
}

public struct AvatarSpec: Sendable, Hashable, Decodable {
    public let initials: String?
    public let imageAsset: String?
    public let background: String
    public let size: String

    private enum CodingKeys: String, CodingKey { case initials, imageAsset, background, size }

    public init(from decoder: Decoder) throws {
        let c = try decoder.container(keyedBy: CodingKeys.self)
        initials = try c.decodeIfPresent(String.self, forKey: .initials)
        imageAsset = try c.decodeIfPresent(String.self, forKey: .imageAsset)
        background = try c.decodeIfPresent(String.self, forKey: .background) ?? "color.primaryMuted"
        size = try c.decodeIfPresent(String.self, forKey: .size) ?? "avatar.md"
        guard initials != nil || imageAsset != nil else {
            throw DecodingError.dataCorrupted(
                DecodingError.Context(
                    codingPath: decoder.codingPath,
                    debugDescription: "avatar requires at least one of initials/imageAsset (contract bug, fails fast)"
                )
            )
        }
    }
}

public struct BadgeSpec: Sendable, Hashable, Decodable {
    public let label: String
    public let tone: String

    private enum CodingKeys: String, CodingKey { case label, tone }

    public init(from decoder: Decoder) throws {
        let c = try decoder.container(keyedBy: CodingKeys.self)
        label = try c.decode(String.self, forKey: .label)
        tone = try c.decodeIfPresent(String.self, forKey: .tone) ?? "neutral"
    }
}

public struct SpacerSpec: Sendable, Hashable, Decodable {
    public let size: String

    private enum CodingKeys: String, CodingKey { case size }

    public init(from decoder: Decoder) throws {
        let c = try decoder.container(keyedBy: CodingKeys.self)
        size = try c.decodeIfPresent(String.self, forKey: .size) ?? "spacing.md"
    }
}

public struct DividerSpec: Sendable, Hashable, Decodable {
    public let color: String

    private enum CodingKeys: String, CodingKey { case color }

    public init(from decoder: Decoder) throws {
        let c = try decoder.container(keyedBy: CodingKeys.self)
        color = try c.decodeIfPresent(String.self, forKey: .color) ?? "color.divider"
    }
}

/// Shared shape for both `verticalStack` and `horizontalStack` (structurally identical on the
/// wire; the enum case is what tells `NodeView` which axis to lay out).
public struct StackSpec: Sendable, Hashable, Decodable {
    public let children: [Component]
    public let spacing: String?
    public let alignment: String

    private enum CodingKeys: String, CodingKey { case children, spacing, alignment }

    public init(from decoder: Decoder) throws {
        let c = try decoder.container(keyedBy: CodingKeys.self)
        children = try c.decode([Component].self, forKey: .children)
        spacing = try c.decodeIfPresent(String.self, forKey: .spacing)
        alignment = try c.decodeIfPresent(String.self, forKey: .alignment) ?? "start"
    }
}

public struct CardSpec: Sendable, Hashable, Decodable {
    public let children: [Component]
    public let padding: String
    public let background: String
    public let corner: String
    public let elevation: String
    public let action: Action?

    private enum CodingKeys: String, CodingKey { case children, padding, background, corner, elevation, action }

    public init(from decoder: Decoder) throws {
        let c = try decoder.container(keyedBy: CodingKeys.self)
        children = try c.decode([Component].self, forKey: .children)
        padding = try c.decodeIfPresent(String.self, forKey: .padding) ?? "spacing.md"
        background = try c.decodeIfPresent(String.self, forKey: .background) ?? "color.surface"
        corner = try c.decodeIfPresent(String.self, forKey: .corner) ?? "radius.md"
        elevation = try c.decodeIfPresent(String.self, forKey: .elevation) ?? "elevation.sm"
        action = try c.decodeIfPresent(Action.self, forKey: .action)
    }
}

public struct ButtonSpec: Sendable, Hashable, Decodable {
    public let label: String
    public let action: Action
    public let style: String
    public let enabled: Bool

    private enum CodingKeys: String, CodingKey { case label, action, style, enabled }

    public init(from decoder: Decoder) throws {
        let c = try decoder.container(keyedBy: CodingKeys.self)
        label = try c.decode(String.self, forKey: .label)
        action = try c.decode(Action.self, forKey: .action)
        style = try c.decodeIfPresent(String.self, forKey: .style) ?? "primary"
        enabled = try c.decodeIfPresent(Bool.self, forKey: .enabled) ?? true
    }
}

public struct TabGroupSpec: Sendable, Hashable, Decodable {
    public struct Tab: Sendable, Hashable, Decodable {
        public let title: String
        public let content: [Component]
    }

    public let tabs: [Tab]
    public let selectedIndex: Int
    public let sticky: Bool

    private enum CodingKeys: String, CodingKey { case tabs, selectedIndex, sticky }

    public init(from decoder: Decoder) throws {
        let c = try decoder.container(keyedBy: CodingKeys.self)
        tabs = try c.decode([Tab].self, forKey: .tabs)
        selectedIndex = try c.decodeIfPresent(Int.self, forKey: .selectedIndex) ?? 0
        sticky = try c.decodeIfPresent(Bool.self, forKey: .sticky) ?? false
    }
}

/// A horizontally-scrollable row of single-select pill chips — structurally identical to
/// `TabGroupSpec` (every group owns its full content; selection is local UI state) but a
/// visually/interactionally distinct primitive from an underlined tab strip, e.g. Appointments'
/// clinic filter ("All clinics" / "Central" / "North" / "East").
public struct ChipFilterSpec: Sendable, Hashable, Decodable {
    public struct Group: Sendable, Hashable, Decodable {
        public let label: String
        public let content: [Component]
    }

    public let groups: [Group]
    public let selectedIndex: Int

    private enum CodingKeys: String, CodingKey { case groups, selectedIndex }

    public init(from decoder: Decoder) throws {
        let c = try decoder.container(keyedBy: CodingKeys.self)
        groups = try c.decode([Group].self, forKey: .groups)
        selectedIndex = try c.decodeIfPresent(Int.self, forKey: .selectedIndex) ?? 0
    }
}

public struct EmptyStateSpec: Sendable, Hashable, Decodable {
    public let icon: String
    public let heading: String
    public let text: String?
    public let buttonLabel: String?
    public let buttonAction: Action?

    private enum CodingKeys: String, CodingKey { case icon, heading, text, buttonLabel, buttonAction }

    public init(from decoder: Decoder) throws {
        let c = try decoder.container(keyedBy: CodingKeys.self)
        icon = try c.decode(String.self, forKey: .icon)
        heading = try c.decode(String.self, forKey: .heading)
        text = try c.decodeIfPresent(String.self, forKey: .text)
        buttonLabel = try c.decodeIfPresent(String.self, forKey: .buttonLabel)
        buttonAction = try c.decodeIfPresent(Action.self, forKey: .buttonAction)
        guard (buttonLabel == nil) == (buttonAction == nil) else {
            throw DecodingError.dataCorrupted(
                DecodingError.Context(
                    codingPath: decoder.codingPath,
                    debugDescription: "emptyState.buttonLabel/buttonAction are both-or-neither (contract bug, fails fast)"
                )
            )
        }
    }
}

// MARK: - Type-discriminated decode

extension Component: Decodable {
    private enum CodingKeys: String, CodingKey { case type }

    public init(from decoder: Decoder) throws {
        let container = try decoder.container(keyedBy: CodingKeys.self)
        let type = try container.decodeIfPresent(String.self, forKey: .type) ?? ""
        switch type {
        case "text": self = .text(try TextSpec(from: decoder))
        case "heading": self = .heading(try HeadingSpec(from: decoder))
        case "icon": self = .icon(try IconSpec(from: decoder))
        case "avatar": self = .avatar(try AvatarSpec(from: decoder))
        case "badge": self = .badge(try BadgeSpec(from: decoder))
        case "spacer": self = .spacer(try SpacerSpec(from: decoder))
        case "divider": self = .divider(try DividerSpec(from: decoder))
        case "verticalStack": self = .verticalStack(try StackSpec(from: decoder))
        case "horizontalStack": self = .horizontalStack(try StackSpec(from: decoder))
        case "card": self = .card(try CardSpec(from: decoder))
        case "button": self = .button(try ButtonSpec(from: decoder))
        case "tabGroup": self = .tabGroup(try TabGroupSpec(from: decoder))
        case "chipFilter": self = .chipFilter(try ChipFilterSpec(from: decoder))
        case "emptyState": self = .emptyState(try EmptyStateSpec(from: decoder))
        default: self = .unknown(type: type)
        }
    }
}

/// The closed catalogue, as wire type strings — cross-checked against `SDUIComponents`'
/// `ComponentView` switch by test (a missing arm there is a compiler error, not a runtime gap).
public enum ComponentTypes {
    public static let all: Set<String> = [
        "text", "heading", "icon", "avatar", "badge", "spacer", "divider",
        "verticalStack", "horizontalStack", "card", "button", "tabGroup", "chipFilter",
        "emptyState",
    ]
}
