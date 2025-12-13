/*
package com.example.e_commerce.navigation

sealed class Screen(val route: String) {
    // Authentication screens
    object Welcome : Screen("welcome")
    object Login : Screen("login")
    object Signup : Screen("signup")

    // Main screens
    object Home : Screen("home")
    object ProductList : Screen("products")
    object ProductDetail : Screen("product_detail_screen/{productId}")
    object Cart : Screen("cart_screen")

    object Checkout : Screen("checkout_screen")

    object OrderSuccess : Screen("ordersuccessifle_screen")



    object Profile : Screen("profile")

    // Helper function for ProductDetail
    fun createRoute(productId: String) = "product_detail_screen/$productId"
}*/
package com.example.e_commerce.navigation

sealed class Screen(val route: String) {

    // Authentication screens
    object Welcome : Screen("welcome")
    object Login : Screen("login")
    object Signup : Screen("signup")

    // Main screens
    object Home : Screen("home")
    object ProductList : Screen("products")
    object ProductDetail : Screen("product_detail/{productId}") {
        fun createRoute(productId: String) = "product_detail/$productId"
    }
    /*object ProductDetail : Screen("product_detail_screen/{productId}") {
        fun createRoute(productId: String): String {
            return "product_detail_screen/$productId"
        }
    }*/

    object Cart : Screen("cart_screen")
    object Checkout : Screen("checkout_screen")
    object OrderSuccess : Screen("ordersuccess_screen")
    object Profile : Screen("profile")

    // Helper
    fun detail(productId: String) = "product_detail_screen/$productId"
}































