package com.panchang.core.model

import java.time.ZoneId

data class GeoLocation(
    val latitudeDegrees: Double,
    val longitudeDegrees: Double,
    val altitudeMeters: Double = 0.0,
    val timeZone: ZoneId,
) {
    init {
        require(latitudeDegrees.isFinite() && latitudeDegrees in -90.0..90.0) {
            "Latitude must be between -90 and 90 degrees."
        }
        require(longitudeDegrees.isFinite() && longitudeDegrees in -180.0..180.0) {
            "Longitude must be between -180 and 180 degrees."
        }
        require(altitudeMeters.isFinite()) {
            "Altitude must be finite."
        }
    }

    val timeZoneId: String
        get() = timeZone.id
}
