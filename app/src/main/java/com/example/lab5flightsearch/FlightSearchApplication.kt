package com.example.lab5flightsearch

import android.app.Application
import com.example.lab5flightsearch.di.AppContainer

class FlightSearchApplication : Application() {

    lateinit var appContainer: AppContainer

    override fun onCreate() {
        super.onCreate()

        appContainer = AppContainer(this)
    }
}