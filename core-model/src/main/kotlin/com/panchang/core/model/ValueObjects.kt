package com.panchang.core.model

data class AngularPosition(val degrees: Double) {
    init {
        require(degrees.isFinite()) {
            "Degrees must be finite."
        }
        require(degrees >= 0.0 && degrees < 360.0) {
            "Degrees must be in the range [0, 360)."
        }
    }

    companion object {
        fun normalized(rawDegrees: Double): AngularPosition {
            require(rawDegrees.isFinite()) {
                "Degrees must be finite."
            }
            val normalizedDegrees = ((rawDegrees % 360.0) + 360.0) % 360.0
            return AngularPosition(normalizedDegrees)
        }
    }
}

data class ProgressFraction(val value: Double) {
    init {
        require(value.isFinite()) {
            "Progress value must be finite."
        }
        require(value in 0.0..1.0) {
            "Progress value must be between 0.0 and 1.0."
        }
    }
}

data class NamedValue(
    val code: String,
    val displayName: String,
) {
    init {
        require(code.isNotBlank()) {
            "Code must not be blank."
        }
        require(displayName.isNotBlank()) {
            "Display name must not be blank."
        }
    }
}

data class EraYear(
    val system: CalendarOutput,
    val year: Int,
) {
    init {
        require(year > 0) {
            "Year must be positive."
        }
    }
}

data class CalendarDateValue(
    val system: CalendarOutput,
    val year: Int,
    val monthLabel: String,
    val dayOfMonth: Int,
) {
    init {
        require(year > 0) {
            "Year must be positive."
        }
        require(monthLabel.isNotBlank()) {
            "Month label must not be blank."
        }
        require(dayOfMonth > 0) {
            "Day of month must be positive."
        }
    }
}

data class DisplayRingPositions(
    val nakshatraMandala: AngularPosition,
    val nirayanaRashi: AngularPosition,
    val sayanaRashi: AngularPosition,
    val sunPointer: AngularPosition,
)
