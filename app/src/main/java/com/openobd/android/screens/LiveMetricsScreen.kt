package com.openobd.android.screens

import android.app.Activity
import androidx.compose.foundation.background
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
import com.openobd.android.components.CircularGauge
import com.openobd.android.ui.theme.*
import kotlinx.coroutines.delay

@Composable
fun LiveMetricsScreen() {
    var rpm by remember { mutableFloatStateOf(850f) }
    var temp by remember { mutableFloatStateOf(92f) }
    var voltage by remember { mutableFloatStateOf(14.2f) }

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
                    .padding(vertical = 40.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Surface(
                    shape = RoundedCornerShape(16.dp),
                    color = Secondary.copy(alpha = 0.1f),
                    modifier = Modifier.size(64.dp)
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Icon(Icons.Default.ShowChart, null, tint = Secondary, modifier = Modifier.size(32.dp))
                    }
                }
                Text(
                    text = "Real-time OBD-II Stream",
                    style = MaterialTheme.typography.headlineSmall.copy(
                        color = Color.White,
                        fontWeight = FontWeight.Black,
                        letterSpacing = (-0.5).sp
                    ),
                    modifier = Modifier.padding(top = 20.dp)
                )
                Text(
                    text = "PROFILE: GENERIC | UNITS: METRIC",
                    style = MaterialTheme.typography.labelSmall.copy(
                        color = TextMuted,
                        fontWeight = FontWeight.Bold,
                        letterSpacing = 2.sp
                    ),
                    modifier = Modifier.padding(top = 12.dp)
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
                .padding(horizontal = 20.dp),
            verticalArrangement = Arrangement.spacedBy(20.dp),
            contentPadding = PaddingValues(bottom = 20.dp)
        ) {
            item {
                MetricGaugeCard("ENGINE RPM", rpm, 8000f, Primary, "RPM", "0 - 8K")
            }
            item {
                MetricGaugeCard("COOLANT TEMP", temp, 120f, Secondary, "°C", "20 - 120")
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
        shape = RoundedCornerShape(24.dp),
        color = Card,
        modifier = Modifier.fillMaxWidth(),
        tonalElevation = 4.dp
    ) {
        Column(
            modifier = Modifier.padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.padding(bottom = 24.dp)
            ) {
                Box(modifier = Modifier.size(8.dp).background(color, RoundedCornerShape(4.dp)))
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = label,
                    style = MaterialTheme.typography.labelSmall.copy(
                        color = TextMuted,
                        fontWeight = FontWeight.Black,
                        letterSpacing = 1.5.sp
                    )
                )
            }
            
            CircularGauge(
                value = value,
                max = max,
                color = color,
                size = 160.dp,
                strokeWidth = 12.dp,
                unit = unit
            )

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 24.dp),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = range.split(" - ")[0], 
                    style = MaterialTheme.typography.labelSmall.copy(color = TextMuted, fontWeight = FontWeight.Bold)
                )
                Text(
                    text = range.split(" - ")[1], 
                    style = MaterialTheme.typography.labelSmall.copy(color = TextMuted, fontWeight = FontWeight.Bold)
                )
            }
        }
    }
}
