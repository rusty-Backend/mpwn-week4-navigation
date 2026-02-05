package com.example.week4_navigation.view

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController

@Composable
fun SettingsScreen(
    navController: NavController,
    isDarkTheme: Boolean,
    onToggleTheme: (Boolean) -> Unit
) {
    Column(modifier = Modifier.padding(16.dp)) {

        OutlinedButton(
            onClick = { navController.popBackStack() }
        ) {
            Text("⬅ Back")
        }

        Spacer(modifier = Modifier.height(24.dp))

        Text("Settings", style = MaterialTheme.typography.headlineMedium)

        Spacer(modifier = Modifier.height(24.dp))

        Row(
            horizontalArrangement = Arrangement.SpaceBetween,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Dark mode")

            Switch(
                checked = isDarkTheme,
                onCheckedChange = onToggleTheme
            )
        }
    }
}
