package com.example.e_commerce.screens



import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.e_commerce.R
import com.example.e_commerce.navigation.Screen

@Composable
fun CartScreen(navController: NavController) {

    // Fake cart items (replace with ViewModel later)
    val cartItems = listOf(
        CartItem("Indian Sitar", "Sitar", 250, R.drawable.sitar),
        CartItem("Tabla Set", "Tabla", 180, R.drawable.tabla),
        CartItem("Tanpura", "Tanpura", 300, R.drawable.tanpura)
    )

    val subtotal = cartItems.sumOf { it.price }

    Scaffold(
        bottomBar = {
            BottomBar(navController, currentRoute = "cart")
        }
    ) { paddingValues ->

        Column(
            modifier = Modifier
                .padding(paddingValues)
                .fillMaxSize()
                .padding(horizontal = 16.dp)
        ) {

            // 🔙 BACK + TITLE
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 12.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(onClick = { navController.popBackStack() }) {
                    Icon(Icons.Default.ArrowBack, contentDescription = "back")
                }

                Text(
                    text = "Cart",
                    modifier = Modifier.weight(1f),
                    textAlign = androidx.compose.ui.text.style.TextAlign.Center,
                    style = MaterialTheme.typography.titleMedium.copy(
                        fontFamily = FontFamily.Serif,
                        fontSize = 20.sp
                    )
                )

                Spacer(modifier = Modifier.width(48.dp))
            }

            Spacer(Modifier.height(12.dp))

            // 🔥 CART LIST
            LazyColumn(verticalArrangement = Arrangement.spacedBy(20.dp)) {
                items(cartItems) { item ->
                    CartItemRow(item)
                }
            }

            Spacer(Modifier.height(20.dp))

            // SUMMARY TITLE
            Text(
                text = "Summary",
                fontFamily = FontFamily.Serif,
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold
            )

            Spacer(Modifier.height(12.dp))

            SummaryRow("Subtotal", "$$subtotal")
            SummaryRow("Shipping", "Free")
            SummaryRow("Total", "$$subtotal")

            Spacer(Modifier.height(25.dp))

            // CHECKOUT BUTTON
            Button(
                onClick = {
                    navController.navigate(Screen.Checkout.route)
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(52.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFE48C25)),
                shape = RoundedCornerShape(12.dp)
            ) {
                Text(
                    text = "Checkout",
                    fontFamily = FontFamily.Serif,
                    fontSize = 18.sp,
                    color = Color.White
                )
            }
        }
    }
}

@Composable
fun CartItemRow(item: CartItem) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically
    ) {

        Image(
            painter = painterResource(id = item.imageRes),
            contentDescription = item.title,
            modifier = Modifier
                .size(65.dp)
                .clip(RoundedCornerShape(12.dp)),
            contentScale = ContentScale.Crop
        )

        Spacer(Modifier.width(12.dp))

        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = item.title,
                fontFamily = FontFamily.Serif,
                fontSize = 16.sp
            )
            Text(
                text = item.category,
                fontFamily = FontFamily.Serif,
                fontSize = 13.sp,
                color = Color.Gray
            )
        }

        Text(
            text = "$${item.price}",
            fontFamily = FontFamily.Serif,
            fontSize = 16.sp
        )
    }
}

@Composable
fun SummaryRow(label: String, value: String) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(
            text = label,
            fontFamily = FontFamily.Serif,
            fontSize = 16.sp,
            color = Color.Gray
        )
        Text(
            text = value,
            fontFamily = FontFamily.Serif,
            fontSize = 16.sp
        )
    }
}

data class CartItem(
    val title: String,
    val category: String,
    val price: Int,
    val imageRes: Int
)
