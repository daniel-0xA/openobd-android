package com.autodiag.android.screens

import androidx.compose.animation.Crossfade
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.HelpOutline
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.autodiag.android.ui.theme.*

data class MenuAction(
    val label: String,
    val icon: ImageVector,
    val color: Color,
    val action: () -> Unit = {}
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EcuDetailsScreen(
    moduleId: String,
    onBack: () -> Unit
) {
    var viewState by remember { mutableStateOf("menu") }

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { 
                    Text(
                        "Module Control", 
                        color = Primary, 
                        fontWeight = FontWeight.Black, 
                        letterSpacing = (-0.5).sp
                    ) 
                },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back", tint = Text)
                    }
                },
                colors = TopAppBarDefaults.centerAlignedTopAppBarColors(containerColor = Background)
            )
        },
        containerColor = Background
    ) { padding ->
        Crossfade(
            targetState = viewState,
            modifier = Modifier.padding(padding),
            label = "ScreenTransition"
        ) { state ->
            when (state) {
                "menu" -> EcuMenu(moduleId) { viewState = "faults" }
                "faults" -> EcuFaults(moduleId) { viewState = "menu" }
            }
        }
    }
}

@Composable
fun EcuMenu(moduleId: String, onShowFaults: () -> Unit) {
    val menuItems = listOf(
        MenuAction("Info", Icons.Default.Info, Primary),
        MenuAction("Faults", Icons.Default.Warning, Danger, onShowFaults),
        MenuAction("Live data", Icons.Default.ShowChart, Secondary),
        MenuAction("Coding", Icons.Default.Code, Tertiary),
        MenuAction("Adaptation", Icons.Default.Tune, Warning),
        MenuAction("Basic settings", Icons.Default.Settings, TextMuted),
        MenuAction("Output test", Icons.Default.Science, Success),
        MenuAction("Security access", Icons.Default.Lock, Text)
    )

    LazyColumn(
        modifier = Modifier.fillMaxSize().padding(horizontal = 20.dp),
        verticalArrangement = Arrangement.spacedBy(20.dp),
        contentPadding = PaddingValues(bottom = 24.dp)
    ) {
        item {
            Surface(
                modifier = Modifier.fillMaxWidth().border(1.dp, Border, RoundedCornerShape(24.dp)),
                shape = RoundedCornerShape(24.dp),
                color = Card,
                tonalElevation = 4.dp
            ) {
                Column(
                    modifier = Modifier.padding(32.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Icon(Icons.Default.Memory, null, tint = Primary, modifier = Modifier.size(48.dp))
                    Spacer(modifier = Modifier.height(16.dp))
                    Text("Module ID: $moduleId", color = Color.White, fontWeight = FontWeight.Black, fontSize = 20.sp)
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        "Select a diagnostic function to perform on this controller.",
                        color = TextMuted,
                        textAlign = TextAlign.Center,
                        fontSize = 14.sp
                    )
                }
            }
        }

        item {
            LazyVerticalGrid(
                columns = GridCells.Fixed(1), // Using 1 col for consistency with mobile, can adjust for tablet
                modifier = Modifier.heightIn(max = 1000.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp),
                userScrollEnabled = false
            ) {
                items(menuItems) { item ->
                    MenuCard(item)
                }
            }
        }
    }
}

@Composable
fun MenuCard(item: MenuAction) {
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { item.action() },
        shape = RoundedCornerShape(16.dp),
        color = Card,
        tonalElevation = 2.dp
    ) {
        Row(
            modifier = Modifier.padding(20.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(item.icon, null, tint = item.color, modifier = Modifier.size(24.dp))
            Spacer(modifier = Modifier.width(16.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(item.label, color = Color.White, fontWeight = FontWeight.Bold, fontSize = 16.sp)
                Text("Access ${item.label.lowercase()} config", color = TextMuted, fontSize = 12.sp)
            }
            Icon(Icons.Default.ChevronRight, null, tint = TextMuted, modifier = Modifier.size(16.dp))
        }
    }
}

@Composable
fun EcuFaults(moduleId: String, onBack: () -> Unit) {
    Column(modifier = Modifier.fillMaxSize().padding(horizontal = 20.dp)) {
        Row(
            modifier = Modifier.clickable { onBack() }.padding(vertical = 16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(Icons.AutoMirrored.Filled.ArrowBack, null, tint = Primary, modifier = Modifier.size(20.dp))
            Spacer(modifier = Modifier.width(8.dp))
            Text("Back to Functions", color = Primary, fontWeight = FontWeight.Bold)
        }

        Text(
            "CURRENT FAULTS FOR $moduleId",
            style = MaterialTheme.typography.labelLarge.copy(
                color = TextMuted,
                fontWeight = FontWeight.Black,
                letterSpacing = 1.5.sp
            ),
            modifier = Modifier.padding(top = 8.dp, bottom = 16.dp)
        )

        Surface(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp),
            color = Card
        ) {
            Column(
                modifier = Modifier.padding(32.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Icon(Icons.Default.CheckCircle, null, tint = Success, modifier = Modifier.size(48.dp))
                Spacer(modifier = Modifier.height(16.dp))
                Text("No Faults Stored", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 18.sp)
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    "Controller memory is clear. All monitored systems for $moduleId are normal.",
                    color = TextMuted,
                    textAlign = TextAlign.Center,
                    fontSize = 14.sp
                )
            }
        }
    }
}
