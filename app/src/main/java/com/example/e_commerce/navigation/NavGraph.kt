package com.example.e_commerce.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.e_commerce.screens.*
import com.example.e_commerce.viewmodel.AppViewModel

@Composable
fun NavGraph(
    viewModel: AppViewModel,
    startDestination: String = Screen.Welcome.route
) {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = startDestination) {

        composable(Screen.Welcome.route) {
            WelcomeScreen(navController)
        }

        composable(Screen.Login.route) {
            LoginScreen(navController, viewModel)
        }

        composable(Screen.Signup.route) {
            SignupScreen(navController, viewModel)
        }

        composable(Screen.Home.route) {
            HomeScreen(navController, viewModel)
        }

        composable(Screen.ProductList.route) {
            ProductListScreen(navController, viewModel)
        }

        /*composable(
            route = Screen.ProductDetail.route,
            arguments = listOf(navArgument("productId") { type = NavType.StringType })
        ) { backStackEntry ->
            val productId = backStackEntry.arguments?.getString("productId") ?: ""
          //  ProductDetailScreen(navController, viewModel, productId)
            ProductDetailScreen(
                navController = navController,
                productId = productId,
                viewModel = viewModel
            )

        }*/

        composable(
            route = Screen.ProductDetail.route,
            arguments = listOf(navArgument("productId") { type = NavType.IntType })
        ) { backStackEntry ->
            val productId = backStackEntry.arguments!!.getInt("productId")
            ProductDetailScreen(
                navController = navController,
                viewModel = viewModel,
                productId = productId
            )
        }


        composable(Screen.Cart.route) {
            CartScreen(navController, viewModel)
        }
        composable(Screen.Checkout.route) {
            CheckoutScreen(navController, viewModel)
        }
        composable(Screen.OrderSuccess.route) {
            OrderSuccessfulScreen(navController)
        }

        composable(Screen.Profile.route) {
            ProfileScreen(navController, viewModel)
        }
    }
}




/*package com.example.e_commerce.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import androidx.navigation.NavType
import com.example.e_commerce.screens.*
import com.example.e_commerce.viewmodel.AppViewModel

@Composable
fun AppNavGraph(
    navController: NavHostController, viewModel: AppViewModel
) {

    NavHost(
        navController = navController,
        startDestination = "welcome"
    ) {

        // ---------------------------
        // AUTHENTIFICATION
        // ---------------------------
        composable("welcome") {
            WelcomeScreen(navController)
        }

        composable("login") {
            LoginScreen(navController, viewModel)
        }

        composable("signup") {
            SignupScreen(navController)
        }

        // ---------------------------
        // HOME
        // ---------------------------
        composable("home") {
            HomeScreen(navController)
        }

        // ---------------------------
        // PRODUCT LIST
        // ---------------------------
        composable("products") {
            ProductListScreen(navController, viewModel)
        }

        // ---------------------------
        // PRODUCT DETAIL + argument
        // ---------------------------
        composable(
            route = "product_detail_screen/{productId}",
            arguments = listOf(
                navArgument("productId") { type = NavType.StringType }
            )
        ) { backStack ->

            val productId = backStack.arguments?.getString("productId") ?: ""

            ProductDetailScreen(
                navController = navController,
                productId = productId,
                viewModel = viewModel
            )
        }

        // ---------------------------
        // CART
        // ---------------------------
        composable("cart_screen") {
            CartScreen(navController, viewModel)
        }

        // ---------------------------
        // PROFILE
        // ---------------------------
        composable("profile") {
            ProfileScreen(navController)
        }
    }
}*/
