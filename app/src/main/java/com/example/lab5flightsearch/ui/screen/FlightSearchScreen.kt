package com.example.lab5flightsearch.ui.screen

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.lab5flightsearch.ui.viewmodel.FlightSearchViewModel
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.OutlinedTextField
import androidx.compose.foundation.clickable
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.width
import androidx.compose.material3.IconButton

@Composable
fun FlightSearchScreen(
    viewModel: FlightSearchViewModel,
    modifier: Modifier = Modifier
) {
    val uiState by viewModel.uiState.collectAsState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {

        OutlinedTextField(
            value = uiState.query,
            onValueChange = { viewModel.onQueryChanged(it) },
            label = {
                Text("Введите код или название аэропорта")
            },
            modifier = Modifier.fillMaxWidth()
        )

        if (uiState.suggestions.isNotEmpty()) {
            LazyColumn {
                items(uiState.suggestions) { airport ->
                    Text(
                        text = "${airport.iataCode} - ${airport.name}",
                        modifier = Modifier
                            .padding(8.dp)
                            .clickable {
                                viewModel.onAirportSelected(airport.iataCode)
                            }
                    )
                }
            }
        }

        if (uiState.flights.isNotEmpty()) {
            LazyColumn {
                items(uiState.flights) { flight ->
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(8.dp)
                    ) {
                        Text(
                            text = "${flight.departureCode} → ${flight.destinationCode} - ${flight.destinationName}",
                            modifier = Modifier.weight(1f)
                        )

                        IconButton(
                            onClick = {
                                viewModel.onFavoriteClick(
                                    departureCode = flight.departureCode,
                                    destinationCode = flight.destinationCode,
                                    isFavorite = flight.isFavorite
                                )
                            }
                        ) {
                            Text(
                                text = if (flight.isFavorite) "♥" else "♡"
                            )
                        }
                    }
                }
            }
        }

        if (uiState.favoriteFlights.isNotEmpty()) {
            LazyColumn {
                items(uiState.favoriteFlights) { favorite ->
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(8.dp)
                    ) {
                        Text(
                            text = "${favorite.departureCode} → ${favorite.destinationCode}",
                            modifier = Modifier.weight(1f)
                        )

                        IconButton(
                            onClick = {
                                viewModel.onFavoriteDelete(
                                    departureCode = favorite.departureCode,
                                    destinationCode = favorite.destinationCode
                                )
                            }
                        ) {
                            Text("✕")
                        }
                    }
                }
            }
        }
    }
}