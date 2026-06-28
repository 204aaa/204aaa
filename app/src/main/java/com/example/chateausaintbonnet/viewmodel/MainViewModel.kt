package com.example.chateausaintbonnet.viewmodel

import androidx.lifecycle.ViewModel
import com.example.chateausaintbonnet.data.model.Event
import com.example.chateausaintbonnet.data.model.HistoricalFact
import com.example.chateausaintbonnet.data.model.PointOfInterest
import com.example.chateausaintbonnet.data.repository.EventRepository
import com.example.chateausaintbonnet.data.repository.HistoricalFactRepository
import com.example.chateausaintbonnet.data.repository.PointOfInterestRepository

/**
 * ViewModel principal pour gérer les données de l'application.
 */
class MainViewModel : ViewModel() {
    
    // Repositories
    private val pointOfInterestRepository = PointOfInterestRepository()
    private val eventRepository = EventRepository()
    private val historicalFactRepository = HistoricalFactRepository()
    
    // Données exposées
    val allPointsOfInterest: List<PointOfInterest> = pointOfInterestRepository.getAllPointsOfInterest()
    val upcomingEvents: List<Event> = eventRepository.getUpcomingEvents()
    val featuredEvents: List<Event> = eventRepository.getFeaturedEvents()
    val allHistoricalFacts: List<HistoricalFact> = historicalFactRepository.getAllHistoricalFacts()
    
    /**
     * Récupère un point d'intérêt par son ID.
     */
    fun getPointOfInterestById(id: Int): PointOfInterest? {
        return pointOfInterestRepository.getPointOfInterestById(id)
    }
    
    /**
     * Récupère un événement par son ID.
     */
    fun getEventById(id: Int): Event? {
        return eventRepository.getEventById(id)
    }
    
    /**
     * Récupère un fait historique par son ID.
     */
    fun getHistoricalFactById(id: Int): HistoricalFact? {
        return historicalFactRepository.getHistoricalFactById(id)
    }
    
    /**
     * Récupère les points d'intérêt par catégorie.
     */
    fun getPointsOfInterestByCategory(category: String): List<PointOfInterest> {
        return pointOfInterestRepository.getPointsOfInterestByCategory(category)
    }
    
    /**
     * Récupère les faits historiques par période.
     */
    fun getHistoricalFactsByPeriod(period: String): List<HistoricalFact> {
        return historicalFactRepository.getHistoricalFactsByPeriod(period)
    }
}
