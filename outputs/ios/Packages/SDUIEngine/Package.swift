// swift-tools-version: 6.0
import PackageDescription

let package = Package(
    name: "SDUIEngine",
    platforms: [.iOS(.v17), .macOS(.v14)],
    products: [
        .library(name: "SDUIEngine", targets: ["SDUIEngine"]),
    ],
    targets: [
        .target(name: "SDUIEngine"),
        .testTarget(name: "SDUIEngineTests", dependencies: ["SDUIEngine"]),
    ]
)
