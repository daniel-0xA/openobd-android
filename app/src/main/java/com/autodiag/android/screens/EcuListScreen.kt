package com.autodiag.android.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ChevronRight
import androidx.compose.material.icons.filled.Computer
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.runtime.remember
import com.autodiag.android.ui.theme.*

data class EcuModule(val id: String, val name: String, val status: String)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EcuListScreen() {
    val modules = remember {
        listOf(
            EcuModule("1", "Engine Control Module (ECM)", "Online"),
            EcuModule("2", "Transmission Control Module (TCM)", "Online"),
            EcuModule("3", "Anti-lock Braking System (ABS)", "Online"),
            EcuModule("4", "Supplemental Restraint System (SRS)", "Online"),
            EcuModule("5", "Body Control Module (BCM)", "Online")
        )
    }

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text("ECU Modules", color = Primary, fontWeight = FontWeight.Bold) },
                colors = TopAppBarDefaults.centerAlignedTopAppBarColors(containerColor = Background)
            )
        },
        containerColor = Background
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(modules) { module ->
                EcuItem(module)
            }
        }
    }
}

@Composable
fun EcuItem(module: EcuModule) {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        color = Card
    ) {
        Row(
            modifier = Modifier
                .padding(16.dp)
                .fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(Icons.Default.Computer, contentDescription = null, tint = Primary, modifier = Modifier.size(24.dp))
            Spacer(modifier = Modifier.width(16.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(text = module.name, style = MaterialTheme.typography.bodyLarge.copy(color = Text, fontWeight = FontWeight.SemiBold))
                Text(text = "Status: ${module.status}", style = MaterialTheme.typography.bodySmall.copy(color = Success))
            }
            Icon(Icons.Default.ChevronRight, contentDescription = null, tint = TextMuted)
        }
    }
}
