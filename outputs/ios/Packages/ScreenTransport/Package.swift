// swift-tools-version: 6.0
import PackageDescription

let package = Package(
    name: "ScreenTransport",
    platforms: [.iOS(.v17), .macOS(.v14)],
    products: [
        .library(name: "ScreenTransport", targets: ["ScreenTransport"]),
    ],
    dependencies: [
        .package(path: "../SDUIEngine"),
    ],
    targets: [
        .target(name: "ScreenTransport", dependencies: ["SDUIEngine"]),
        .testTarget(name: "ScreenTransportTests", dependencies: ["ScreenTransport"]),
    ]
)
