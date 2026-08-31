package com.panchang.core.model

import java.time.Duration
import java.time.LocalTime
import java.time.ZonedDateTime

data class PanchangResult(
    val request: PanchangRequest,
    val standardDateTime: ResultValue<ZonedDateTime> = pending(
        milestone = 2,
        reason = "Civil timezone conversion is scheduled for the time engine.",
    ),
    val localSolarTime: ResultValue<LocalTime> = pending(
        milestone = 2,
        reason = "Local solar time is scheduled for the time engine.",
    ),
    val sunrise: ResultValue<ZonedDateTime> = pending(
        milestone = 3,
        reason = "Sunrise calculation is scheduled for solar calculations.",
    ),
    val sunset: ResultValue<ZonedDateTime> = pending(
        milestone = 3,
        reason = "Sunset calculation is scheduled for solar calculations.",
    ),
    val dayDuration: ResultValue<Duration> = pending(
        milestone = 3,
        reason = "Day duration depends on sunrise and sunset.",
    ),
    val nightDuration: ResultValue<Duration> = pending(
        milestone = 3,
        reason = "Night duration depends on sunrise and sunset.",
    ),
    val ghati: ResultValue<Int> = pending(
        milestone = 2,
        reason = "Ghati conversion is scheduled for the time engine.",
    ),
    val pala: ResultValue<Int> = pending(
        milestone = 2,
        reason = "Pala conversion is scheduled for the time engine.",
    ),
    val vipala: ResultValue<Int> = pending(
        milestone = 2,
        reason = "Vipala conversion is scheduled for the time engine.",
    ),
    val ayana: ResultValue<NamedValue> = pending(
        milestone = 6,
        reason = "Ayana rules are scheduled for the calendar layer.",
    ),
    val ritu: ResultValue<NamedValue> = pending(
        milestone = 6,
        reason = "Ritu rules are scheduled for the calendar layer.",
    ),
    val masa: ResultValue<NamedValue> = pending(
        milestone = 6,
        reason = "Masa rules are scheduled for the calendar layer.",
    ),
    val paksha: ResultValue<NamedValue> = pending(
        milestone = 5,
        reason = "Paksha is scheduled for core Panchang calculations.",
    ),
    val tithi: ResultValue<NamedValue> = pending(
        milestone = 5,
        reason = "Tithi is scheduled for core Panchang calculations.",
    ),
    val tithiProgress: ResultValue<ProgressFraction> = pending(
        milestone = 5,
        reason = "Tithi progress depends on lunar phase calculations.",
    ),
    val nakshatra: ResultValue<NamedValue> = pending(
        milestone = 5,
        reason = "Nakshatra is scheduled for core Panchang calculations.",
    ),
    val nakshatraProgress: ResultValue<ProgressFraction> = pending(
        milestone = 5,
        reason = "Nakshatra progress depends on lunar calculations.",
    ),
    val yoga: ResultValue<NamedValue> = pending(
        milestone = 5,
        reason = "Yoga is scheduled for core Panchang calculations.",
    ),
    val karana: ResultValue<NamedValue> = pending(
        milestone = 5,
        reason = "Karana is scheduled for core Panchang calculations.",
    ),
    val weekday: ResultValue<NamedValue> = pending(
        milestone = 2,
        reason = "Weekday extraction is scheduled for the time engine.",
    ),
    val sunLongitude: ResultValue<AngularPosition> = pending(
        milestone = 4,
        reason = "Sun longitude is scheduled for angular calculations.",
    ),
    val moonLongitude: ResultValue<AngularPosition> = pending(
        milestone = 4,
        reason = "Moon longitude is scheduled for lunar calculations.",
    ),
    val moonPhase: ResultValue<NamedValue> = pending(
        milestone = 4,
        reason = "Moon phase depends on solar and lunar longitudes.",
    ),
    val vikramSamvat: ResultValue<EraYear> = pending(
        milestone = 6,
        reason = "Vikram Samvat rules are scheduled for the calendar layer.",
    ),
    val sakaSamvat: ResultValue<EraYear> = pending(
        milestone = 6,
        reason = "Saka Samvat rules are scheduled for the calendar layer.",
    ),
    val gregorianDate: ResultValue<CalendarDateValue> = pending(
        milestone = 2,
        reason = "Gregorian date extraction is scheduled for the time engine.",
    ),
    val indianNationalCalendarDate: ResultValue<CalendarDateValue> = pending(
        milestone = 6,
        reason = "Indian national calendar conversion is scheduled for the calendar layer.",
    ),
    val vedicDate: ResultValue<CalendarDateValue> = pending(
        milestone = 6,
        reason = "Vedic calendar output remains convention-dependent.",
    ),
    val ringPositions: ResultValue<DisplayRingPositions> = pending(
        milestone = 8,
        reason = "Dial ring positioning is scheduled for the debug UI milestone.",
    ),
)

private fun pending(
    milestone: Int,
    reason: String,
): ResultValue.Pending = ResultValue.Pending(milestone, reason)
