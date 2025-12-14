package com.ggennady.rustoremvp.data

data class AppItem(
    val id: Int,
    val iconRes: Int,
    val name: String,
    val shortDescription: String,
    val fullDescription: String,
    val developer: String,
    val category: String,
    val ageRating: String,
    val screenshots: List<Int>
)