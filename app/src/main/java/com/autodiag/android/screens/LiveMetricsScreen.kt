package com.autodiag.android.screens

import android.app.Activity
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ShowChart
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.autodiag.android.components.CircularGauge
import com.autodiag.android.ui.theme.*
import kotlinx.coroutines.delay

@Composable
fun LiveMetricsScreen() {
    var rpm by remember { mutableStateOf(850f) }
    var temp by remember { mutableStateOf(92f) }
    var voltage by remember { mutableStateOf(14.2f) }

    // Mock data simulation
    LaunchedEffect(Unit) {
        while (true) {
            delay(1000)
            rpm += (Math.random() * 20 - 10).toFloat()
            temp += (Math.random() * 0.4 - 0.2).toFloat()
            voltage = (voltage + (Math.random() * 0.1 - 0.05).toFloat()).coerceIn(12.5f, 14.8f)
        }
    }

    Scaffold(
        topBar = {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 32.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Icon(Icons.Default.ShowChart, null, tint = Secondary, modifier = Modifier.size(48.dp))
                Text(
                    text = "Real-time OBD-II Stream",
                    style = MaterialTheme.typography.titleLarge.copy(
                        color = Color.White,
                        fontWeight = FontWeight.Bold
                    ),
                    modifier = Modifier.padding(top = 16.dp)
                )
                Text(
                    text = "PROFILE: GENERIC | UNITS: METRIC",
                    style = MaterialTheme.typography.labelSmall.copy(
                        color = TextMuted,
                        letterSpacing = 1.sp
                    ),
                    modifier = Modifier.padding(top = 8.dp)
                )
            }
        },
        containerColor = Background
    ) { padding ->
        LazyVerticalGrid(
            columns = GridCells.Fixed(1),
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            item {
                MetricGaugeCard("ENGINE RPM", rpm, 8000f, Primary, "RPM", "0 - 8K")
            }
            item {
                MetricGaugeCard("COOLANT", temp, 120f, Secondary, "°C", "20 - 120")
            }
            item {
                MetricGaugeCard("ENGINE LOAD", 18f, 100f, Tertiary, "%", "0% - 100%")
            }
            item {
                MetricGaugeCard("VOLTAGE", voltage, 16f, Warning, "V", "10V - 16V")
            }
        }
    }
}

@Composable
fun MetricGaugeCard(
    label: String,
    value: Float,
    max: Float,
    color: Color,
    unit: String,
    range: String
) {
    Surface(
        shape = RoundedCornerShape(16.dp),
        color = Card,
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = label,
                style = MaterialTheme.typography.labelSmall.copy(
                    color = TextMuted,
                    fontWeight = FontWeight.Bold,
                    letterSpacing = 1.sp
                ),
                modifier = Modifier.padding(bottom = 20.dp)
            )
            
            CircularGauge(
                value = value,
                max = max,
                color = color,
                size = 140.dp,
                unit = unit
            )

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 16.dp),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(range.split(" - ")[0], style = MaterialTheme.typography.labelSmall.copy(color = TextMuted))
                Text(range.split(" - ")[1], style = MaterialTheme.typography.labelSmall.copy(color = TextMuted))
            }
        }
    }
}
