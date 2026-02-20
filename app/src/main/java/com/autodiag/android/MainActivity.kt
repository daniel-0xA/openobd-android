package com.autodiag.android

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Dashboard
import androidx.compose.material.icons.filled.List
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.ShowChart
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.autodiag.android.screens.*
import com.autodiag.android.ui.theme.*

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            AutoDiagTheme {
                val navController = rememberNavController()
                val navBackStackEntry by navController.currentBackStackEntryAsState()
                val currentDestination = navBackStackEntry?.destination

                Scaffold(
                    bottomBar = {
                        NavigationBar(
                            containerColor = Card,
                            contentColor = Text
                        ) {
                            NavigationBarItem(
                                selected = currentDestination?.route == "dashboard",
                                onClick = { navController.navigate("dashboard") },
                                icon = { Icon(Icons.Default.Dashboard, contentDescription = null) },
                                label = { Text("Dash") },
                                colors = NavigationBarItemDefaults.colors(
                                    selectedIconColor = Primary,
                                    unselectedIconColor = TextMuted,
                                    indicatorColor = Primary.copy(alpha = 0.1f)
                                )
                            )
                            NavigationBarItem(
                                selected = currentDestination?.route == "ecu_list",
                                onClick = { navController.navigate("ecu_list") },
                                icon = { Icon(Icons.Default.List, contentDescription = null) },
                                label = { Text("ECUs") },
                                colors = NavigationBarItemDefaults.colors(
                                    selectedIconColor = Primary,
                                    unselectedIconColor = TextMuted,
                                    indicatorColor = Primary.copy(alpha = 0.1f)
                                )
                            )
                            NavigationBarItem(
                                selected = currentDestination?.route == "live_metrics",
                                onClick = { navController.navigate("live_metrics") },
                                icon = { Icon(Icons.Default.ShowChart, contentDescription = null) },
                                label = { Text("Live") },
                                colors = NavigationBarItemDefaults.colors(
                                    selectedIconColor = Primary,
                                    unselectedIconColor = TextMuted,
                                    indicatorColor = Primary.copy(alpha = 0.1f)
                                )
                            )
                            NavigationBarItem(
                                selected = currentDestination?.route == "settings",
                                onClick = { navController.navigate("settings") },
                                icon = { Icon(Icons.Default.Settings, contentDescription = null) },
                                label = { Text("Set") },
                                colors = NavigationBarItemDefaults.colors(
                                    selectedIconColor = Primary,
                                    unselectedIconColor = TextMuted,
                                    indicatorColor = Primary.copy(alpha = 0.1f)
                                )
                            )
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
                                onNavigateToMaintenance = { navController.navigate("maintenance") }
                            )
                        }
                        composable("ecu_list") {
                            EcuListScreen()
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
                    }
                }
            }
        }
    }
}
