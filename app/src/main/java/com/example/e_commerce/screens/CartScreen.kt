package com.example.e_commerce.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import coil.compose.AsyncImage
import com.example.e_commerce.components.BottomBar
import com.example.e_commerce.navigation.Screen
import com.example.e_commerce.viewmodel.AppViewModel


@Composable
fun CartScreen(
    navController: NavController,
    viewModel: AppViewModel
) {
    val cartItems by viewModel.cartItems.collectAsState(initial = emptyList())
    val total = cartItems.sumOf { it.price * it.quantity }

    Scaffold(
        bottomBar = {
            BottomBar(navController, currentRoute = Screen.Cart.route)
        }
    ) { padding ->

        Column(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
                .padding(16.dp)
        ) {

            // 🔙 Header
            Row(verticalAlignment = Alignment.CenterVertically) {
                IconButton(onClick = { navController.popBackStack() }) {
                    Icon(Icons.Default.ArrowBack, contentDescription = "back")
                }
                Text(
                    text = "Cart",
                    fontSize = 20.sp,
                    fontFamily = FontFamily.Serif
                )
            }

            Spacer(Modifier.height(16.dp))

            // 🛒 Cart items (THIS IS THE FIX)
            LazyColumn(
                modifier = Modifier.weight(1f), // 🔑 VERY IMPORTANT
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(cartItems) { item ->
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically
                    ) {

                        AsyncImage(
                            model = item.imageUrl,
                            contentDescription = item.productName,
                            modifier = Modifier
                                .size(70.dp)
                                .clip(RoundedCornerShape(10.dp))
                        )

                        Spacer(Modifier.width(12.dp))

                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                item.productName,
                                fontFamily = FontFamily.Serif,
                                maxLines = 2
                            )
                            Text("Qty: ${item.quantity}", fontSize = 12.sp)
                        }

                        Text("${item.price} $", fontSize = 16.sp)
                    }
                }
            }

            Spacer(Modifier.height(12.dp))

            // 💰 Total
            Text(
                text = "Total: $total $",
                fontSize = 18.sp,
                fontFamily = FontFamily.Serif
            )

            Spacer(Modifier.height(12.dp))

            // ✅ CHECKOUT BUTTON (NOW VISIBLE)
            Button(
                onClick = {
                    navController.navigate(Screen.Checkout.route)
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(55.dp),
                shape = RoundedCornerShape(14.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = MaterialTheme.colorScheme.primary
                )
            ) {
                Text(
                    text = "Proceed to Checkout",
                    fontSize = 16.sp,
                    fontFamily = FontFamily.Serif
                )
            }
        }
    }
}








/*@Composable
fun CartScreen(
    navController: NavController,
    viewModel: AppViewModel
) {
    val cartItems by viewModel.cartItems.collectAsState(initial = emptyList())

    val total = cartItems.sumOf { it.price * it.quantity }

    Scaffold(
        bottomBar = {
            BottomBar(navController, currentRoute = Screen.Cart.route)
        }
    ) { padding ->

        Column(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
                .padding(16.dp)
        ) {

            Row(verticalAlignment = Alignment.CenterVertically) {
                IconButton(onClick = { navController.popBackStack() }) {
                    Icon(Icons.Default.ArrowBack, contentDescription = "back")
                }
                Text(
                    "Cart",
                    fontSize = 20.sp,
                    fontFamily = FontFamily.Serif
                )
            }

            Spacer(Modifier.height(16.dp))

            LazyColumn(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                items(cartItems) { item ->
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 8.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {

                        Column(
                            modifier = Modifier.weight(1f)
                        ) {
                            Text(
                                text = item.productName,
                                fontFamily = FontFamily.Serif,
                                maxLines = 2
                            )

                            Text(
                                text = "Qty: ${item.quantity}",
                                fontSize = 12.sp
                            )
                        }

                        Text(
                            text = "${item.price} $",
                            fontSize = 16.sp
                        )
                    }
                }
            }


            Spacer(Modifier.height(20.dp))

            Text(
                "Total: $total $",
                fontSize = 18.sp,
                fontFamily = FontFamily.Serif
            )
        }
    }
}*/



