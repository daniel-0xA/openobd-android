package com.autodiag.android.screens

import android.app.Activity
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.filled.Sensors
import androidx.compose.material3.*
import androidx.compose.material3.windowsizeclass.ExperimentalMaterial3WindowSizeClassApi
import androidx.compose.material3.windowsizeclass.WindowWidthSizeClass
import androidx.compose.material3.windowsizeclass.calculateWindowSizeClass
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.autodiag.android.ui.theme.*

data class EcuModule(
    val id: String, 
    val name: String, 
    val protocol: String, 
    val status: String, 
    val address: String, 
    val icon: ImageVector
)

@OptIn(ExperimentalMaterial3Api::class, ExperimentalMaterial3WindowSizeClassApi::class)
@Composable
fun EcuListScreen(
    onNavigateToDetails: (String) -> Unit = {}
) {
    val context = LocalContext.current
    val windowSizeClass = calculateWindowSizeClass(activity = context as Activity)
    val columns = when (windowSizeClass.widthSizeClass) {
        WindowWidthSizeClass.Compact -> 1
        WindowWidthSizeClass.Medium -> 2
        else -> 4
    }
    val isExpanded = windowSizeClass.widthSizeClass > WindowWidthSizeClass.Medium

    val modules = remember {
        listOf(
            EcuModule("1", "Engine Control Module (ECM)", "ISO 15765-4 (CAN)", "Online", "0x7E0", Icons.Default.Sensors),
            EcuModule("2", "Transmission Control (TCM)", "ISO 15765-4 (CAN)", "Online", "0x7E1", Icons.Default.Settings),
            EcuModule("3", "ABS / Chassis Control", "ISO 15765-4 (CAN)", "Online", "0x7E2", Icons.Default.DiscFull),
            EcuModule("4", "HVAC / Climate Control", "ISO 15765-4 (CAN)", "Online", "0x7E3", Icons.Default.Thermostat),
            EcuModule("5", "Instrument Cluster (IPC)", "ISO 15765-4 (CAN)", "Online", "0x7E4", Icons.Default.Speed),
            EcuModule("6", "Airbag (SRS) Module", "ISO 9141-2", "Online", "0x7E5", Icons.Default.Shield),
            EcuModule("7", "Power Steering (EPS)", "ISO 15765-4 (CAN)", "Online", "0x7E6", Icons.Default.DirectionsCar),
            EcuModule("8", "Body Control Module (BCM)", "ISO 14230-4 (KWP)", "Online", "0x7E7", Icons.Default.Memory),
            EcuModule("9", "Battery Management (BMS)", "ISO 15765-4 (CAN)", "Online", "0x7E8", Icons.Default.ElectricBolt),
            EcuModule("10", "Gateway Module (GWM)", "J1939", "Online", "0x716", Icons.Default.Hub),
            EcuModule("11", "Driver Door Module (DDM)", "CAN-Bus", "Online", "0x740", Icons.Default.Lock),
            EcuModule("12", "Passenger Door Module (PDM)", "CAN-Bus", "Online", "0x741", Icons.Default.Lock),
            EcuModule("13", "Seat Control Module (DSM)", "CAN-Bus", "Online", "0x744", Icons.Default.DirectionsCar),
            EcuModule("14", "Infotainment (APIM)", "ISO 15765-4 (CAN)", "Online", "0x7D1", Icons.Default.Radio),
            EcuModule("15", "Telematics Control (TCU)", "ISO 15765-4 (CAN)", "Online", "0x7D0", Icons.Default.Wifi),
            EcuModule("16", "Tire Pressure (TPMS)", "RF-Bridge", "Online", "0x751", Icons.Default.DiscFull),
            EcuModule("17", "Parking Aid Module (PAM)", "ISO 15765-4 (CAN)", "Online", "0x736", Icons.Default.Visibility),
            EcuModule("18", "Adaptive Cruise (ACC)", "ISO 15765-4 (CAN)", "Offline", "0x7B4", Icons.Default.Visibility),
            EcuModule("19", "Headlamp Control (HCM)", "CAN-Bus", "Online", "0x734", Icons.Default.Lightbulb),
            EcuModule("20", "Data Link Connector (DLC)", "Physical", "Online", "0x710", Icons.Default.Link)
        )
    }

    Scaffold(
        topBar = {
            Column(modifier = Modifier.padding(horizontal = 20.dp, vertical = 24.dp)) {
                Text(
                    text = "ACTIVE ECU NETWORK",
                    style = MaterialTheme.typography.labelLarge.copy(
                        color = TextMuted,
                        fontWeight = FontWeight.Black,
                        letterSpacing = 1.5.sp
                    )
                )
            }
        },
        containerColor = Background
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            LazyVerticalGrid(
                columns = GridCells.Fixed(columns),
                modifier = Modifier
                    .weight(1f)
                    .padding(horizontal = 20.dp)
                    .then(if (isExpanded) Modifier.widthIn(max = 1200.dp) else Modifier.fillMaxWidth()),
                contentPadding = PaddingValues(bottom = 20.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(modules) { module ->
                    EcuItem(module, onClick = { onNavigateToDetails(module.id) })
                }
            }
            
            Surface(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(20.dp),
                shape = RoundedCornerShape(16.dp),
                color = Card
            ) {
                Row(
                    modifier = Modifier.padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    Icon(Icons.Default.Link, null, tint = Secondary, modifier = Modifier.size(20.dp))
                    Text(
                        text = "Scanning all 127 available addresses on CAN High-Speed bus...",
                        style = MaterialTheme.typography.labelSmall.copy(color = TextMuted, fontWeight = FontWeight.Bold),
                        modifier = Modifier.weight(1f)
                    )
                }
            }
        }
    }
}

@Composable
fun EcuItem(module: EcuModule, onClick: () -> Unit) {
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() },
        shape = RoundedCornerShape(16.dp),
        color = Card,
        tonalElevation = 2.dp
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(44.dp)
                    .clip(RoundedCornerShape(10.dp))
                    .background(if (module.status == "Online") Primary.copy(alpha = 0.1f) else TextMuted.copy(alpha = 0.1f)),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    module.icon,
                    contentDescription = null,
                    tint = if (module.status == "Online") Primary else TextMuted,
                    modifier = Modifier.size(24.dp)
                )
            }
            Spacer(modifier = Modifier.width(16.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = module.name,
                    style = MaterialTheme.typography.bodyMedium.copy(color = Color.White, fontWeight = FontWeight.Bold)
                )
                Text(
                    text = module.protocol,
                    style = MaterialTheme.typography.labelSmall.copy(color = TextMuted, fontWeight = FontWeight.Medium)
                )
            }
            Column(horizontalAlignment = Alignment.End, verticalArrangement = Arrangement.spacedBy(6.dp)) {
                Text(
                    text = module.address,
                    style = MaterialTheme.typography.labelSmall.copy(
                        color = TextMuted, 
                        fontWeight = FontWeight.Bold,
                        letterSpacing = 1.sp
                    )
                )
                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(6.dp))
                        .background(if (module.status == "Online") Success.copy(alpha = 0.15f) else TextMuted.copy(alpha = 0.15f))
                        .padding(horizontal = 8.dp, vertical = 4.dp)
                ) {
                    Text(
                        text = module.status.uppercase(),
                        style = MaterialTheme.typography.labelSmall.copy(
                            fontWeight = FontWeight.Black,
                            color = if (module.status == "Online") Success else TextMuted,
                            fontSize = 9.sp
                        )
                    )
                }
            }
        }
    }
}
