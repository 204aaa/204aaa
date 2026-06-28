package com.example.chateausaintbonnet.data.repository

import com.example.chateausaintbonnet.data.model.Event
import java.text.SimpleDateFormat
import java.util.Locale

/**
 * Repository pour gérer les événements du château.
 */
class EventRepository {
    
    private val dateFormat = SimpleDateFormat("yyyy-MM-dd", Locale.FRANCE)
    
    /**
     * Récupère tous les événements à venir.
     */
    fun getUpcomingEvents(): List<Event> {
        return listOf(
            Event(
                id = 1,
                title = "Visite guidée du château",
                description = "Découvrez l'histoire du château avec un guide expert. Visite d'1h30 incluant les cachots et la tour du donjon.",
                date = dateFormat.parse("2024-07-15")!!,
                startTime = "14:00",
                endTime = "15:30",
                location = "Point de rencontre : Entrée principale",
                price = 12.0,
                imageUrl = "https://images.unsplash.com/photo-1578662996442-48f60103fc96?ixlib=rb-1.2.1&auto=format&fit=crop&w=800&q=60",
                isFeatured = true
            ),
            Event(
                id = 2,
                title = "Atelier calligraphie médiévale",
                description = "Apprenez à écrire comme au Moyen Âge avec des plumes et de l'encre. Atelier pour enfants et adultes.",
                date = dateFormat.parse("2024-07-20")!!,
                startTime = "10:00",
                endTime = "12:00",
                location = "Salle des Chevaliers",
                price = 8.0,
                imageUrl = "https://images.unsplash.com/photo-1513475382585-d06e58bcb0e0?ixlib=rb-1.2.1&auto=format&fit=crop&w=800&q=60",
                isFeatured = true
            ),
            Event(
                id = 3,
                title = "Concert de musique médiévale",
                description = "Un concert exceptionnel avec des musiciens jouant des instruments d'époque. Ambiance garantie !",
                date = dateFormat.parse("2024-07-25")!!,
                startTime = "20:00",
                endTime = "22:00",
                location = "Cour du château",
                price = 15.0,
                imageUrl = "https://images.unsplash.com/photo-1493225457124-a3eb161ffa5f?ixlib=rb-1.2.1&auto=format&fit=crop&w=800&q=60",
                isFeatured = true
            ),
            Event(
                id = 4,
                title = "Chasse au trésor pour enfants",
                description = "Une activité ludique pour les enfants de 6 à 12 ans. Découvrez le château en résolvant des énigmes !",
                date = dateFormat.parse("2024-08-05")!!,
                startTime = "14:30",
                endTime = "16:00",
                location = "Point de rencontre : Entrée principale",
                price = 5.0,
                imageUrl = "https://images.unsplash.com/photo-1503454537195-1dcabb73ffb9?ixlib=rb-1.2.1&auto=format&fit=crop&w=800&q=60",
                isFeatured = false
            )
        )
    }
    
    /**
     * Récupère un événement par son ID.
     */
    fun getEventById(id: Int): Event? {
        return getUpcomingEvents().find { it.id == id }
    }
    
    /**
     * Récupère les événements mis en avant.
     */
    fun getFeaturedEvents(): List<Event> {
        return getUpcomingEvents().filter { it.isFeatured }
    }
}
