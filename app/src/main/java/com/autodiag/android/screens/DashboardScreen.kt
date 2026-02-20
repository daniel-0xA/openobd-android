package com.autodiag.android.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.autodiag.android.ui.theme.*

import com.autodiag.android.components.CircularGauge
import com.autodiag.android.components.ConnectionOverlay

data class ActivityItem(
    val id: String,
    val title: String,
    val desc: String,
    val time: String,
    val color: Color,
    val icon: ImageVector,
    val status: String
)

@Composable
fun DashboardScreen(
    onNavigateToDiagnostics: () -> Unit = {},
    onNavigateToMaintenance: () -> Unit = {}
) {
    var showConnectionOverlay by remember { mutableStateOf(true) }
    var isConnected by remember { mutableStateOf(false) }

    val scans = remember {
        listOf(
            ActivityItem("1", "Full System Scan", "All systems normal", "12:30 PM", Success, Icons.Default.CheckCircle, "Healthy"),
            ActivityItem("2", "System Check (Faults Found)", "2 diagnostic trouble code(s)", "10:15 AM", Danger, Icons.Default.Error, "Faulty")
        )
    }

    if (showConnectionOverlay) {
        ConnectionOverlay(
            onConnected = { 
                isConnected = true
                showConnectionOverlay = false 
            },
            onDismiss = { /* Handle dismiss if needed */ }
        )
    }

    Scaffold(
        topBar = {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "AutoDiag Dashboard",
                    style = MaterialTheme.typography.headlineMedium.copy(
                        fontWeight = FontWeight.Bold,
                        color = Primary
                    )
                )
                IconButton(onClick = { /* Handle Disconnect */ }) {
                    Icon(Icons.Default.Logout, contentDescription = "Logout", tint = Text)
                }
            }
        },
        containerColor = Background
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
                .padding(horizontal = 16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            item {
                StatusCard("Healthy", "Feb 19, 2026, 12:30 PM")
            }

            item {
                StatsGrid()
            }

            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "RECENT ACTIVITY",
                        style = MaterialTheme.typography.labelLarge.copy(
                            color = TextMuted,
                            fontWeight = FontWeight.Bold,
                            letterSpacing = 1.sp
                        )
                    )
                    TextButton(onClick = { /* Clear History */ }) {
                        Text("Clear History", color = TextMuted)
                    }
                }
            }

            items(scans) { scan ->
                ActivityCard(scan, onClick = onNavigateToDiagnostics)
            }
            
            item {
                Spacer(modifier = Modifier.height(16.dp))
            }
        }
    }
}

@Composable
fun StatusCard(status: String, lastScanned: String) {
    val statusColor = if (status == "Healthy") Success else Danger
    val icon = if (status == "Healthy") Icons.Default.CheckCircle else Icons.Default.Error

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(16.dp))
            .background(
                Brush.verticalGradient(
                    listOf(Card, Background)
                )
            )
            .padding(start = 6.dp)
            .background(statusColor)
            .padding(start = 0.dp)
            .background(Card)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                icon,
                contentDescription = null,
                modifier = Modifier.size(48.dp),
                tint = statusColor
            )
            Spacer(modifier = Modifier.width(16.dp))
            Column(modifier = Modifier.weight(1.0f)) {
                Text(
                    text = "Vehicle Health: ${status.uppercase()}",
                    style = MaterialTheme.typography.titleMedium.copy(
                        fontWeight = FontWeight.Bold,
                        color = Text
                    )
                )
                Text(
                    text = "Last scanned: $lastScanned",
                    style = MaterialTheme.typography.bodySmall.copy(color = TextMuted)
                )
            }
            Box(
                modifier = Modifier
                    .clip(RoundedCornerShape(4.dp))
                    .background(statusColor.copy(alpha = 0.2f))
                    .padding(horizontal = 8.dp, vertical = 4.dp)
            ) {
                Text(
                    text = status,
                    style = MaterialTheme.typography.labelSmall.copy(
                        fontWeight = FontWeight.Bold,
                        color = statusColor
                    )
                )
            }
        }
    }
}

@Composable
fun StatsGrid() {
    Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
        Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
            GaugeCard("RPM", 850f, 8000f, Primary, "RPM", Modifier.weight(1f))
            GaugeCard("COOLANT", 92f, 130f, Secondary, "°C", Modifier.weight(1f))
        }
        Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
            GaugeCard("VOLTAGE", 14.2f, 18f, Warning, "V", Modifier.weight(1f))
            GaugeCard("FUEL", 75f, 100f, Tertiary, "%", Modifier.weight(1f))
        }
    }
}

@Composable
fun GaugeCard(label: String, value: Float, max: Float, color: Color, unit: String, modifier: Modifier = Modifier) {
    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(12.dp),
        color = Card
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
                )
            )
            Spacer(modifier = Modifier.height(8.dp))
            CircularGauge(
                value = value,
                max = max,
                color = color,
                size = 100.dp,
                strokeWidth = 8.dp,
                unit = unit
            )
        }
    }
}

@Composable
fun ActivityCard(item: ActivityItem, onClick: () -> Unit) {
    Surface(
        modifier = Modifier.fillMaxWidth().clickable { onClick() },
        shape = RoundedCornerShape(12.dp),
        color = Card
    ) {
        Row(
            modifier = Modifier
                .padding(16.dp)
                .fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(36.dp)
                    .clip(RoundedCornerShape(18.dp))
                    .background(item.color.copy(alpha = 0.1f)),
                contentAlignment = Alignment.Center
            ) {
                Icon(item.icon, contentDescription = null, tint = item.color, modifier = Modifier.size(20.dp))
            }
            Spacer(modifier = Modifier.width(16.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(text = item.title, style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Bold, color = Text))
                Text(text = item.desc, style = MaterialTheme.typography.bodySmall.copy(color = TextMuted))
            }
            Text(text = item.time, style = MaterialTheme.typography.labelSmall.copy(color = TextMuted))
        }
    }
}
