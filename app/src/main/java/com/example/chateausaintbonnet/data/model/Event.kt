package com.example.chateausaintbonnet.data.model

import java.util.Date

/**
 * Représente un événement au château.
 */
data class Event(
    val id: Int,
    val title: String,
    val description: String,
    val date: Date,
    val startTime: String,
    val endTime: String,
    val location: String,
    val price: Double? = null,
    val imageUrl: String? = null,
    val isFeatured: Boolean = false
)
