package com.panchang.core.model

data class PanchangRequest(
    val instant: ChronometryInstant,
    val location: GeoLocation,
    val settings: CalculationSettings = CalculationSettings(),
)
