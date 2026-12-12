// swift-tools-version: 5.9
import PackageDescription
let package = Package(
  name: "dev_gitlive_firebase_config_3_0_0",
  platforms: [
    .iOS("15.0")
  ],
  products: [
    .library(
      name: "dev_gitlive_firebase_config_3_0_0",
      type: .none,
      targets: ["dev_gitlive_firebase_config_3_0_0"]
    )
  ],
  dependencies: [
    .package(
      url: "https://github.com/firebase/firebase-ios-sdk.git",
      from: "13.1.1"
    )
  ],
  targets: [
    .target(
      name: "dev_gitlive_firebase_config_3_0_0",
      dependencies: [
        .product(
          name: "FirebaseRemoteConfig",
          package: "firebase-ios-sdk"
        )
      ]
    )
  ]
)
