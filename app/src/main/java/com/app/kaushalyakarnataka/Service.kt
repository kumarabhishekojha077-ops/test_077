package com.app.kaushalyakarnataka

import java.io.Serializable



data class Service(
    val title: String = "",
    val price: Double = 0.0,
    val category: String = "",
    val imageUrl: String = "",
    val workerId: String = "",
    val workerName: String = ""
) : Serializable