package com.example.shivafashionstudio.model

data class MaggamItem(
    val itemId: Int,
    val title: String,
    val minPrice: Double,
    val maxPrice: Double,
    val tag: String,
    val imageUrl: String
)