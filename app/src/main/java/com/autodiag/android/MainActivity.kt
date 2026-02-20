package com.autodiag.android

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Dashboard
import androidx.compose.material.icons.filled.List
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.ShowChart
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.autodiag.android.components.ConnectionOverlay
import com.autodiag.android.screens.*
import com.autodiag.android.ui.theme.*

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            AutoDiagTheme {
                var isConnected by rememberSaveable { mutableStateOf(false) }

                if (!isConnected) {
                    ConnectionOverlay(
                        onConnected = { isConnected = true },
                        onDismiss = {}
                    )
                } else {
                    val navController = rememberNavController()
                    val navBackStackEntry by navController.currentBackStackEntryAsState()
                    val currentDestination = navBackStackEntry?.destination

                    Scaffold(
                        bottomBar = {
                            if (currentDestination?.route != null && 
                                !currentDestination.route!!.startsWith("ecu_details")) {
                                NavigationBar(
                                    containerColor = Card,
                                    contentColor = Text,
                                    tonalElevation = 8.dp,
                                    modifier = Modifier.height(80.dp)
                                ) {
                                    NavigationBarItem(
                                        selected = currentDestination.route == "dashboard",
                                        onClick = { 
                                            navController.navigate("dashboard") {
                                                popUpTo("dashboard") { saveState = true }
                                                launchSingleTop = true
                                                restoreState = true
                                            }
                                        },
                                        icon = { Icon(Icons.Default.Dashboard, contentDescription = null, modifier = Modifier.size(24.dp)) },
                                        label = { Text("Dash", fontWeight = FontWeight.Bold, fontSize = 10.sp) },
                                        colors = NavigationBarItemDefaults.colors(
                                            selectedIconColor = Primary,
                                            unselectedIconColor = TextMuted,
                                            indicatorColor = Primary.copy(alpha = 0.1f),
                                            selectedTextColor = Primary,
                                            unselectedTextColor = TextMuted
                                        )
                                    )
                                    NavigationBarItem(
                                        selected = currentDestination.route == "ecu_list",
                                        onClick = { 
                                            navController.navigate("ecu_list") {
                                                popUpTo("dashboard") { saveState = true }
                                                launchSingleTop = true
                                                restoreState = true
                                            }
                                        },
                                        icon = { Icon(Icons.Default.List, contentDescription = null, modifier = Modifier.size(24.dp)) },
                                        label = { Text("ECUs", fontWeight = FontWeight.Bold, fontSize = 10.sp) },
                                        colors = NavigationBarItemDefaults.colors(
                                            selectedIconColor = Primary,
                                            unselectedIconColor = TextMuted,
                                            indicatorColor = Primary.copy(alpha = 0.1f),
                                            selectedTextColor = Primary,
                                            unselectedTextColor = TextMuted
                                        )
                                    )
                                    NavigationBarItem(
                                        selected = currentDestination.route == "live_metrics",
                                        onClick = { 
                                            navController.navigate("live_metrics") {
                                                popUpTo("dashboard") { saveState = true }
                                                launchSingleTop = true
                                                restoreState = true
                                            }
                                        },
                                        icon = { Icon(Icons.Default.ShowChart, contentDescription = null, modifier = Modifier.size(24.dp)) },
                                        label = { Text("Live", fontWeight = FontWeight.Bold, fontSize = 10.sp) },
                                        colors = NavigationBarItemDefaults.colors(
                                            selectedIconColor = Primary,
                                            unselectedIconColor = TextMuted,
                                            indicatorColor = Primary.copy(alpha = 0.1f),
                                            selectedTextColor = Primary,
                                            unselectedTextColor = TextMuted
                                        )
                                    )
                                    NavigationBarItem(
                                        selected = currentDestination.route == "settings",
                                        onClick = { 
                                            navController.navigate("settings") {
                                                popUpTo("dashboard") { saveState = true }
                                                launchSingleTop = true
                                                restoreState = true
                                            }
                                        },
                                        icon = { Icon(Icons.Default.Settings, contentDescription = null, modifier = Modifier.size(24.dp)) },
                                        label = { Text("Set", fontWeight = FontWeight.Bold, fontSize = 10.sp) },
                                        colors = NavigationBarItemDefaults.colors(
                                            selectedIconColor = Primary,
                                            unselectedIconColor = TextMuted,
                                            indicatorColor = Primary.copy(alpha = 0.1f),
                                            selectedTextColor = Primary,
                                            unselectedTextColor = TextMuted
                                        )
                                    )
                                }
                            }
                        }
                    ) { innerPadding ->
                        NavHost(
                            navController = navController, 
                            startDestination = "dashboard",
                            modifier = Modifier.padding(innerPadding)
                        ) {
                            composable("dashboard") {
                                DashboardScreen(
                                    onNavigateToDiagnostics = { navController.navigate("diagnostics") },
                                    onNavigateToMaintenance = { navController.navigate("maintenance") },
                                    onDisconnect = { isConnected = false }
                                )
                            }
                            composable("ecu_list") {
                                EcuListScreen(
                                    onNavigateToDetails = { id -> navController.navigate("ecu_details/$id") }
                                )
                            }
                            composable("live_metrics") {
                                LiveMetricsScreen()
                            }
                            composable("settings") {
                                SettingsScreen()
                            }
                            composable("diagnostics") {
                                DiagnosticsScreen()
                            }
                            composable("maintenance") {
                                MaintenanceScreen()
                            }
                            composable(
                                "ecu_details/{moduleId}",
                                arguments = listOf(navArgument("moduleId") { type = NavType.StringType })
                            ) { backStackEntry ->
                                val moduleId = backStackEntry.arguments?.getString("moduleId") ?: ""
                                EcuDetailsScreen(
                                    moduleId = moduleId,
                                    onBack = { navController.popBackStack() }
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}
