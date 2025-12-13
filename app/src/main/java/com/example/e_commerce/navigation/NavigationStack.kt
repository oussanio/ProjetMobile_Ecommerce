/*package com.example.e_commerce.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.e_commerce.screens.*
import com.example.e_commerce.viewmodel.AppViewModel






@Composable
fun NavigationStack(viewModel: AppViewModel) {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Screen.Welcome.route
    ) {


        // -------------------------
        // AUTH SCREENS
        // -------------------------
        composable(route=Screen.Welcome.route) {
            WelcomeScreen(navController)
        }

        composable(Screen.Login.route) {
            LoginScreen(navController, viewModel)
        }

        composable(route=Screen.Signup.route) {
             SignupScreen(navController)
        }
        composable(route=Screen.Checkout.route) {
            CheckoutScreen(navController)
        }
        composable(route = Screen.OrderSuccess.route) {
            OrderSuccessfulScreen(navController)
        }



        // -------------------------
        // HOME (YOU NEED THIS!)
        // -------------------------
        composable(route= Screen.HomeScreen.route) {
            HomeScreen(navController)     // You will create this screen
        }

        // -------------------------
        // PRODUCTS LIST
        // -------------------------
        composable(Screen.ProductList.route) {
            ProductListScreen(navController, viewModel)
        }
        composable("products") {
            ProductListScreen(navController, viewModel)
        }


        // -------------------------
        // PRODUCT DETAIL (ONLY ONCE)
        // -------------------------
        composable(
            route = Screen.ProductDetail.route,
            arguments = listOf(
                navArgument("productId") { type = NavType.StringType }
            )
        ) { backStackEntry ->
            val productId = backStackEntry.arguments?.getString("productId") ?: ""
            ProductDetailScreen(navController, productId)
        }


        // -------------------------
        // CART
        // -------------------------
        composable(Screen.Cart.route) {
            CartScreen(navController, viewModel)
        }


        // -------------------------
        // CHECKOUT
        // -------------------------

        composable(route = Screen.Checkout.route) {
            CheckoutScreen(navController)
        }
        composable(route = Screen.OrderSuccess.route) {
            OrderSuccessfulScreen(navController)
        }

        composable("home") {
            HomeScreen(navController)     // You will create this screen
        }
        // -------------------------
        // PROFILE (YOU NEED THIS!)
        // -------------------------
        composable("profile") {
            ProfileScreen(navController)     // You will create this screen
        }
    }
}*/










