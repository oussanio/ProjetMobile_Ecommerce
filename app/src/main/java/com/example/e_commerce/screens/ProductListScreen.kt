package com.example.e_commerce.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.outlined.List
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.outlined.List
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material.icons.outlined.ShoppingCart
import androidx.compose.material3.*
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.FilterChip
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.e_commerce.R

@Composable
fun ProductListScreen(navController: NavController) {

    Scaffold(
        bottomBar = {
            BottomBar(navController, currentRoute = "products")
        }
    ) { paddingValues ->
        Column(Modifier.padding(paddingValues)) {
            ProductListScreenContent(navController = navController)   // ✅ PASS navController
        }
    }
}



@Composable
fun ProductListScreenContent(navController: NavController, modifier: Modifier = Modifier) {

    val categories = listOf("All", "String", "Drums", "Wind instruments")
    var selectedCategory by remember { mutableStateOf("All") }

    val products = listOf(
        Product(
            name = "Handcrafted Oud",
            description = "A traditional Middle Eastern string instrument...",
            price = "$499",
            imageRes = R.drawable.oud
        ),
        Product(
            name = "Tabla",
            description = "A pair of hand drums used in Hindustani classical music.",
            price = "$199",
            imageRes = R.drawable.tabla
        ),
        Product(
            name = "Tanpura",
            description = "A long-necked plucked string instrument used to provide a drone.",
            price = "$399",
            imageRes = R.drawable.tanpura
        )
    )

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp)
    ) {

        // TOP BAR WITH BACK ARROW + TITLE
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 12.dp)
        ) {
            IconButton(onClick = { navController.popBackStack() }) {
                Icon(
                    imageVector = Icons.Default.ArrowBack,
                    contentDescription = "Back",
                    tint = Color.Black
                )
            }

            Text(
                text = "Instruments",
                style = MaterialTheme.typography.headlineSmall.copy(
                    fontFamily = FontFamily.Serif
                ),
                modifier = Modifier.weight(1f),
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.width(48.dp)) // balances the arrow
        }

        Spacer(modifier = Modifier.height(16.dp))

        // SEARCH BAR
        OutlinedTextField(
            value = "",
            onValueChange = {},
            placeholder = { Text("Search") },
            modifier = Modifier
                .fillMaxWidth(),
            shape = RoundedCornerShape(14.dp)
        )

        Spacer(modifier = Modifier.height(16.dp))

        // CATEGORY CHIPS WITH SMALLER TEXT
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            categories.forEach { category ->
                FilterChip(
                    selected = selectedCategory == category,
                    onClick = { selectedCategory = category },
                    label = {
                        Text(
                            text = category,
                            fontSize = 12.sp,
                            fontFamily = FontFamily.Serif,
                            maxLines = 1
                        )
                    },
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier.height(32.dp)
                )
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        Text(
            text = "Trending",
            style = MaterialTheme.typography.titleMedium.copy(
                fontFamily = FontFamily.Serif
            )
        )

        Spacer(modifier = Modifier.height(12.dp))

        // PRODUCT LIST
        LazyColumn(
            verticalArrangement = Arrangement.spacedBy(20.dp),
            modifier = Modifier.fillMaxSize()
        ) {
            items(products) { product ->

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 12.dp)
                        .clickable {
                            navController.navigate("product_detail_screen/${product.name}")
                        }
                ) {

                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = product.name,
                            style = MaterialTheme.typography.titleMedium.copy(
                                fontFamily = FontFamily.Serif
                            )
                        )

                        Text(
                            text = product.description,
                            style = MaterialTheme.typography.bodySmall.copy(
                                fontFamily = FontFamily.Serif
                            ),
                            modifier = Modifier.padding(top = 6.dp)
                        )

                        Spacer(modifier = Modifier.height(8.dp))

                        Box(
                            modifier = Modifier
                                .background(
                                    color = Color(0xFFF1F1F1),
                                    shape = RoundedCornerShape(8.dp)
                                )
                                .padding(horizontal = 12.dp, vertical = 6.dp)
                        ) {
                            Text(
                                text = product.price,
                                style = MaterialTheme.typography.bodyMedium.copy(
                                    fontFamily = FontFamily.Serif
                                )
                            )
                        }
                    }

                    Spacer(modifier = Modifier.width(12.dp))

                    Image(
                        painter = painterResource(id = product.imageRes),
                        contentDescription = product.name,
                        modifier = Modifier
                            .height(120.dp)
                            .width(120.dp)
                            .clip(RoundedCornerShape(16.dp)),
                        contentScale = ContentScale.Crop
                    )
                }
            }
        }
    }
}


@Composable
fun BottomBar(navController: NavController, currentRoute: String) {

    NavigationBar(
        containerColor = Color.White,
        tonalElevation = 0.dp
    ) {

        NavigationBarItem(
            selected = currentRoute == "home",
            onClick = { navController.navigate("home") },
            icon = { Icon(Icons.Filled.Home, contentDescription = "Home") },
            label = { Text("Home") }
        )

        NavigationBarItem(
            selected = currentRoute == "products",
            onClick = { navController.navigate("products") },
            icon = { Icon(Icons.Outlined.List, contentDescription = "Products") },
            label = { Text("Products") }
        )

        NavigationBarItem(
            selected = currentRoute == "cart",
            onClick = { navController.navigate("cart_screen") },
            //onClick = { navController.navigate("cart") },
            icon = { Icon(Icons.Outlined.ShoppingCart, contentDescription = "Cart") },
            label = { Text("Cart") }
        )

        NavigationBarItem(
            selected = currentRoute == "profile",
            onClick = { navController.navigate("profile") },
            icon = { Icon(Icons.Outlined.Person, contentDescription = "Profile") },
            label = { Text("Profile") }
        )
    }
}


data class Product(
    val name: String,
    val description: String,
    val price: String,
    val imageRes: Int
)
