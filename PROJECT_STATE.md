Current milestone
Milestone 0 complete

Completed
- Native Android app bootstrap created with Kotlin, Compose, and Gradle Kotlin DSL
- Required milestone documents added
- Local Git repository initialized and linked to GitHub remote
- Kaalaayan marketing PDF requirements extracted into architecture/calculation planning

Tests passing
- `assembleDebug`
- `testDebugUnitTest`

Known issues
- Panchang calculation engine not started
- Convention-dependent rules are still intentionally undefined

Next task
- Start Milestone 1 with `GeoLocation`, `CalculationSettings`, request model, and `PanchangResult` skeleton, including fields needed for dual time formats, ring positioning, and multi-calendar outputs

Important technical decisions
- Product is Android-native and local-first
- Runtime calculations must not depend on VPS or internet
- Repository starts with a single `app` module and splits only when responsibility justifies it
