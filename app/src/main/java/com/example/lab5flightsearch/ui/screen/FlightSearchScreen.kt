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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Icon
import androidx.compose.ui.graphics.Color
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.ui.Alignment
import androidx.compose.material3.Divider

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

        OutlinedTextField(
            value = uiState.query,
            onValueChange = { viewModel.onQueryChanged(it) },
            placeholder = {
                Text("Enter departure airport")
            },
            leadingIcon = {
                Icon(
                    imageVector = Icons.Default.Search,
                    contentDescription = null
                )
            },
            singleLine = true,
            shape = RoundedCornerShape(28.dp),
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 16.dp)
        )

        LazyColumn(
            modifier = Modifier.fillMaxSize()
        ) {
            if (uiState.suggestions.isNotEmpty()) {
                item {
                    Text(
                        text = "Airports",
                        style = MaterialTheme.typography.titleMedium,
                        modifier = Modifier.padding(vertical = 8.dp)
                    )
                }

                items(uiState.suggestions) { airport ->
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable {
                                viewModel.onAirportSelected(airport.iataCode)
                            }
                            .padding(vertical = 10.dp)
                    ) {
                        Text(
                            text = airport.iataCode,
                            style = MaterialTheme.typography.titleMedium
                        )

                        Text(
                            text = airport.name,
                            style = MaterialTheme.typography.bodyMedium
                        )
                    }

                    Divider()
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
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 6.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = MaterialTheme.colorScheme.surfaceVariant
                        )
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(16.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column(
                                modifier = Modifier.weight(1f)
                            ) {
                                Text("DEPART", style = MaterialTheme.typography.labelMedium)
                                Text(
                                    text = flight.departureCode,
                                    style = MaterialTheme.typography.titleMedium
                                )

                                Text(
                                    text = "ARRIVE",
                                    style = MaterialTheme.typography.labelMedium,
                                    modifier = Modifier.padding(top = 8.dp)
                                )
                                Text(
                                    text = "${flight.destinationCode}  ${flight.destinationName}",
                                    style = MaterialTheme.typography.bodyLarge
                                )
                            }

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
                                    text = if (flight.isFavorite) "♥" else "♡",
                                    style = MaterialTheme.typography.headlineMedium
                                )
                            }
                        }
                    }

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
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 6.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = MaterialTheme.colorScheme.surfaceVariant
                        )
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(16.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column(
                                modifier = Modifier.weight(1f)
                            ) {
                                Text("DEPART", style = MaterialTheme.typography.labelMedium)

                                Text(
                                    text = favorite.departureCode,
                                    style = MaterialTheme.typography.titleMedium
                                )

                                Text(
                                    text = "ARRIVE",
                                    style = MaterialTheme.typography.labelMedium,
                                    modifier = Modifier.padding(top = 8.dp)
                                )

                                Text(
                                    text = favorite.destinationCode,
                                    style = MaterialTheme.typography.titleMedium
                                )
                            }

                            IconButton(
                                onClick = {
                                    viewModel.onFavoriteDelete(
                                        departureCode = favorite.departureCode,
                                        destinationCode = favorite.destinationCode
                                    )
                                }
                            ) {
                                Text(
                                    text = "♥",
                                    style = MaterialTheme.typography.headlineMedium
                                )
                            }
                        }
                    }
                }
            }

            if (
                uiState.query.isNotBlank() &&
                uiState.suggestions.isEmpty() &&
                uiState.flights.isEmpty()
            ) {
                item {
                    Text(
                        text = "Nothing found",
                        style = MaterialTheme.typography.bodyLarge,
                        modifier = Modifier.padding(vertical = 16.dp)
                    )
                }
            }

            if (
                uiState.query.isBlank() &&
                uiState.favoriteFlights.isEmpty()
            ) {
                item {
                    Text(
                        text = "No favorite routes yet",
                        style = MaterialTheme.typography.bodyLarge,
                        modifier = Modifier.padding(vertical = 16.dp)
                    )
                }
            }
        }
    }
}