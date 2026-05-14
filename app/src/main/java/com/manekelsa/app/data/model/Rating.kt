package com.manekelsa.app.data.model

data class Rating(
    val id: String = "",
    val workerId: String = "",
    val employerId: String = "",
    val thumbsUp: Boolean = true,
    val timestamp: Long = System.currentTimeMillis()
)
