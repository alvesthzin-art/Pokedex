package com.example.pokekotlin

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.pokekotlin.ui.screen.DetailScreen
import com.example.pokekotlin.ui.screen.HomeScreen
import com.example.pokekotlin.ui.theme.PokeKotlinTheme
import com.example.pokekotlin.ui.viewmodel.PokedexViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            PokeKotlinTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    PokedexApp()
                }
            }
        }
    }
}

@Composable
fun PokedexApp() {
    val navController = rememberNavController()
    val viewModel: PokedexViewModel = viewModel()

    NavHost(navController = navController, startDestination = "home") {
        composable("home") {
            HomeScreen(
                pokemonList = viewModel.filteredPokemonList,
                searchQuery = viewModel.searchQuery,
                onSearchQueryChanged = { viewModel.updateSearchQuery(it) },
                isLoading = viewModel.isLoading,
                onPokemonClick = { pokemon ->
                    viewModel.loadPokemonDetail(pokemon.id.toString())
                    navController.navigate("detail/${pokemon.id}")
                }
            )
        }
        composable(
            route = "detail/{pokemonId}",
            arguments = listOf(navArgument("pokemonId") { type = NavType.StringType })
        ) { backStackEntry ->
            val pokemonId = backStackEntry.arguments?.getString("pokemonId") ?: "1"

            if (viewModel.selectedPokemon?.id.toString() != pokemonId && !viewModel.isLoadingDetail) {
                viewModel.loadPokemonDetail(pokemonId)
            }

            DetailScreen(
                pokemon = viewModel.selectedPokemon,
                species = viewModel.selectedPokemonSpecies,
                evolutionChain = viewModel.evolutionChain,
                isLoading = viewModel.isLoadingDetail,
                onBackClick = { navController.popBackStack() },
                onEvolutionClick = { evoPokemon ->
                    viewModel.loadPokemonDetail(evoPokemon.id.toString())
                    navController.navigate("detail/${evoPokemon.id}")
                }
            )
        }
    }
}
