package com.example.lab5flightsearch

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.lab5flightsearch.ui.theme.Lab5FlightSearchTheme
import androidx.activity.viewModels
import com.example.lab5flightsearch.FlightSearchApplication
import com.example.lab5flightsearch.ui.screen.FlightSearchScreen
import com.example.lab5flightsearch.ui.viewmodel.FlightSearchViewModel
import com.example.lab5flightsearch.ui.viewmodel.FlightSearchViewModelFactory
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.ui.graphics.Color

class MainActivity : ComponentActivity() {

    private val viewModel: FlightSearchViewModel by viewModels {
        FlightSearchViewModelFactory(
            (application as FlightSearchApplication).appContainer.flightSearchRepository
        )
    }

    @OptIn(ExperimentalMaterial3Api::class)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Lab5FlightSearchTheme {
                Scaffold(
                    topBar = {
                        TopAppBar(
                            title = {
                                Text("Flight Search")
                            },
                            colors = TopAppBarDefaults.topAppBarColors(
                                containerColor = MaterialTheme.colorScheme.primary,
                                titleContentColor = Color.White
                            )
                        )
                    }
                ) { innerPadding ->
                    FlightSearchScreen(
                        viewModel = viewModel,
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    Lab5FlightSearchTheme {
        Greeting("Android")
    }
}