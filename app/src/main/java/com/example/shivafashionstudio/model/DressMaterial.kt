package com.example.shivafashionstudio.model

data class DressMaterial(
    val dressId: Int,
    val title: String,
    val fabric: String,
    val price: Double,
    val imageUrl: String,
    val sortOrder: String
)