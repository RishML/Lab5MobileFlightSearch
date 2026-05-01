package com.example.lab5flightsearch.ui.screen.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Divider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.lab5flightsearch.domain.model.Airport

@Composable
fun AirportItem(
    airport: Airport,
    onClick: (String) -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clickable {
                onClick(airport.iataCode)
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