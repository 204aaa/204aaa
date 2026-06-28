package com.example.chateausaintbonnet

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.chateausaintbonnet.ui.events.EventsScreen
import com.example.chateausaintbonnet.ui.home.HomeScreen
import com.example.chateausaintbonnet.ui.map.MapScreen
import com.example.chateausaintbonnet.ui.poi.PoiDetailScreen
import com.example.chateausaintbonnet.ui.theme.ChateauSaintBonnetTheme

/**
 * Activité principale de l'application.
 */
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            ChateauSaintBonnetTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    val navController = rememberNavController()
                    NavHost(
                        navController = navController,
                        startDestination = "home"
                    ) {
                        composable("home") { HomeScreen(navController) }
                        composable("map") { MapScreen(navController) }
                        composable("events") { EventsScreen(navController) }
                        composable("poi/{poiId}") { backStackEntry ->
                            val poiId = backStackEntry.arguments?.getString("poiId")?.toIntOrNull() ?: 0
                            PoiDetailScreen(navController, poiId)
                        }
                    }
                }
            }
        }
    }
}
