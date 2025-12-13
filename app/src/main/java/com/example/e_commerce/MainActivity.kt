package com.example.e_commerce

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.room.Room
import com.example.e_commerce.data.local.AppDatabase
import com.example.e_commerce.data.remote.RetrofitInstance
import com.example.e_commerce.data.repository.AppRepository
import com.example.e_commerce.navigation.NavGraph
import com.example.e_commerce.ui.theme.E_commerceTheme
import com.example.e_commerce.viewmodel.AppViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val database = Room.databaseBuilder(
            applicationContext,
            AppDatabase::class.java,
            "e_commerce_db"
        ).build()

        val repository = AppRepository(
            cartDao = database.cartDao(),
            userDao = database.userDao(),
            api = RetrofitInstance.api
        )

        val viewModel = AppViewModel(repository)

        setContent {
            E_commerceTheme {
                Surface(color = MaterialTheme.colorScheme.background) {
                    NavGraph(viewModel = viewModel)
                }
            }
        }
    }
}
















/*package com.example.e_commerce

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.example.e_commerce.navigation.NavigationStack
import androidx.compose.material3.MaterialTheme
import androidx.navigation.compose.rememberNavController
import androidx.room.Room
import com.example.e_commerce.data.local.AppDatabase
import com.example.e_commerce.data.repository.AppRepository
import com.example.e_commerce.navigation.AppNavGraph
import com.example.e_commerce.viewmodel.AppViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // 1. Create Room database
        val db = Room.databaseBuilder(
            applicationContext,
            AppDatabase::class.java,
            "ecommerce_db"
        ).build()

        // 2. Create repository
        val repository = AppRepository(
            userDao = db.userDao(),
            cartDao = db.cartDao(),
            favoriteDao = db.favoriteDao()
        )

        // 3. Create ViewModel manually
        val viewModel = AppViewModel(repository)

        // 4. Launch Navigation graph
        setContent {
            MaterialTheme {
                val navController = rememberNavController()

                // 👉 HERE is the AppNavGraph call
                AppNavGraph(
                    navController = navController,
                    viewModel = viewModel
                )
            }
        }
    }
}*/



