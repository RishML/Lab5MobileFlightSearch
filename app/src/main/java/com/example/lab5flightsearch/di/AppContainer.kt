package com.example.lab5flightsearch.di

import android.content.Context
import androidx.room.Room
import com.example.lab5flightsearch.data.local.database.FlightSearchDatabase
import com.example.lab5flightsearch.data.repository.FlightSearchRepositoryImpl
import com.example.lab5flightsearch.domain.repository.FlightSearchRepository
import com.example.lab5flightsearch.datastore.SearchPreferencesDataStore

class AppContainer(context: Context) {

    private val database: FlightSearchDatabase = Room.databaseBuilder(
        context = context,
        klass = FlightSearchDatabase::class.java,
        name = "flight_search.db"
    )
        .createFromAsset("flight_search.db")
        .build()

    val flightSearchRepository: FlightSearchRepository = FlightSearchRepositoryImpl(
        airportDao = database.airportDao(),
        favoriteDao = database.favoriteDao(),
        searchPreferencesDataStore = SearchPreferencesDataStore(context)
    )
}