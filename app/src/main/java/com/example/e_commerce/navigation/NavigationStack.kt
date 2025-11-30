package com.example.e_commerce.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.e_commerce.screens.*





/*
@Composable
fun NavigationStack() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Screen.Welcome.route
    ) {

        // -------------------- AUTH --------------------
        composable(Screen.Welcome.route) {
            WelcomeScreen(navController)
        }

        composable(Screen.Login.route) {
            LoginScreen(navController)
        }

        composable(Screen.Signup.route) {
            SignupScreen(navController)
        }

        // -------------------- MAIN SCREENS --------------------
        composable(Screen.HomeScreen.route) {
            HomeScreen(navController)
        }

        composable(Screen.Profile.route) {
            ProfileScreen(navController)
        }

        composable(Screen.ProductList.route) {
            ProductListScreen(navController)
        }

        // -------------------- PRODUCT DETAIL --------------------
        composable(
            route = Screen.ProductDetail.route,
            arguments = listOf(navArgument("productId") { type = NavType.StringType })
        ) { entry ->
            val productId = entry.arguments?.getString("productId") ?: ""
            ProductDetailScreen(navController, productId)
        }

        // -------------------- CART --------------------
        composable(Screen.Cart.route) {
            CartScreen(navController)
        }

        // -------------------- CHECKOUT --------------------
        composable(Screen.Checkout.route) {
            CheckoutScreen(navController)
        }

        composable(Screen.OrderSuccess.route) {
            OrderSuccessfulScreen(navController)
        }
    }
}*/



@Composable
fun NavigationStack() {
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

        composable(route=Screen.Login.route) {
            LoginScreen(navController)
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
        composable(route=Screen.ProductList.route) {
            ProductListScreen(navController)
        }
        composable("products") {
            ProductListScreen(navController)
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
        composable(route=Screen.Cart.route) {
            CartScreen(navController)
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
}










