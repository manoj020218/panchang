package com.panchang.core.model

sealed interface ResultValue<out T> {
    data class Available<T>(val value: T) : ResultValue<T>

    data class Pending(
        val milestone: Int,
        val reason: String,
    ) : ResultValue<Nothing> {
        init {
            require(milestone > 0) {
                "Milestone must be positive."
            }
            require(reason.isNotBlank()) {
                "Reason must not be blank."
            }
        }
    }
}
