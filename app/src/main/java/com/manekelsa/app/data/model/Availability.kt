package com.manekelsa.app.data.model

data class Availability(
    val userId: String = "",
    val status: AvailabilityStatus = AvailabilityStatus.OFFLINE,
    val timestamp: Long = System.currentTimeMillis()
)

enum class AvailabilityStatus {
    AVAILABLE, BUSY, OFFLINE
}
