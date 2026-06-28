package com.example.chateausaintbonnet.ui.map

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.chateausaintbonnet.R
import com.example.chateausaintbonnet.viewmodel.MainViewModel
import com.google.android.gms.maps.model.CameraPosition
import com.google.android.gms.maps.model.LatLng
import com.google.maps.android.compose.GoogleMap
import com.google.maps.android.compose.Marker
import com.google.maps.android.compose.rememberCameraPositionState

/**
 * Écran de la carte interactive du château.
 */
@Composable
fun MapScreen(navController: NavController) {
    val viewModel = remember { MainViewModel() }
    val pointsOfInterest = viewModel.allPointsOfInterest
    
    // Position centrale du château (coordonnées approximatives)
    val castleCenter = LatLng(45.5017, 4.5000)
    
    // État de la caméra
    val cameraPositionState = rememberCameraPositionState {
        position = CameraPosition.fromLatLngZoom(castleCenter, 17f)
    }
    
    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Top,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Titre
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
        ) {
            Text(
                text = stringResource(id = R.string.map),
                style = MaterialTheme.typography.headlineMedium,
                modifier = Modifier.padding(16.dp)
            )
        }
        
        // Carte Google Maps
        GoogleMap(
            modifier = Modifier.fillMaxSize(),
            cameraPositionState = cameraPositionState,
            onMapLoaded = {
                // Centrer la carte sur le château
                cameraPositionState.animateCamera(
                    CameraPosition.fromLatLngZoom(castleCenter, 17f)
                )
            }
        ) {
            // Ajouter des marqueurs pour chaque point d'intérêt
            pointsOfInterest.forEach { poi ->
                Marker(
                    position = LatLng(poi.latitude, poi.longitude),
                    title = poi.title,
                    snippet = poi.description,
                    onClick = {
                        // Naviguer vers les détails du POI
                        navController.navigate("poi/${poi.id}")
                        true
                    }
                )
            }
        }
    }
}
