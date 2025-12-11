package com.levelupgamer.app.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.levelupgamer.levelup.MyApp
import com.levelupgamer.levelup.data.repository.EventRepository
import com.levelupgamer.levelup.model.Event

@Composable
fun CommunityScreen(navController: NavController) {
    val context = LocalContext.current
    val eventRepository = remember { EventRepository((context.applicationContext as MyApp).database.eventDao()) }
    val events by eventRepository.getAllEvents().collectAsState(initial = emptyList())

    val weatherViewModel: com.levelupgamer.levelup.ui.viewmodel.WeatherViewModel = androidx.lifecycle.viewmodel.compose.viewModel()
    val weatherState by weatherViewModel.weatherState.collectAsState()

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            Text("Próximos Eventos", style = MaterialTheme.typography.headlineLarge)
        }
        if (events.isEmpty()) {
            item {
                Text("No hay eventos programados en este momento.")
            }
        } else {
            items(events) { event ->
                EventCard(event = event, navController = navController)
            }
        }

        // ClimaCard at the bottom
        item {
            Spacer(Modifier.height(16.dp))
            Text("El Tiempo", style = MaterialTheme.typography.headlineMedium)
            val state = weatherState
            com.levelupgamer.levelup.ui.components.ClimaCard(
                weather = (state as? com.levelupgamer.levelup.ui.viewmodel.WeatherState.Success)?.weather,
                isLoading = state is com.levelupgamer.levelup.ui.viewmodel.WeatherState.Loading,
                error = (state as? com.levelupgamer.levelup.ui.viewmodel.WeatherState.Error)?.message,
                onRetry = { weatherViewModel.fetchWeather() }
            )
        }
    }
}

@Composable
fun EventCard(event: Event, navController: NavController) {
    Card(modifier = Modifier.fillMaxWidth()) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(event.name, style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
            Text("Fecha: ${event.date}")
            Text("Lugar: ${event.locationName}")
            Spacer(Modifier.height(8.dp))
            Text(event.description)
            Spacer(Modifier.height(16.dp))
            Button(onClick = { navController.navigate("event/${event.id}") }, modifier = Modifier.fillMaxWidth()) {
                Text("Ver Detalles e Inscribirse")
            }
        }
    }
}
