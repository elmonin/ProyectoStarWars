package com.juan.starwarsuniverseexplorer

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.juan.starwarsuniverseexplorer.ui.screens.*
import com.juan.starwarsuniverseexplorer.ui.viewmodel.FilmsViewModel
import com.juan.starwarsuniverseexplorer.ui.viewmodel.PeopleViewModel
import com.juan.starwarsuniverseexplorer.ui.viewmodel.PlanetsViewModel
import com.juan.starwarsuniverseexplorer.ui.viewmodel.StarshipsViewModel

class                 MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    val navController = rememberNavController()

                    val peopleViewModel: PeopleViewModel = viewModel()
                    val filmsViewModel: FilmsViewModel = viewModel()
                    val planetsViewModel: PlanetsViewModel = viewModel()
                    val starshipsViewModel: StarshipsViewModel = viewModel()

                    NavHost(navController = navController, startDestination = "home") {

                        composable("home") { HomeScreen(navController) }

                        composable("people_list") { PeopleListScreen(navController, peopleViewModel) }
                        composable("people_detail/{personId}") { backStackEntry ->
                            val id = backStackEntry.arguments?.getString("personId") ?: "1"
                            PeopleDetailScreen(id, navController, peopleViewModel)
                        }

                        composable("films_list") { FilmsListScreen(navController, filmsViewModel) }
                        composable("film_detail/{filmId}") { backStackEntry ->
                            val id = backStackEntry.arguments?.getString("filmId") ?: "1"
                            FilmDetailScreen(id, navController, filmsViewModel)
                        }

                        composable("planets_list") { PlanetsListScreen(navController, planetsViewModel) }
                        composable("planet_detail/{planetId}") { backStackEntry ->
                            val id = backStackEntry.arguments?.getString("planetId") ?: "1"
                            PlanetDetailScreen(id, navController, planetsViewModel)
                        }
                        composable("starships_list") { StarshipsListScreen(navController, starshipsViewModel) }
                        composable("starship_detail/{id}") { backStackEntry ->
                            val id = backStackEntry.arguments?.getString("id") ?: "2" // El ID 1 no existe en naves SWAPI, usa 2 o 9
                            StarshipDetailScreen(id, navController, starshipsViewModel)
                        }
                    }
                }
            }
        }
    }
}