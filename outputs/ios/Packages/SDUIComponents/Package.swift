// swift-tools-version: 6.0
import PackageDescription

let package = Package(
    name: "SDUIComponents",
    platforms: [.iOS(.v17), .macOS(.v14)],
    products: [
        .library(name: "SDUIComponents", targets: ["SDUIComponents"]),
    ],
    dependencies: [
        .package(path: "../SDUIEngine"),
        .package(path: "../DesignSystem"),
    ],
    targets: [
        .target(name: "SDUIComponents", dependencies: ["SDUIEngine", "DesignSystem"]),
    ]
)
