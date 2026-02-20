package com.openobd.android.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.openobd.android.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SettingsScreen() {
    var unitsImperial by remember { mutableStateOf(false) }
    var darkMode by remember { mutableStateOf(true) }
    var vehicleIndex by remember { mutableIntStateOf(0) }
    val vehicles = listOf("Generic OBD-II", "Tesla Model 3", "Ford F-150", "Porsche 911", "Semi Truck", "Nissan Leaf")

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { 
                    Text(
                        "Settings", 
                        color = Primary, 
                        fontWeight = FontWeight.Black, 
                        letterSpacing = (-0.5).sp
                    ) 
                },
                colors = TopAppBarDefaults.centerAlignedTopAppBarColors(containerColor = Background)
            )
        },
        containerColor = Background
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
                .padding(horizontal = 20.dp),
            verticalArrangement = Arrangement.spacedBy(24.dp),
            contentPadding = PaddingValues(bottom = 24.dp)
        ) {
            item {
                SettingsSection("PREFERENCES") {
                    Column {
                        SettingsToggleItem(
                            icon = Icons.Default.Thermostat,
                            label = "Use Imperial Units",
                            checked = unitsImperial,
                            onCheckedChange = { unitsImperial = it },
                            color = Secondary
                        )
                        HorizontalDivider(color = Border, thickness = 1.dp, modifier = Modifier.padding(horizontal = 16.dp))
                        SettingsToggleItem(
                            icon = Icons.Default.Settings,
                            label = "Dark Mode",
                            checked = darkMode,
                            onCheckedChange = { darkMode = it },
                            color = Tertiary
                        )
                        HorizontalDivider(color = Border, thickness = 1.dp, modifier = Modifier.padding(horizontal = 16.dp))
                        SettingsSelectorItem(
                            icon = Icons.Default.DirectionsCar,
                            label = "Vehicle Profile",
                            value = vehicles[vehicleIndex],
                            onClick = { vehicleIndex = (vehicleIndex + 1) % vehicles.size },
                            color = Primary
                        )
                    }
                }
            }

            item {
                SettingsSection("SYSTEM") {
                    Column {
                        SettingsActionItem(
                            icon = Icons.Default.Delete,
                            label = "Factory Reset",
                            onClick = { /* Handle Reset */ },
                            color = Danger
                        )
                        HorizontalDivider(color = Border, thickness = 1.dp, modifier = Modifier.padding(horizontal = 16.dp))
                        SettingsInfoItem(
                            icon = Icons.Default.Info,
                            label = "App Version",
                            value = "v1.0.2-tech",
                            color = TextMuted
                        )
                    }
                }
            }

            item {
                Box(modifier = Modifier.fillMaxWidth().padding(top = 20.dp), contentAlignment = Alignment.Center) {
                    Text(
                        text = "OpenoOBD Prototype - Developer Edition",
                        style = MaterialTheme.typography.labelSmall.copy(
                            color = FooterText,
                            fontWeight = FontWeight.Bold,
                            letterSpacing = 0.5.sp
                        )
                    )
                }
            }
        }
    }
}

@Composable
fun SettingsSection(title: String, content: @Composable () -> Unit) {
    Column {
        Text(
            text = title,
            style = MaterialTheme.typography.labelLarge.copy(
                color = TextMuted,
                fontWeight = FontWeight.Black,
                letterSpacing = 1.5.sp
            ),
            modifier = Modifier.padding(start = 8.dp, bottom = 12.dp)
        )
        Surface(
            shape = RoundedCornerShape(20.dp),
            color = Card,
            modifier = Modifier.fillMaxWidth(),
            tonalElevation = 2.dp
        ) {
            content()
        }
    }
}

@Composable
fun SettingsToggleItem(
    icon: ImageVector,
    label: String,
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit,
    color: Color
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(20.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Box(
                modifier = Modifier.size(32.dp).clip(RoundedCornerShape(8.dp)).background(color.copy(alpha = 0.1f)),
                contentAlignment = Alignment.Center
            ) {
                Icon(icon, null, tint = color, modifier = Modifier.size(18.dp))
            }
            Spacer(modifier = Modifier.width(16.dp))
            Text(label, color = Color.White, fontSize = 15.sp, fontWeight = FontWeight.SemiBold)
        }
        Switch(
            checked = checked,
            onCheckedChange = onCheckedChange,
            colors = SwitchDefaults.colors(
                checkedThumbColor = Primary,
                checkedTrackColor = Primary.copy(alpha = 0.5f),
                uncheckedThumbColor = SwitchUncheckedThumb,
                uncheckedTrackColor = SwitchUncheckedTrack
            )
        )
    }
}

@Composable
fun SettingsSelectorItem(
    icon: ImageVector,
    label: String,
    value: String,
    onClick: () -> Unit,
    color: Color
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() }
            .padding(20.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Box(
                modifier = Modifier.size(32.dp).clip(RoundedCornerShape(8.dp)).background(color.copy(alpha = 0.1f)),
                contentAlignment = Alignment.Center
            ) {
                Icon(icon, null, tint = color, modifier = Modifier.size(18.dp))
            }
            Spacer(modifier = Modifier.width(16.dp))
            Text(label, color = Color.White, fontSize = 15.sp, fontWeight = FontWeight.SemiBold)
        }
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text(value, color = TextMuted, fontSize = 14.sp, fontWeight = FontWeight.Medium)
            Icon(Icons.Default.ChevronRight, null, tint = TextMuted, modifier = Modifier.size(16.dp))
        }
    }
}

@Composable
fun SettingsActionItem(
    icon: ImageVector,
    label: String,
    onClick: () -> Unit,
    color: Color
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() }
            .padding(20.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier.size(32.dp).clip(RoundedCornerShape(8.dp)).background(color.copy(alpha = 0.1f)),
            contentAlignment = Alignment.Center
        ) {
            Icon(icon, null, tint = color, modifier = Modifier.size(18.dp))
        }
        Spacer(modifier = Modifier.width(16.dp))
        Text(label, color = color, fontSize = 15.sp, fontWeight = FontWeight.Bold)
    }
}

@Composable
fun SettingsInfoItem(
    icon: ImageVector,
    label: String,
    value: String,
    color: Color
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(20.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Box(
                modifier = Modifier.size(32.dp).clip(RoundedCornerShape(8.dp)).background(color.copy(alpha = 0.1f)),
                contentAlignment = Alignment.Center
            ) {
                Icon(icon, null, tint = color, modifier = Modifier.size(18.dp))
            }
            Spacer(modifier = Modifier.width(16.dp))
            Text(label, color = Color.White, fontSize = 15.sp, fontWeight = FontWeight.SemiBold)
        }
        Text(value, color = TextMuted, fontSize = 14.sp, fontWeight = FontWeight.Bold)
    }
}
