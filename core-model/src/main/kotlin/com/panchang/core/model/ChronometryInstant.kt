package com.panchang.core.model

import java.time.Instant

data class ChronometryInstant(
    val utcInstant: Instant,
    val source: TimeSource = TimeSource.SYSTEM_CLOCK,
)
