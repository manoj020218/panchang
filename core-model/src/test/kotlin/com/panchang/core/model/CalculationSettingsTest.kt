package com.panchang.core.model

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class CalculationSettingsTest {
    @Test
    fun defaultsPreserveUndecidedConventions() {
        val settings = CalculationSettings()

        assertEquals(AyanamsaType.UNSPECIFIED, settings.ayanamsaType)
        assertEquals(MonthSystem.UNSPECIFIED, settings.monthSystem)
        assertEquals(DayBoundaryRule.UNSPECIFIED, settings.dayBoundaryRule)
        assertEquals(SunriseDefinition.UNSPECIFIED, settings.sunriseDefinition)
        assertEquals(DisplayLanguage.ENGLISH, settings.displayLanguage)
        assertEquals(HourFormat.TWENTY_FOUR_HOUR, settings.hourFormat)
        assertTrue(settings.calendarOutputs.contains(CalendarOutput.VEDIC))
    }

    @Test(expected = IllegalArgumentException::class)
    fun requiresAtLeastOneCalendarOutput() {
        CalculationSettings(calendarOutputs = emptySet())
    }
}
