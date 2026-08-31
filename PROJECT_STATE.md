Current milestone
Milestone 1 complete

Completed
- Native Android app bootstrap remains working
- Added pure `core-model` module for immutable domain types
- Implemented `GeoLocation`, `CalculationSettings`, `ChronometryInstant`, `PanchangRequest`, and `PanchangResult`
- Added validation/value-object tests for model defaults and pending milestone coverage
- Preserved PDF-derived ring/time/calendar requirements in planning docs without treating them as formulas

Tests passing
- `:core-model:test`
- `assembleDebug`
- `testDebugUnitTest`

Known issues
- Panchang calculation engine is still not implemented
- Convention-dependent rules are still intentionally undefined

Next task
- Start Milestone 2 with UTC conversion, timezone handling, Julian Day, local mean solar time, and Ghati/Pala/Vipala conversion

Important technical decisions
- Product is Android-native and local-first
- Runtime calculations must not depend on VPS or internet
- `core-model` is a pure domain module and remains independent of Android UI code
- `PanchangResult` uses explicit pending fields so later milestones do not silently invent unsupported outputs
