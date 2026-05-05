package com.example.lab5flightsearch.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.lab5flightsearch.domain.repository.FlightSearchRepository

class FlightSearchViewModelFactory(
    private val repository: FlightSearchRepository
) : ViewModelProvider.Factory {

    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(FlightSearchViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return FlightSearchViewModel(repository) as T
        }

        throw IllegalArgumentException("Unknown ViewModel class")
    }
}