import DesignSystem

struct TabSpec: Identifiable {
    let route: String
    let label: String
    let logicalIcon: String
    var id: String { route }
}

/// Real tab order — confirmed against `RFH Test app design.pdf`'s bottom nav (see
/// `Requirements/Shell/visual-spec.md`, ported unchanged from the Android build).
let tabs: [TabSpec] = [
    TabSpec(route: "appointments", label: "Appointments", logicalIcon: "icon-tab-appointments"),
    TabSpec(route: "book", label: "Book", logicalIcon: "icon-tab-book"),
    TabSpec(route: "messages", label: "Messages", logicalIcon: "icon-tab-messages"),
    TabSpec(route: "profile", label: "Profile", logicalIcon: "icon-tab-profile"),
]
