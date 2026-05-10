package com.app.kaushalyakarnataka

data class Worker(
    val workerId: String = "",
    val name: String = "",
    val phone: String = "",
    val email: String = "",

    val profileImage: String = "",
    val bio: String = "",
    val category: String = "",
    val skills: List<String> = emptyList(),

    val experience: Int = 0,
    val pricePerHour: Double = 0.0,
    val pricePerDay: Double = 0.0,

    val address: String = "",
    val city: String = "",
    val state: String = "",
    val pincode: String = "",

    val rating: Double = 0.0,
    val totalReviews: Int = 0,
    val totalJobsCompleted: Int = 0,

    val isAvailable: Boolean = true,
    val workingHours: String = "",

    val aadhaarNumber: String = "",
    val idProofImage: String = "",

    val createdAt: Long = System.currentTimeMillis()
)