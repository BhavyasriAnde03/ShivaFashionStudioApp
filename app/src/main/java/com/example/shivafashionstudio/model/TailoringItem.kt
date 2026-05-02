package com.example.shivafashionstudio.model

data class TailoringItem(
    val serviceId: Int,
    val title: String,
    val description: String,
    val minPrice: Double,
    val maxPrice: Double,
    val deliveryDays: String
)