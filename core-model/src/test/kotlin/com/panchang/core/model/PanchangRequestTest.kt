package com.panchang.core.model

import java.time.Instant
import java.time.ZoneId
import org.junit.Assert.assertEquals
import org.junit.Test

class PanchangRequestTest {
    @Test
    fun requestDefaultsToSystemClockAndDefaultSettings() {
        val request = PanchangRequest(
            instant = ChronometryInstant(
                utcInstant = Instant.parse("2026-08-31T00:00:00Z"),
            ),
            location = GeoLocation(
                latitudeDegrees = 12.9716,
                longitudeDegrees = 77.5946,
                timeZone = ZoneId.of("Asia/Kolkata"),
            ),
        )

        assertEquals(TimeSource.SYSTEM_CLOCK, request.instant.source)
        assertEquals(CalculationSettings(), request.settings)
    }
}
