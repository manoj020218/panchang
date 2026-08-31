package com.panchang.core.model

import org.junit.Assert.assertEquals
import org.junit.Test

class ValueObjectsTest {
    @Test
    fun normalizesAnglesIntoSingleCircle() {
        assertEquals(10.0, AngularPosition.normalized(370.0).degrees, 0.0)
        assertEquals(315.0, AngularPosition.normalized(-45.0).degrees, 0.0)
    }

    @Test(expected = IllegalArgumentException::class)
    fun rejectsProgressOutsideUnitInterval() {
        ProgressFraction(1.1)
    }
}
