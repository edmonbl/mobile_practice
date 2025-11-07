package com.edmonbl.exu2

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.edmonbl.exu2.screens.DashboardScreen
import com.edmonbl.exu2.screens.ThemeScreen
import com.edmonbl.exu2.screens.UserScreen
import com.edmonbl.exu2.ui.theme.ExU2Theme
import com.edmonbl.exu2.viewmodels.ThemeViewModel

class MainActivity : ComponentActivity() {

    private val themeViewModel: ThemeViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            val isDarkTheme by themeViewModel.isDarkTheme.collectAsState()
            ExU2Theme(darkTheme = isDarkTheme) {
                AppNavigation(themeViewModel)
            }
        }
    }
}

@Composable
fun AppNavigation(themeViewModel: ThemeViewModel) {
    val navController = rememberNavController()
    NavHost(navController = navController, startDestination = "dashboard") {
        composable("dashboard") { DashboardScreen(navController) }
        composable("theme") { ThemeScreen(themeViewModel) }
        composable("user") { UserScreen() }
    }
}
