package com.example.e_commerce.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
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
import com.example.e_commerce.navigation.Screen

@Composable
fun ProductDetailScreen(
    navController: NavController,
    productId: String
) {
    // Temporary product lookup — replace with ViewModel later
    val products = listOf(
        Product("Handcrafted Oud", "A traditional Middle Eastern string instrument meticulously handcrafted...", "$499", R.drawable.oud),
        Product("Tabla", "A pair of hand drums used in classical Hindustani music.", "$199", R.drawable.tabla),
        Product("Tanpura", "A long-necked instrument used to provide a constant drone.", "$399", R.drawable.tanpura)
    )

    val product = products.firstOrNull { it.name == productId }

    // If product not found
    if (product == null) {
        Text("Product not found")
        return
    }

    Scaffold(
        bottomBar = {
            BottomBar(navController, currentRoute = "products")
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .padding(paddingValues)
                .fillMaxSize()
        ) {

            // BACK BUTTON
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(onClick = { navController.popBackStack() }) {
                    Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                }

                Text(
                    text = product.name,
                    modifier = Modifier.weight(1f),
                    textAlign = TextAlign.Center,
                    style = MaterialTheme.typography.titleMedium.copy(fontFamily = FontFamily.Serif)
                )

                Spacer(Modifier.width(48.dp))
            }

            // PRODUCT IMAGE
            Image(
                painter = painterResource(id = product.imageRes),
                contentDescription = product.name,
                modifier = Modifier
                    .padding(16.dp)
                    .fillMaxWidth()
                    .height(250.dp)
                    .clip(RoundedCornerShape(16.dp)),
                contentScale = ContentScale.Crop
            )

            // DESCRIPTION
            Text(
                text = product.description,
                modifier = Modifier.padding(horizontal = 16.dp),
                style = MaterialTheme.typography.bodyMedium.copy(fontFamily = FontFamily.Serif)
            )

            Spacer(Modifier.height(16.dp))

            // PRICE
            Box(
                modifier = Modifier
                    .padding(horizontal = 16.dp)
                    .background(Color(0xFFF1F1F1), RoundedCornerShape(8.dp))
                    .padding(12.dp)
            ) {
                Text(product.price, fontSize = 18.sp, fontFamily = FontFamily.Serif)
            }

            Spacer(Modifier.height(20.dp))

            // ADD TO CART BUTTON
            Button(
                onClick = {},
                modifier = Modifier
                    .padding(horizontal = 16.dp)
                    .fillMaxWidth()
                    .height(50.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFE48C25)),
                shape = RoundedCornerShape(12.dp)
            ) {
                Text("Add to Cart", fontFamily = FontFamily.Serif, fontSize = 18.sp)
            }
        }
    }
}
