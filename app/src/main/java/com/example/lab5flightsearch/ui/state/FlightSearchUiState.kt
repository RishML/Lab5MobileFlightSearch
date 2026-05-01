package com.example.lab5flightsearch.ui.state

import com.example.lab5flightsearch.domain.model.Airport
import com.example.lab5flightsearch.domain.model.FavoriteFlight
import com.example.lab5flightsearch.domain.model.Flight

data class FlightSearchUiState(
    val query: String = "",
    val suggestions: List<Airport> = emptyList(),
    val flights: List<Flight> = emptyList(),
    val favoriteFlights: List<FavoriteFlight> = emptyList(),
    val isLoading: Boolean = false,
    val errorMessage: String? = null
)