# Third-Party Dependencies

## Milestone 0

The bootstrap uses only standard Android build tooling and AndroidX/Kotlin
libraries needed to compile a native Compose application.

## Current Dependencies

| Dependency | Purpose | License |
| --- | --- | --- |
| Android Gradle Plugin | Android build tooling | Apache 2.0 |
| Gradle | Build system | Apache 2.0 |
| Kotlin | Language and Android plugin | Apache 2.0 |
| AndroidX Core / Activity / Lifecycle / Compose | Native Android application framework | Apache 2.0 |
| JUnit 4 | Unit test bootstrap | EPL 1.0 |

## Review Rule

Before adding any astronomical or ephemeris library:

1. inspect the license
2. confirm commercial closed-source use is allowed
3. document the decision here

GPL and AGPL dependencies must not be introduced without explicit approval.
