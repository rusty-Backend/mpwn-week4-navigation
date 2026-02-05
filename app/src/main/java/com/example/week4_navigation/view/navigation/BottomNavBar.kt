package com.example.week4_navigation.view.navigation

import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.navigation.NavController

@Composable
fun BottomNavBar(navController: NavController) {

    NavigationBar {

        NavigationBarItem(
            selected = false,
            onClick = { navController.navigate(ROUTE_HOME) },
            icon = { Text("📋") },
            label = { Text("Tasks") }
        )

        NavigationBarItem(
            selected = false,
            onClick = { navController.navigate(ROUTE_CALENDAR) },
            icon = { Text("📅") },
            label = { Text("Calendar") }
        )

        NavigationBarItem(
            selected = false,
            onClick = { navController.navigate(ROUTE_SETTINGS) },
            icon = { Text("⚙️") },
            label = { Text("Settings") }
        )
    }
}
