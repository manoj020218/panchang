# Architecture

## Product Model

The Android device is the product. It must keep working without internet
connectivity, VPS access, or cloud calculation services.

Core flow:

`Clock -> Local Calculation Engine -> Display`

Not acceptable:

`Clock -> Internet -> VPS -> Panchang API -> Display`

## Current Repository Shape

After Milestone 1 the repository stays intentionally small:

- `app/` for native Android bootstrap
- `core-model/` for immutable domain request/result models
- `docs/` for architecture, calculation, and dependency decisions

No calculation, storage, or networking modules beyond `core-model/` are created
yet.

## Target Module Direction

Later milestones should move toward:

- `app/`
- `core-model/`
- `core-time/`
- `core-astronomy/`
- `core-panchang/`
- `core-chronometry/`
- `core-storage/`
- `core-update/`
- `core-validation/`

Modules should be added only when real code justifies the split.

## Dependency Rules

- UI depends on domain outputs, not on formulas
- Panchang logic depends on astronomy/time primitives
- Astronomy/time logic depends on pure calculations
- Storage and networking must not be required by the calculation engine
- Normal display operation must not call external APIs

## Immediate Next Step

Milestone 2 should implement UTC conversion, timezone handling, Julian Day,
local mean solar time, and Ghati/Pala/Vipala conversion on top of the
`core-model` request/result types.

## Product Reference Notes

The local marketing PDF `Kalyan (1).pdf` adds product-level requirements that
should shape later milestones:

- 24-hour dial layout
- direction-specific installation, intended for south-wall mounting
- ring model for 27 Nakshatras, 12 Nirayana Rashis, 12 Sayana Rashis,
  Ghatika ring, and inner civil-time ring
- simultaneous numeric display of standard time and GPS/local time
- simultaneous numeric display of `HH:MM:SS` and `Ghati:Pal:Vipal`

These are planning inputs for the future display/debug models. They do not
override the rule that astronomical calculations must be implemented from
documented, testable references.
