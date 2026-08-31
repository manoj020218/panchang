# Panchang

Offline-first Android appliance for Panchang, Indian chronometry, and related
astronomical display data.

## Status

Milestone 1 core models completed on 2026-08-31.

## Direction

- Android-native only
- Local-first calculation engine
- No runtime dependency on VPS or cloud APIs for normal operation
- Jetpack Compose UI after the core engine is validated

## Stack

- Kotlin
- Jetpack Compose
- Gradle Kotlin DSL
- AndroidX

Room, DataStore, WorkManager, OkHttp, and calculation modules will be added in
later milestones when their responsibilities are needed.

## Repository Layout

- `app/`: minimal Android bootstrap application
- `core-model/`: immutable domain models and result skeletons
- `docs/ARCHITECTURE.md`: target architecture and dependency rules
- `docs/CALCULATION_SPEC.md`: calculation scope and pending convention choices
- `docs/THIRD_PARTY.md`: dependency and licensing notes
- `PROJECT_STATE.md`: short handoff state for future Codex sessions

## Build

This project expects an Android SDK installation. Either set `ANDROID_HOME` /
`ANDROID_SDK_ROOT` or create a local `local.properties` with the SDK path.

Example PowerShell session:

```powershell
$env:ANDROID_HOME = 'C:\Users\User\AppData\Local\Android\Sdk'
$env:ANDROID_SDK_ROOT = $env:ANDROID_HOME
.\gradlew.bat :core-model:test
.\gradlew.bat assembleDebug
.\gradlew.bat testDebugUnitTest
```

## Current Scope

The repository currently contains the native Android bootstrap plus a pure
domain `core-model` module for request/result types and convention settings.
Panchang calculation logic starts in Milestone 2 with the time engine and then
continues into astronomy and Panchang calculations.
