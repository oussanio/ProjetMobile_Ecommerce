package com.example.e_commerce.navigation

sealed class Screen(val route: String) {
    // Ecrans d'authentification
    object Welcome : Screen("welcome_screen")
    object Login : Screen("login_screen")
    object Signup : Screen("signup_screen")

    // Ecrans principaux (après connexion)
    object ProductList : Screen("product_list_screen")
    object ProductDetail : Screen("product_detail_screen/{productId}") // Route avec argument
    object Cart : Screen("cart_screen")
    object CheckoutConfirmation : Screen("confirmation_screen")
    object Checkout : Screen("checkout_screen")
    object HomeScreen : Screen("home_screen")
    object OrderSuccess : Screen("ordersuccessifle_screen")
}
/*sealed class Screen(val route: String) {
    object Welcome : Screen("welcome")
    object Login : Screen("login")
    object Signup : Screen("signup")

    object HomeScreen : Screen("home")
    object Profile : Screen("profile")

    object ProductList : Screen("product_list")
    object ProductDetail : Screen("product_detail/{productId}") {
        fun passId(id: String) = "product_detail/$id"
    }

    object Cart : Screen("cart")
    object Checkout : Screen("checkout")
    object OrderSuccess : Screen("order_success")
}*/

