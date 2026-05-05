package com.example.lab5flightsearch.ui.screen

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.lab5flightsearch.ui.viewmodel.FlightSearchViewModel
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import com.example.lab5flightsearch.ui.screen.components.SearchBar
import com.example.lab5flightsearch.ui.screen.components.AirportItem
import com.example.lab5flightsearch.ui.screen.components.EmptyState
import com.example.lab5flightsearch.ui.screen.components.FlightItem
import com.example.lab5flightsearch.ui.screen.components.FavoriteItem

@Composable
fun FlightSearchScreen(
    viewModel: FlightSearchViewModel,
    modifier: Modifier = Modifier
) {
    val uiState by viewModel.uiState.collectAsState()

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp, vertical = 24.dp)
    ) {

        SearchBar(
            query = uiState.query,
            onQueryChanged = viewModel::onQueryChanged
        )

        LazyColumn(
            modifier = Modifier.fillMaxSize()
        ) {
            if (uiState.errorMessage != null) {
                item {
                    EmptyState(text = "Database loading error")
                }
            }

            if (uiState.suggestions.isNotEmpty()) {
                item {
                    Text(
                        text = "Airports",
                        style = MaterialTheme.typography.titleMedium,
                        modifier = Modifier.padding(vertical = 8.dp)
                    )
                }

                items(uiState.suggestions) { airport ->
                    AirportItem(
                        airport = airport,
                        onClick = viewModel::onAirportSelected
                    )
                }
            }

            if (uiState.flights.isNotEmpty()) {
                item {
                    Text(
                        text = "Flights from ${uiState.query}",
                        style = MaterialTheme.typography.titleMedium,
                        modifier = Modifier.padding(vertical = 8.dp)
                    )
                }

                items(uiState.flights) { flight ->
                    FlightItem(
                        flight = flight,
                        onFavoriteClick = viewModel::onFavoriteClick
                    )
                }
            }

            if (uiState.favoriteFlights.isNotEmpty()) {
                item {
                    Text(
                        text = "Favorite routes",
                        style = MaterialTheme.typography.titleMedium,
                        modifier = Modifier.padding(vertical = 8.dp)
                    )
                }

                items(uiState.favoriteFlights) { favorite ->
                    FavoriteItem(
                        favoriteFlight = favorite,
                        onFavoriteDelete = viewModel::onFavoriteDelete
                    )
                }
            }

            if (
                uiState.query.isNotBlank() &&
                uiState.suggestions.isEmpty() &&
                uiState.flights.isEmpty()
            ) {
                item {
                    EmptyState(text = "Nothing found")
                }
            }

            if (
                uiState.query.isBlank() &&
                uiState.favoriteFlights.isEmpty()
            ) {
                item {
                    EmptyState(text = "No favorite routes yet")
                }
            }
        }
    }
}