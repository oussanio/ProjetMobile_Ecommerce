package com.example.e_commerce

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.example.e_commerce.navigation.NavigationStack
import androidx.compose.material3.MaterialTheme
import androidx.navigation.compose.rememberNavController
import com.example.e_commerce.navigation.AppNavGraph

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme { // Utilisez le thème de votre application ici
                NavigationStack() // Lance le NavHost
            }
        }
    }
}
/*class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            val navController = rememberNavController()

            AppNavGraph(navController)
        }
    }
}*/
