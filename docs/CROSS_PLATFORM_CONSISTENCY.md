# Aether Cross-Platform Consistency Plan

**Status:** Phase 1 implementation in progress  
**Principle:** One product architecture, two native implementations.

## Shared navigation

Both platforms use these five primary navigation sections, in this order:

1. Home
2. Space
3. Intelligence
4. Control
5. Settings

**Creator is not a sixth navigation tab.** It is a planned Aether core component and a Home card.

## Shared Home experience

Both platforms should provide:
- Welcome Home header and Aether tagline.
- The same default cards: Your Space, Intelligence, Control, Creator, Adaptive Space.
- Show/hide card controls.
- Card reordering.
- Restore Default Layout.
- Local persistence of Home layout preferences.

## Native implementation

| Area | iOS | Android |
|---|---|---|
| UI framework | SwiftUI | Jetpack Compose |
| Primary navigation | TabView | Material 3 NavigationBar |
| Home customization | Native sheet and list editing | Native dialog and card controls |
| Local layout storage | UserDefaults | SharedPreferences |
| Minimum OS | iOS 18 | Android 8.0 / API 26 |

Visual details may follow platform conventions. Functional behavior and product terminology should remain consistent.

## Feature status baseline

| Feature | iOS | Android |
|---|---|---|
| Five-section navigation | Implemented | Implemented in Phase 1 |
| Welcome Home | Implemented | Implemented in Phase 1 |
| Default Home cards | Implemented | Implemented in Phase 1 |
| Show/hide cards | Implemented | Implemented in Phase 1 |
| Reorder cards | Implemented | Implemented in Phase 1 |
| Restore default layout | Implemented | Implemented in Phase 1 |
| Local layout persistence | Implemented | Implemented in Phase 1 |
| Space, Intelligence, Control, Settings pages | Planned / placeholders | Planned / placeholders |
| Creator component | Planned | Planned |

## Versioning and releases

- Keep the same product version when the same cross-platform milestone is reached.
- Platform builds may be published at different times.
- A platform must not claim a feature until present and tested.
- Keep app version metadata, README, and release notes aligned.
- Platform-specific fixes may ship independently.

## Implementation phases

### Phase 1 — Structural alignment
- Align five primary navigation sections.
- Clarify Creator as a component/Home card, not a navigation tab.
- Align Home card names and default order.
- Align Android displayed version with the beta release label.

### Phase 2 — Functional parity
- Verify card visibility, ordering, reset, and persistence on both platforms.
- Verify every navigation destination.
- Verify supported phone and tablet layouts.

### Phase 3 — Core feature development
- Develop Space, Intelligence, Control, and Settings against shared requirements.
- Develop Creator as a shared core component with native platform entry points.

### Phase 4 — Release parity
- Maintain a shared feature checklist for each beta.
- Test both platforms before claiming cross-platform support.
- Publish platform releases independently when ready.

Any new navigation section, renamed card, or shared feature must be reflected in this plan and both READMEs.
