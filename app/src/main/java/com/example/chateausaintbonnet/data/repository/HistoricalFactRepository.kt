package com.example.chateausaintbonnet.data.repository

import com.example.chateausaintbonnet.data.model.HistoricalFact

/**
 * Repository pour gérer les faits historiques sur le château.
 */
class HistoricalFactRepository {
    
    /**
     * Récupère tous les faits historiques.
     */
    fun getAllHistoricalFacts(): List<HistoricalFact> {
        return listOf(
            HistoricalFact(
                id = 1,
                title = "Fondation du château",
                content = "Le Château de Saint-Bonnet-les-Oules a été construit au XIIe siècle par la famille de Saint-Bonnet, une noble famille de la région. À l'origine, il s'agissait d'une forteresse destinée à protéger les terres environnantes des invasions.",
                year = 1150,
                imageUrl = "https://upload.wikimedia.org/wikipedia/commons/thumb/5/5a/Ch%C3%A2teau_de_Saint-Bonnet-les-Oules.jpg/800px-Ch%C3%A2teau_de_Saint-Bonnet-les-Oules.jpg",
                period = "Middle Ages"
            ),
            HistoricalFact(
                id = 2,
                title = "La bataille de 1420",
                content = "En 1420, le château a été le théâtre d'une bataille décisive entre les troupes françaises et les envahisseurs anglais. Grâce à la résistance héroïque des défenseurs, le château n'a pas été pris.",
                year = 1420,
                imageUrl = "https://images.unsplash.com/photo-1517245386807-bb43f82c33c4?ixlib=rb-1.2.1&auto=format&fit=crop&w=800&q=60",
                period = "Middle Ages"
            ),
            HistoricalFact(
                id = 3,
                title = "Renaissance et embellissement",
                content = "Au XVIe siècle, le château a été transformé en résidence seigneuriale. Les propriétaires de l'époque ont ajouté des éléments Renaissance, comme la salle des Chevaliers et les jardins.",
                year = 1550,
                imageUrl = "https://images.unsplash.com/photo-1520637736862-4d197d17c93a?ixlib=rb-1.2.1&auto=format&fit=crop&w=800&q=60",
                period = "Renaissance"
            ),
            HistoricalFact(
                id = 4,
                title = "La Révolution Française",
                content = "Pendant la Révolution Française, le château a été partiellement détruit par les révolutionnaires. Heureusement, une partie importante de la structure a été préservée.",
                year = 1793,
                imageUrl = "https://images.unsplash.com/photo-1578662996442-48f60103fc96?ixlib=rb-1.2.1&auto=format&fit=crop&w=800&q=60",
                period = "Modern"
            ),
            HistoricalFact(
                id = 5,
                title = "Restauration au XIXe siècle",
                content = "Au XIXe siècle, le château a été restauré par un riche industriel local, qui a souhaité redonner à ce monument son éclat d'antan. Les travaux ont duré plus de 20 ans.",
                year = 1850,
                imageUrl = "https://images.unsplash.com/photo-1518837695005-2083093ee35b?ixlib=rb-1.2.1&auto=format&fit=crop&w=800&q=60",
                period = "Modern"
            )
        )
    }
    
    /**
     * Récupère un fait historique par son ID.
     */
    fun getHistoricalFactById(id: Int): HistoricalFact? {
        return getAllHistoricalFacts().find { it.id == id }
    }
    
    /**
     * Récupère les faits historiques par période.
     */
    fun getHistoricalFactsByPeriod(period: String): List<HistoricalFact> {
        return getAllHistoricalFacts().filter { it.period == period }
    }
}
