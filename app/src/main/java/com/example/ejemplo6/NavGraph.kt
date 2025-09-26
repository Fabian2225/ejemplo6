package com.example.ejemplo6


import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.ejemplo6.ui.screens.*


@Composable
fun AppNavHost(authViewModel: AuthViewModel, animeViewModel: AnimeViewModel){
    val navController = rememberNavController()


    NavHost(navController = navController, startDestination = "login"){
        composable("login"){
            LoginScreen(authViewModel, onLoginSuccess = {
                navController.navigate("list"){ popUpTo("login"){ inclusive = true } }
            }, onRegisterClick = { navController.navigate("register") })
        }
        composable("register"){
            RegisterScreen(authViewModel, onRegisterSuccess = {
                navController.navigate("list"){ popUpTo("register"){ inclusive = true } }
            })
        }
        composable("list"){ AnimeListScreen(animeViewModel) }
    }
}