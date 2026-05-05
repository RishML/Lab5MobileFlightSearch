package com.example.lab5flightsearch.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.lab5flightsearch.domain.repository.FlightSearchRepository
import com.example.lab5flightsearch.ui.state.FlightSearchUiState
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class FlightSearchViewModel(
    private val repository: FlightSearchRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(FlightSearchUiState())
    val uiState: StateFlow<FlightSearchUiState> = _uiState

    private var searchJob: Job? = null

    init {
        restoreSavedSearchQuery()
    }

    fun onQueryChanged(query: String) {
        _uiState.update {
            it.copy(query = query)
        }

        searchJob?.cancel()

        if (query.isBlank()) {
            loadFavoriteFlights()
            viewModelScope.launch {
                repository.saveSearchQuery("")
            }
            return
        }

        searchJob = viewModelScope.launch {
            repository.searchAirports(query)
                .catch { error ->
                    _uiState.update {
                        it.copy(errorMessage = error.message)
                    }
                }
                .collect { airports ->
                    _uiState.update {
                        it.copy(
                            suggestions = airports,
                            flights = emptyList(),
                            favoriteFlights = emptyList()
                        )
                    }
                }
        }
    }

    fun onAirportSelected(iataCode: String) {
        _uiState.update {
            it.copy(
                query = iataCode,
                suggestions = emptyList()
            )
        }

        viewModelScope.launch {
            repository.saveSearchQuery(iataCode)
        }

        loadFlights(iataCode)
    }

    fun onFavoriteClick(
        departureCode: String,
        destinationCode: String,
        isFavorite: Boolean
    ) {
        viewModelScope.launch {
            if (isFavorite) {
                repository.removeFavoriteFlight(
                    departureCode = departureCode,
                    destinationCode = destinationCode
                )
            } else {
                repository.addFavoriteFlight(
                    departureCode = departureCode,
                    destinationCode = destinationCode
                )
            }
        }
    }

    fun onFavoriteDelete(
        departureCode: String,
        destinationCode: String
    ) {
        viewModelScope.launch {
            repository.removeFavoriteFlight(
                departureCode = departureCode,
                destinationCode = destinationCode
            )
        }
    }

    private fun restoreSavedSearchQuery() {
        viewModelScope.launch {
            repository.getSavedSearchQuery()
                .catch {
                    loadFavoriteFlights()
                }
                .collect { query ->
                    if (query.isBlank()) {
                        loadFavoriteFlights()
                    } else {
                        _uiState.update {
                            it.copy(query = query)
                        }
                        loadFlights(query)
                    }
                }
        }
    }

    private fun loadFlights(departureCode: String) {
        searchJob?.cancel()

        searchJob = viewModelScope.launch {
            repository.getFlightsFromAirport(departureCode)
                .catch { error ->
                    _uiState.update {
                        it.copy(errorMessage = error.message)
                    }
                }
                .collect { flights ->
                    _uiState.update {
                        it.copy(
                            flights = flights,
                            suggestions = emptyList(),
                            favoriteFlights = emptyList()
                        )
                    }
                }
        }
    }

    private fun loadFavoriteFlights() {
        searchJob?.cancel()

        searchJob = viewModelScope.launch {
            repository.getFavoriteFlights()
                .catch { error ->
                    _uiState.update {
                        it.copy(errorMessage = error.message)
                    }
                }
                .collect { favoriteFlights ->
                    _uiState.update {
                        it.copy(
                            suggestions = emptyList(),
                            flights = emptyList(),
                            favoriteFlights = favoriteFlights
                        )
                    }
                }
        }
    }
}