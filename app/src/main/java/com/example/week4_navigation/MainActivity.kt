package com.example.week4_navigation

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge

import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold

import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.*

import com.example.week4_navigation.view.HomeScreen
import com.example.week4_navigation.view.CalendarScreen
import com.example.week4_navigation.view.SettingsScreen
import com.example.week4_navigation.view.navigation.*
import com.example.week4_navigation.view.theme.Week4navigationTheme
import com.example.week4_navigation.viewmodel.TaskViewModel

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {

            var isDarkTheme by remember { mutableStateOf(false) }

            Week4navigationTheme(darkTheme = isDarkTheme) {

                val navController = rememberNavController()

                val taskViewModel: TaskViewModel = viewModel()

                Scaffold(

                    bottomBar = {
                        BottomNavBar(navController)
                    }

                ) { padding ->

                    NavHost(
                        navController = navController,
                        startDestination = ROUTE_HOME,
                        modifier = Modifier.padding(padding)
                    ) {

                        composable(ROUTE_HOME) {
                            HomeScreen(navController, taskViewModel)
                        }

                        composable(ROUTE_CALENDAR) {
                            CalendarScreen(navController, taskViewModel)
                        }

                        composable(ROUTE_SETTINGS) {
                            SettingsScreen(
                                navController = navController,
                                isDarkTheme = isDarkTheme,
                                onToggleTheme = { isDarkTheme = it }
                            )
                        }
                    }
                }
            }
        }
    }
}
