package com.kimberley.stylemate.model


data class Outfit(
    val outfitId: String = "",
    val imageUrl: String = "",   // URL or local URI of the outfit image
    val category: String = "",   // e.g. "Shirts", "Dresses"
    val season: String = "",     // e.g. "Summer", "Winter"
    val weather: String = "",    // e.g. "Rainy", "Sunny"
    val color: String = "",       // optional, e.g. "Blue", "Black"
    val condition: String = "",       // optional, e.g. "Blue", "Black"
    val description: String = "",       // optional, e.g. "Blue", "Black"
   val colors: List<String>? = null,
    val tags: List<String>? = null,
    val userId: String = "",
    val gender: String = "",
    val timestamp: Long = System.currentTimeMillis()
)
