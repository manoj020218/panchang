package com.panchang.core.model

import java.time.ZoneId
import org.junit.Assert.assertEquals
import org.junit.Test

class GeoLocationTest {
    @Test
    fun keepsValidatedCoordinatesAndTimezone() {
        val location = GeoLocation(
            latitudeDegrees = 28.6139,
            longitudeDegrees = 77.2090,
            altitudeMeters = 216.0,
            timeZone = ZoneId.of("Asia/Kolkata"),
        )

        assertEquals(28.6139, location.latitudeDegrees, 0.0)
        assertEquals(77.2090, location.longitudeDegrees, 0.0)
        assertEquals("Asia/Kolkata", location.timeZoneId)
    }

    @Test(expected = IllegalArgumentException::class)
    fun rejectsLatitudeOutsideValidRange() {
        GeoLocation(
            latitudeDegrees = 91.0,
            longitudeDegrees = 77.2090,
            timeZone = ZoneId.of("Asia/Kolkata"),
        )
    }

    @Test(expected = IllegalArgumentException::class)
    fun rejectsLongitudeOutsideValidRange() {
        GeoLocation(
            latitudeDegrees = 28.6139,
            longitudeDegrees = 181.0,
            timeZone = ZoneId.of("Asia/Kolkata"),
        )
    }
}
