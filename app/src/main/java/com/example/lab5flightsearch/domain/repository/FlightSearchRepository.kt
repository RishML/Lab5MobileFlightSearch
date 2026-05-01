package com.example.lab5flightsearch.domain.repository

import com.example.lab5flightsearch.domain.model.Airport
import com.example.lab5flightsearch.domain.model.FavoriteFlight
import com.example.lab5flightsearch.domain.model.Flight
import kotlinx.coroutines.flow.Flow

interface FlightSearchRepository {

    fun searchAirports(query: String): Flow<List<Airport>>

    fun getFlightsFromAirport(departureCode: String): Flow<List<Flight>>

    fun getFavoriteFlights(): Flow<List<FavoriteFlight>>

    fun getSavedSearchQuery(): Flow<String>

    suspend fun saveSearchQuery(query: String)

    suspend fun addFavoriteFlight(
        departureCode: String,
        destinationCode: String
    )

    suspend fun removeFavoriteFlight(
        departureCode: String,
        destinationCode: String
    )
}