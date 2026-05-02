package com.example.shivafashionstudio.model

data class SareeItem(
    val sareeId: Int,
    val title: String,
    val category: String,
    val minPrice: Double,
    val maxPrice: Double,
    val thumbnailUrl: String
)