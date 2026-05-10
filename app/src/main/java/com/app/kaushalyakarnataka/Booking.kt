package com.app.kaushalyakarnataka

data class Booking(
    val id: String = "",
    val userId: String = "",
    val serviceTitle: String = "",
    val price: Double = 0.0,
    val category: String = "",
    val workerId: String = "",
    val workerName: String = "",
    val workerPhone: String = "",
    val location: String = "",
    val bookingDate: String = "",
    val timestamp: Long = 0,
    val rating: Float = 0f,
    val userPhone: String = ""
)