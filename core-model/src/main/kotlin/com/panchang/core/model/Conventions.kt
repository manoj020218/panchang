package com.panchang.core.model

enum class AyanamsaType {
    UNSPECIFIED,
    LAHIRI,
}

enum class MonthSystem {
    UNSPECIFIED,
    AMANTA,
    PURNIMANTA,
}

enum class DayBoundaryRule {
    UNSPECIFIED,
    MIDNIGHT_TO_MIDNIGHT,
    SUNRISE_TO_SUNRISE,
}

enum class SunriseDefinition {
    UNSPECIFIED,
    APPARENT_DISC_CENTER,
    UPPER_LIMB,
}

enum class DisplayLanguage {
    ENGLISH,
    HINDI,
}

enum class HourFormat {
    TWELVE_HOUR,
    TWENTY_FOUR_HOUR,
}

enum class CalendarOutput {
    GREGORIAN,
    INDIAN_NATIONAL,
    VIKRAM_SAMVAT,
    SAKA_SAMVAT,
    VEDIC,
}

enum class TimeSource {
    SYSTEM_CLOCK,
    MANUAL_ENTRY,
    NETWORK_SYNC,
    REFERENCE_FIXTURE,
}
