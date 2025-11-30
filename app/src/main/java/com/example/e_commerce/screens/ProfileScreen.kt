package com.example.e_commerce.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.e_commerce.navigation.Screen

@Composable
fun ProfileScreen(navController: NavController) {

    Scaffold(
        bottomBar = { BottomBar(navController, currentRoute = "profile") }
    ) { paddingValues ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            Box(
                modifier = Modifier
                    .size(120.dp)
                    .clip(RoundedCornerShape(60.dp))
                    .background(Color(0xFFE68A1E)),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "I",
                    fontSize = 40.sp,
                    color = Color.White
                )
            }

            Spacer(modifier = Modifier.height(20.dp))

            Text(text = "inoubi", fontSize = 22.sp)
            Spacer(modifier = Modifier.height(8.dp))

            Text(text = "Email: oussama@example.com", fontSize = 15.sp, color = Color.Gray)

            Spacer(modifier = Modifier.height(40.dp))

            Button(
                onClick = { navController.navigate(Screen.Login.route) },
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(50.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFFE68A1E)
                )
            ) {
                Text("Log Out", fontSize = 16.sp)
            }
        }
    }
}

/*
@Composable
fun Column(
    modifier: ERROR,
    horizontalAlignment: Alignment.Horizontal,
    content: @Composable () -> Button
) {
    TODO("Not yet implemented")
}*/

