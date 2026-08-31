package com.panchang.core.model

import java.time.Instant
import java.time.ZoneId
import org.junit.Assert.assertEquals
import org.junit.Assert.assertSame
import org.junit.Assert.assertTrue
import org.junit.Test

class PanchangResultTest {
    private val request = PanchangRequest(
        instant = ChronometryInstant(
            utcInstant = Instant.parse("2026-08-31T00:00:00Z"),
            source = TimeSource.REFERENCE_FIXTURE,
        ),
        location = GeoLocation(
            latitudeDegrees = 19.0760,
            longitudeDegrees = 72.8777,
            timeZone = ZoneId.of("Asia/Kolkata"),
        ),
    )

    @Test
    fun skeletonRetainsRequestAndMarksFutureFieldsPending() {
        val result = PanchangResult(request)

        assertSame(request, result.request)
        assertPending(result.standardDateTime, 2)
        assertPending(result.tithi, 5)
        assertPending(result.vikramSamvat, 6)
        assertPending(result.ringPositions, 8)
    }

    @Test
    fun availableValuesCanWrapComputedOutputsLater() {
        val available = ResultValue.Available(AngularPosition.normalized(725.0))

        assertTrue(available.value.degrees < 360.0)
        assertEquals(5.0, available.value.degrees, 0.0)
    }

    private fun assertPending(
        value: ResultValue<*>,
        expectedMilestone: Int,
    ) {
        assertTrue(value is ResultValue.Pending)
        value as ResultValue.Pending
        assertEquals(expectedMilestone, value.milestone)
    }
}
