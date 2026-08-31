package com.panchang.core.model

data class CalculationSettings(
    val ayanamsaType: AyanamsaType = AyanamsaType.UNSPECIFIED,
    val monthSystem: MonthSystem = MonthSystem.UNSPECIFIED,
    val dayBoundaryRule: DayBoundaryRule = DayBoundaryRule.UNSPECIFIED,
    val sunriseDefinition: SunriseDefinition = SunriseDefinition.UNSPECIFIED,
    val displayLanguage: DisplayLanguage = DisplayLanguage.ENGLISH,
    val hourFormat: HourFormat = HourFormat.TWENTY_FOUR_HOUR,
    val calendarOutputs: Set<CalendarOutput> = DEFAULT_CALENDAR_OUTPUTS,
    val includeRingPositions: Boolean = true,
) {
    init {
        require(calendarOutputs.isNotEmpty()) {
            "At least one calendar output must be enabled."
        }
    }

    companion object {
        val DEFAULT_CALENDAR_OUTPUTS = linkedSetOf(
            CalendarOutput.GREGORIAN,
            CalendarOutput.INDIAN_NATIONAL,
            CalendarOutput.VIKRAM_SAMVAT,
            CalendarOutput.SAKA_SAMVAT,
            CalendarOutput.VEDIC,
        )
    }
}
