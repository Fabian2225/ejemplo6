package com.example.ejemplo6

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.navigation.NavType
import androidx.navigation.compose.*
import com.example.ejemplo6.models.Anime
import com.example.ejemplo6.ui.screens.AnimeDetailScreen
import com.example.ejemplo6.ui.screens.AnimeListScreen
import com.example.ejemplo6.ui.screens.LoginScreen
import com.example.ejemplo6.ui.screens.RegisterScreen
import com.google.gson.Gson

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MyApp()
        }
    }
}

@Composable
fun MyApp() {
    val navController = rememberNavController()
    val authViewModel = remember { AuthViewModel() }
    val animeViewModel = remember { AnimeViewModel() }

    NavHost(
        navController = navController,
        startDestination = if (authViewModel.isLoggedIn.value) "animeList" else "login"
    ) {
        composable("login") {
            LoginScreen(
                authViewModel = authViewModel,
                onLoginSuccess = { navController.navigate("animeList") },
                onRegisterClick = { navController.navigate("register") }
            )
        }
        composable("register") {
            RegisterScreen(
                authViewModel = authViewModel,
                onRegisterSuccess = { navController.navigate("animeList") },
                onBackClick = { navController.popBackStack() }
            )
        }
        composable("animeList") {
            AnimeListScreen(
                animeViewModel = animeViewModel,
                onAnimeClick = { anime ->
                    val animeJson = Gson().toJson(anime)
                    navController.navigate("animeDetail/$animeJson")
                }
            )
        }
        composable(
            "animeDetail/{anime}",
            arguments = listOf(navArgument("anime") { type = NavType.StringType })
        ) { backStackEntry ->
            val animeJson = backStackEntry.arguments?.getString("anime")
            val anime = Gson().fromJson(animeJson, Anime::class.java)

            AnimeDetailScreen(
                anime = anime,
                on
