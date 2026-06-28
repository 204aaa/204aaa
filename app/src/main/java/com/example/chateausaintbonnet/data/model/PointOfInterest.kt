package com.example.chateausaintbonnet.data.model

/**
 * Représente un point d'intérêt dans le château.
 */
data class PointOfInterest(
    val id: Int,
    val title: String,
    val description: String,
    val latitude: Double,
    val longitude: Double,
    val imageUrl: String? = null,
    val audioGuideUrl: String? = null,
    val category: String = "History" // Ex: "History", "Architecture", "Garden"
)
