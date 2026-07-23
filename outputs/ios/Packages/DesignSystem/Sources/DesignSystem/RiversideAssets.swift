import SwiftUI

/// Logical asset name → SF Symbol resolution. Android hand-authored vector drawables for each
/// logical name in `port/contract/assets-map.json`; iOS uses the platform-idiomatic equivalent
/// (system SF Symbols) for the same logical names rather than importing custom vector art — no
/// design-team icon set was supplied (see `assets-map.json`'s own note that these are
/// hand-authored, not ported from a source). An unrecognised logical name falls back to a
/// neutral placeholder glyph, never a crash.
public enum RiversideAssets {
    public static func symbolName(for logicalName: String) -> String {
        switch logicalName {
        case "icon-calendar": "calendar"
        case "icon-clock": "clock"
        case "icon-location": "mappin.and.ellipse"
        case "icon-add": "plus"
        case "icon-tab-appointments": "calendar"
        case "icon-tab-book": "calendar.badge.plus"
        case "icon-tab-messages": "bubble.left.and.bubble.right"
        case "icon-tab-profile": "person.crop.circle"
        case "icon-inbox": "tray"
        default: "questionmark.circle"
        }
    }
}
