# Aether Android

### One platform. Multiple Possibilities.

Aether is an adaptive Android app designed to bring a customizable workspace, intelligent tools, and unified controls into one consistent experience.

Built with Kotlin and Jetpack Compose, Aether follows the same core product structure across Android and iOS while respecting each platform's design conventions.

---

## Overview

| | |
|---|---|
| **Platform** | Android |
| **Current version** | 1.0.0-beta.1 |
| **Release channel** | Public Beta |
| **Development status** | Early development |
| **Minimum Android version** | Android 8.0 (API 26) |

## App Navigation

Aether uses the same five primary navigation sections as the iOS version:

| Section | Direction |
|---|---|
| **Home** | Welcome screen and customizable cards |
| **Space** | Personal workspace |
| **Intelligence** | AI assistance and information analysis |
| **Control** | Unified controls and quick access |
| **Settings** | Preferences and configuration |

Home customization is implemented in the current Android build. Space, Intelligence, Control, and Settings currently display placeholder screens while their features are developed.

## Home Cards

The Home experience includes five customizable cards:

- Your Space
- Intelligence
- Control
- Creator
- Adaptive Space

Cards can be shown or hidden, reordered, and restored to their default arrangement. Layout preferences are saved locally on the device.

**Creator is a Home card and planned core component, not a top-level navigation section.** This matches the current iOS navigation structure.

## Planned Core Components

| Component | Direction |
|---|---|
| **Aether Intelligence** | AI assistance and information analysis |
| **Aether Adaptive** | An adaptable workspace and interface |
| **Aether Control** | Unified controls and quick access |
| **Aether Creator** | Customizable modules and personal workspaces |
| **Aether Core** | Settings, preferences, and foundational services |

These describe the project's intended direction; not all components are implemented in the current beta.

## Cross-Platform Consistency

Aether Android and Aether iOS share the same product architecture, navigation model, and core feature direction. Their interfaces are implemented natively with Jetpack Compose and SwiftUI respectively.

See [the Cross-Platform Consistency Plan](https://github.com/AetherDeveloper449/Aether-Android/blob/main/docs/CROSS_PLATFORM_CONSISTENCY.md).

## Design Philosophy

Aether follows an **adaptive**, **minimal**, and **unified** design philosophy.

## Technology

- **Language:** Kotlin
- **UI framework:** Jetpack Compose
- **Design system:** Material 3
- **Build system:** Gradle

## Platform Requirements

| Requirement | Version |
|---|---|
| Minimum Android | Android 8.0 (API 26) |
| Target Android | Android 15 (API 35) |
| Java | JDK 17 |

## Building

- JDK 17
- Gradle 8.9
- Android SDK 35

~~~bash
gradle --no-daemon assembleDebug
~~~

Output: app/build/outputs/apk/debug/app-debug.apk

## Current Release

- **Version:** 1.0.0-beta.1
- **Release channel:** Public Beta

## Installation

[**Aether Android — GitHub Releases**](https://github.com/AetherDeveloper449/Aether-Android/releases)

## Feedback

[GitHub Issues](https://github.com/AetherDeveloper449/Aether-Android/issues)

## License

License information will be announced separately.

---

**One platform. Multiple Possibilities.**

© 2026 Aether. All rights reserved.
