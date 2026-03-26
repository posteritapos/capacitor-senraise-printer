// swift-tools-version: 5.9
import PackageDescription

let package = Package(
    name: "PosteritaCapacitorSenraisePrinter",
    platforms: [.iOS(.v15)],
    products: [
        .library(
            name: "PosteritaCapacitorSenraisePrinter",
            targets: ["SenraisePrinterPlugin"])
    ],
    dependencies: [
        .package(url: "https://github.com/ionic-team/capacitor-swift-pm.git", from: "8.0.0")
    ],
    targets: [
        .target(
            name: "SenraisePrinterPlugin",
            dependencies: [
                .product(name: "Capacitor", package: "capacitor-swift-pm"),
                .product(name: "Cordova", package: "capacitor-swift-pm")
            ],
            path: "ios/Sources/SenraisePrinterPlugin"),
        .testTarget(
            name: "SenraisePrinterPluginTests",
            dependencies: ["SenraisePrinterPlugin"],
            path: "ios/Tests/SenraisePrinterPluginTests")
    ]
)