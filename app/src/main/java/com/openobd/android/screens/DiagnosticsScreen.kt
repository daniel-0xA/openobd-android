package com.openobd.android.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.openobd.android.ui.theme.*
import kotlinx.coroutines.delay

@Composable
fun DiagnosticsScreen() {
    var isScanning by remember { mutableStateOf(false) }
    var progress by remember { mutableFloatStateOf(0f) }
    val systems = listOf("ECM", "TCM", "ABS", "SRS", "BCM", "BMS", "IPC", "TPMS")

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text("Diagnostics", color = Primary, fontWeight = FontWeight.Bold) },
                colors = TopAppBarDefaults.centerAlignedTopAppBarColors(containerColor = Background)
            )
        },
        containerColor = Background
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Surface(
                shape = RoundedCornerShape(16.dp),
                color = Card,
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier.padding(24.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Icon(
                        if (isScanning) Icons.Default.Search else Icons.Default.PlayArrow,
                        null,
                        tint = Primary,
                        modifier = Modifier.size(64.dp)
                    )
                    Spacer(modifier = Modifier.height(16.dp))
                    Text(
                        if (isScanning) "Scanning Vehicle Systems..." else "System Ready",
                        style = MaterialTheme.typography.titleMedium.copy(color = Color.White, fontWeight = FontWeight.Bold)
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        "Perform a full system sweep to identify diagnostic trouble codes.",
                        style = MaterialTheme.typography.bodySmall.copy(color = TextMuted),
                        modifier = Modifier.padding(horizontal = 16.dp)
                    )
                    Spacer(modifier = Modifier.height(24.dp))
                    
                    if (isScanning) {
                        LinearProgressIndicator(
                            progress = progress,
                            modifier = Modifier.fillMaxWidth().height(8.dp).clip(RoundedCornerShape(4.dp)),
                            color = Primary,
                            trackColor = Color.White.copy(alpha = 0.1f)
                        )
                    } else {
                        Button(
                            onClick = {
                                isScanning = true
                                progress = 0f
                            },
                            colors = ButtonDefaults.buttonColors(containerColor = Primary),
                            shape = RoundedCornerShape(12.dp),
                            modifier = Modifier.fillMaxWidth().height(50.dp)
                        ) {
                            Text("START FULL SCAN", color = Color.Black, fontWeight = FontWeight.Bold)
                        }
                    }
                }
            }

            if (isScanning) {
                LaunchedEffect(Unit) {
                    while (progress < 1f) {
                        delay(500)
                        progress += 0.05f
                    }
                    isScanning = false
                }
            }

            Spacer(modifier = Modifier.height(24.dp))
            
            Text(
                "SYSTEM STATUS",
                style = MaterialTheme.typography.labelLarge.copy(color = TextMuted, fontWeight = FontWeight.Bold),
                modifier = Modifier.align(Alignment.Start).padding(start = 8.dp, bottom = 12.dp)
            )

            LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                items(systems) { system ->
                    Surface(
                        shape = RoundedCornerShape(12.dp),
                        color = Card,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Row(
                            modifier = Modifier.padding(16.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(system, color = Color.White, fontWeight = FontWeight.SemiBold)
                            Text("NORMAL", color = Success, style = MaterialTheme.typography.labelSmall)
                        }
                    }
                }
            }
        }
    }
}
