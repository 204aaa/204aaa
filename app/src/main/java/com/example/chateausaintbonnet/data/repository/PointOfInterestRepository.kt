package com.example.chateausaintbonnet.data.repository

import com.example.chateausaintbonnet.data.model.PointOfInterest

/**
 * Repository pour gérer les points d'intérêt du château.
 * Pour l'instant, les données sont en dur, mais peuvent être remplacées par une API ou une base de données.
 */
class PointOfInterestRepository {
    
    /**
     * Récupère tous les points d'intérêt du château.
     */
    fun getAllPointsOfInterest(): List<PointOfInterest> {
        return listOf(
            PointOfInterest(
                id = 1,
                title = "Tour du Donjon",
                description = "La tour principale du château, construite au XIIe siècle. Elle offrait une vue imprenable sur les alentours et servait de poste de guet.",
                latitude = 45.5017,
                longitude = 4.5000,
                imageUrl = "https://upload.wikimedia.org/wikipedia/commons/thumb/5/5a/Ch%C3%A2teau_de_Saint-Bonnet-les-Oules.jpg/800px-Ch%C3%A2teau_de_Saint-Bonnet-les-Oules.jpg",
                category = "Architecture"
            ),
            PointOfInterest(
                id = 2,
                title = "Salle des Chevaliers",
                description = "Une salle historique où les chevaliers se réunissaient pour discuter des stratégies de défense. Aujourd'hui, elle abrite une collection d'armures médiévales.",
                latitude = 45.5018,
                longitude = 4.5001,
                imageUrl = "https://images.unsplash.com/photo-1517245386807-bb43f82c33c4?ixlib=rb-1.2.1&auto=format&fit=crop&w=800&q=60",
                category = "History"
            ),
            PointOfInterest(
                id = 3,
                title = "Jardin Médiéval",
                description = "Un jardin reconstitué selon les plans du Moyen Âge, avec des plantes médicinales et aromatiques utilisées à l'époque.",
                latitude = 45.5015,
                longitude = 4.4998,
                imageUrl = "https://images.unsplash.com/photo-1518837695005-2083093ee35b?ixlib=rb-1.2.1&auto=format&fit=crop&w=800&q=60",
                category = "Garden"
            ),
            PointOfInterest(
                id = 4,
                title = "Chapelle du Château",
                description = "Une chapelle du XIIIe siècle, toujours en activité. Elle abrite des fresques rares et un autel en marbre.",
                latitude = 45.5019,
                longitude = 4.5002,
                imageUrl = "https://images.unsplash.com/photo-1520637836862-4d197d17c93a?ixlib=rb-1.2.1&auto=format&fit=crop&w=800&q=60",
                category = "History"
            ),
            PointOfInterest(
                id = 5,
                title = "Cachots",
                description = "Les cachots du château, où étaient emprisonnés les prisonniers. Une visite guidée permet de découvrir leur histoire.",
                latitude = 45.5016,
                longitude = 4.4999,
                imageUrl = "https://images.unsplash.com/photo-1578662996442-48f60103fc96?ixlib=rb-1.2.1&auto=format&fit=crop&w=800&q=60",
                category = "History"
            )
        )
    }
    
    /**
     * Récupère un point d'intérêt par son ID.
     */
    fun getPointOfInterestById(id: Int): PointOfInterest? {
        return getAllPointsOfInterest().find { it.id == id }
    }
    
    /**
     * Récupère les points d'intérêt par catégorie.
     */
    fun getPointsOfInterestByCategory(category: String): List<PointOfInterest> {
        return getAllPointsOfInterest().filter { it.category == category }
    }
}
