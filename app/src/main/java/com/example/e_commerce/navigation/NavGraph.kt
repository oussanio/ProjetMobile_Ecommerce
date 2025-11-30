package com.example.e_commerce.navigation



import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.e_commerce.screens.*

@Composable
fun AppNavGraph(navController: NavHostController) {

    NavHost(
        navController = navController,
        startDestination = "home"
    ) {

        composable("home") {
            HomeScreen(navController)
        }

        composable("products") {
            ProductListScreen(navController)
        }

        composable("cart") {
            CartScreen(navController)
        }

        composable("profile") {
            ProfileScreen(navController)
        }
    }
}


