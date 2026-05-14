package com.manekelsa.app.data.model

data class User(
    val id: String = "",
    val name: String = "",
    val phone: String = "",
    val role: Role = Role.EMPLOYER,
    val profileImage: String = "",
    val skill: String = "",
    val experience: String = "",
    val dailyRate: Double = 0.0,
    val halfDayRate: Double = 0.0,
    val address: String = "",
    val area: String = "",
    val latitude: Double = 0.0,
    val longitude: Double = 0.0,
    val languagesSpoken: List<String> = emptyList(),
    val description: String = ""
)

enum class Role {
    WORKER, EMPLOYER
}
