package com.example.chateausaintbonnet.data.model

/**
 * Représente un fait historique sur le château.
 */
data class HistoricalFact(
    val id: Int,
    val title: String,
    val content: String,
    val year: Int? = null,
    val imageUrl: String? = null,
    val period: String = "Middle Ages" // Ex: "Middle Ages", "Renaissance", "Modern"
)
