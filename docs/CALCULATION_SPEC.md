# Calculation Spec

## Current State

Milestone 1 implements the immutable request/result models and calculation
settings, but no Panchang or astronomical calculations are implemented yet.

This file defines the guardrails for upcoming work so later milestones do not
silently invent conventions.

## Non-Negotiable Rules

- Use UTC `Instant` internally wherever practical
- Keep timezone handling explicit and separate from astronomical calculations
- Distinguish UTC time, civil local time, local mean solar time, and apparent solar time
- Do not call web APIs for Panchang, sunrise, sunset, or astronomical values
- Every formula must document units, valid input range, and source/reference
- Every implemented calculation must receive automated tests before being trusted

## Planned Core Request Shape

```kotlin
PanchangEngine.calculate(
    request.instant,
    request.location,
    request.settings
)
```

The long-term result should be a single immutable `PanchangResult`. Milestone 1
already defines `ChronometryInstant`, `GeoLocation`, `CalculationSettings`,
`PanchangRequest`, and the pending-field `PanchangResult` skeleton.

## Pending Convention Decisions

These must remain explicit and configurable rather than guessed:

- `AyanamsaType`
- `MonthSystem` (`Amanta`, `Purnimanta`, others if needed)
- `DayBoundaryRule`
- `SunriseDefinition`
- Vikram Samvat rule set
- Ghati interpretation details where conventions differ

## Extracted Reference Inputs

The local marketing PDF `Kalyan (1).pdf` contains product claims that are useful
as planning inputs and later validation targets:

- 24 hours = 60 Ghatis
- 1 Ghati = 24 minutes = 60 Pal
- 1 Pal = 60 Vipal
- 1 hour = 2.5 Ghati
- 1 minute = 2.5 Pal
- 1 second = 2.5 Vipal
- the display should show day/night clearly on a 24-hour layout
- the hour indication is expected to correspond to real-time sun position
  against Rashi and Nakshatra rings
- three calendar views are expected: Solar, Vedic, and Gregorian
- day-name changeover may differ by calendar context

Use these as requirement candidates only. Do not treat the PDF as the final
authority for astronomical algorithms or historical rule choices.

## Planned Display/Data Requirements

Later milestones should preserve room in the data model for:

- standard civil time and GPS/local time side by side
- dual formatted chronometry values (`HH:MM:SS` and `Ghati:Pal:Vipal`)
- moving Nakshatra, Nirayana Rashi, and Sayana Rashi display elements
- sunrise, sunset, moon phase, and planetary-position outputs where approved
  by scope and validated references

## Milestone Sequence

1. Core models
2. Time engine
3. Solar calculations
4. Lunar calculations
5. Core Panchang calculations
6. Calendar layer
7. Persistence
8. Minimal debug UI
9. Offline robustness
10. Update client
