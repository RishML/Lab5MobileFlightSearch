package com.example.lab5flightsearch.ui.screen.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.lab5flightsearch.domain.model.FavoriteFlight

@Composable
fun FavoriteItem(
    favoriteFlight: FavoriteFlight,
    onFavoriteDelete: (
        departureCode: String,
        destinationCode: String
    ) -> Unit
) {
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
                    text = favoriteFlight.departureCode,
                    style = MaterialTheme.typography.titleMedium
                )

                Text(
                    text = "ARRIVE",
                    style = MaterialTheme.typography.labelMedium,
                    modifier = Modifier.padding(top = 8.dp)
                )

                Text(
                    text = favoriteFlight.destinationCode,
                    style = MaterialTheme.typography.titleMedium
                )
            }

            IconButton(
                onClick = {
                    onFavoriteDelete(
                        favoriteFlight.departureCode,
                        favoriteFlight.destinationCode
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