package com.levelupgamer.levelup.ui.components

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.levelupgamer.levelup.model.WeatherResponse

@Composable
fun ClimaCard(
    weather: WeatherResponse?,
    isLoading: Boolean,
    error: String?,
    onRetry: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer)
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "Clima Actual (Santiago)",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )
            Spacer(modifier = Modifier.height(8.dp))

            if (isLoading) {
                CircularProgressIndicator()
            } else if (error != null) {
                Text("Error: $error", color = MaterialTheme.colorScheme.error)
                Button(onClick = onRetry) {
                    Text("Reintentar")
                }
            } else if (weather != null) {
                Text(
                    text = "${weather.currentWeather.temperature}°C",
                    style = MaterialTheme.typography.displayMedium,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = "Viento: ${weather.currentWeather.windSpeed} km/h",
                    style = MaterialTheme.typography.bodyMedium
                )
                Text(
                    text = getWeatherDescription(weather.currentWeather.weatherCode),
                    style = MaterialTheme.typography.bodyMedium
                )
            }
        }
    }
}

fun getWeatherDescription(code: Int): String {
    return when (code) {
        0 -> "Cielo despejado"
        1, 2, 3 -> "Parcialmente nublado"
        45, 48 -> "Niebla"
        51, 53, 55 -> "Llovizna"
        61, 63, 65 -> "Lluvia"
        71, 73, 75 -> "Nieve"
        95, 96, 99 -> "Tormenta eléctrica"
        else -> "Código: $code"
    }
}
