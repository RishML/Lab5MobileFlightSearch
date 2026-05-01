package com.example.lab5flightsearch.data.repository

import com.example.lab5flightsearch.data.local.dao.AirportDao
import com.example.lab5flightsearch.data.local.dao.FavoriteDao
import com.example.lab5flightsearch.data.local.entity.FavoriteEntity
import com.example.lab5flightsearch.datastore.SearchPreferencesDataStore
import com.example.lab5flightsearch.domain.model.Airport
import com.example.lab5flightsearch.domain.model.FavoriteFlight
import com.example.lab5flightsearch.domain.model.Flight
import com.example.lab5flightsearch.domain.repository.FlightSearchRepository

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.map

class FlightSearchRepositoryImpl(
    private val airportDao: AirportDao,
    private val favoriteDao: FavoriteDao,
    private val searchPreferencesDataStore: SearchPreferencesDataStore
) : FlightSearchRepository {

    override fun searchAirports(query: String): Flow<List<Airport>> {
        return airportDao.searchAirports(query).map { airports ->
            airports.map { airport ->
                Airport(
                    id = airport.id,
                    iataCode = airport.iataCode,
                    name = airport.name,
                    passengers = airport.passengers
                )
            }
        }
    }

    override fun getFlightsFromAirport(departureCode: String): Flow<List<Flight>> {
        return combine(
            airportDao.getDestinationAirports(departureCode),
            favoriteDao.getFavorites()
        ) { airports, favorites ->
            airports.map { airport ->
                val isFavorite = favorites.any { favorite ->
                    favorite.departureCode == departureCode &&
                            favorite.destinationCode == airport.iataCode
                }

                Flight(
                    departureCode = departureCode,
                    destinationCode = airport.iataCode,
                    destinationName = airport.name,
                    isFavorite = isFavorite
                )
            }
        }
    }

    override fun getFavoriteFlights(): Flow<List<FavoriteFlight>> {
        return favoriteDao.getFavorites().map { favorites ->
            favorites.map { favorite ->
                FavoriteFlight(
                    departureCode = favorite.departureCode,
                    destinationCode = favorite.destinationCode
                )
            }
        }
    }

    override fun getSavedSearchQuery(): Flow<String> {
        return searchPreferencesDataStore.searchQuery
    }

    override suspend fun saveSearchQuery(query: String) {
        searchPreferencesDataStore.saveSearchQuery(query)
    }

    override suspend fun addFavoriteFlight(
        departureCode: String,
        destinationCode: String
    ) {
        favoriteDao.insertFavorite(
            FavoriteEntity(
                departureCode = departureCode,
                destinationCode = destinationCode
            )
        )
    }

    override suspend fun removeFavoriteFlight(
        departureCode: String,
        destinationCode: String
    ) {
        favoriteDao.deleteFavorite(
            departureCode = departureCode,
            destinationCode = destinationCode
        )
    }
}