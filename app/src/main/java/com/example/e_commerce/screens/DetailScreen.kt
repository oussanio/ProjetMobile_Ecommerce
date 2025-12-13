package com.example.e_commerce.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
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
fun ProductDetailScreen(
    navController: NavController,
    viewModel: AppViewModel,
    productId: Int
) {
    val product = viewModel.getProductById(productId)

    if (product == null) {
        Text("Product not found")
        return
    }

    Scaffold(
        bottomBar = {
            BottomBar(navController, currentRoute = Screen.ProductList.route)
        }
    ) { padding ->

        Column(
            modifier = Modifier
                .padding(padding)
                .verticalScroll(rememberScrollState())
                .padding(16.dp)
        ) {


        IconButton(onClick = { navController.popBackStack() }) {
                Icon(Icons.Default.ArrowBack, contentDescription = "back")
            }

            AsyncImage(
                model = product.image,
                contentDescription = product.title,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(250.dp)
                    .clip(RoundedCornerShape(16.dp))
            )

            Spacer(Modifier.height(16.dp))

            Text(
                product.title,
                fontFamily = FontFamily.Serif,
                fontSize = 20.sp
            )

            Spacer(Modifier.height(8.dp))

            Text(product.description)

            Spacer(Modifier.height(8.dp))

            Text(
                "${product.price} $",
                fontSize = 18.sp
            )

            Spacer(Modifier.height(24.dp))

            Button(
                onClick = { viewModel.addToCart(product) },
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(12.dp)
            ) {
                Text("Add to Cart")
            }
        }
    }
}




/*
@Composable
fun ProductDetailScreen(
    navController: NavController,
    productId: String,
    viewModel: AppViewModel
) {
    val product = viewModel.getProductById(productId.toInt())

    if (product == null) {
        Text("Product not found")
        return
    }

    Scaffold(
        bottomBar = {
            BottomBar(navController, currentRoute = Screen.ProductList.route)
        }
    ) { padding ->

        Column(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
                .padding(16.dp)
        ) {

            IconButton(onClick = { navController.popBackStack() }) {
                Icon(Icons.Default.ArrowBack, contentDescription = "back")
            }

            AsyncImage(
                model = product.image,
                contentDescription = product.title,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(260.dp)
            )

            Spacer(Modifier.height(16.dp))

            Text(product.title, fontSize = 20.sp, fontFamily = FontFamily.Serif)
            Text(product.description, fontSize = 14.sp)

            Spacer(Modifier.height(12.dp))

            Text(
                "${product.price} $",
                fontSize = 18.sp,
                fontFamily = FontFamily.Serif
            )

            Spacer(Modifier.height(20.dp))

            Button(
                onClick = {
                    viewModel.addToCart(product)
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(50.dp),
                shape = RoundedCornerShape(12.dp)
            ) {
                Text("Add to Cart", fontSize = 16.sp)
            }
        }
    }
}*/


