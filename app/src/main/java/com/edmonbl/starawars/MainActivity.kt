package com.edmonbl.starawars

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.edmonbl.starawars.screens.FavoritesScreen
import com.edmonbl.starawars.screens.PokemonDetailsScreen
import com.edmonbl.starawars.screens.PokemonListScreen
import com.edmonbl.starawars.screens.SearchScreen
import com.edmonbl.starawars.ui.theme.StarawarsTheme
import com.edmonbl.starawars.viewmodels.PokemonViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            StarawarsTheme {
                StarWarsApp()
            }
        }
    }
}

@Composable
fun StarWarsApp() {
    val navController = rememberNavController()
    val viewModel: PokemonViewModel = viewModel()

    NavHost(
        navController = navController,
        startDestination = "list"
    ) {
        composable("list") {
            PokemonListScreen(
                viewModel = viewModel,
                onPersonClick = { personId ->
                    navController.navigate("details/$personId")
                },
                onSearchClick = {
                    navController.navigate("search")
                },
                onFavoritesClick = {
                    navController.navigate("favorites")
                }
            )
        }

        composable(
            route = "details/{personId}",
            arguments = listOf(navArgument("personId") { type = NavType.IntType })
        ) { backStackEntry ->
            val personId = backStackEntry.arguments?.getInt("personId") ?: 0
            PokemonDetailsScreen(
                personId = personId,
                onBackClick = { navController.navigateUp() }
            )
        }

        composable("search") {
            SearchScreen(
                onBackClick = { navController.navigateUp() },
                onPersonClick = { personId ->
                    navController.navigate("details/$personId")
                }
            )
        }

        composable("favorites") {
            FavoritesScreen(
                onBackClick = { navController.navigateUp() },
                onPersonClick = { personId ->
                    navController.navigate("details/$personId")
                }
            )
        }
    }
}