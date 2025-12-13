package com.example.e_commerce.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.e_commerce.components.BottomBar
import com.example.e_commerce.navigation.Screen
import com.example.e_commerce.viewmodel.AppViewModel

@Composable
fun ProfileScreen(
    navController: NavController,
    viewModel: AppViewModel
) {
    val user by viewModel.currentUser.collectAsState(initial = null)

    Scaffold(
        bottomBar = {
            BottomBar(navController, currentRoute = Screen.Profile.route)
        }
    ) { paddingValues ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            // ===== AVATAR (OLD UI) =====
            Box(
                modifier = Modifier
                    .size(120.dp)
                    .clip(RoundedCornerShape(60.dp))
                    .background(Color(0xFFE68A1E)),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = user?.fullName
                        ?.firstOrNull()
                        ?.uppercase() ?: "?",
                    fontSize = 40.sp,
                    color = Color.White
                )
            }

            Spacer(modifier = Modifier.height(20.dp))

            // ===== NAME =====
            Text(
                text = user?.fullName ?: "No user",
                fontSize = 22.sp,
                fontFamily = FontFamily.Serif
            )

            Spacer(modifier = Modifier.height(8.dp))

            // ===== EMAIL =====
            Text(
                text = "Email: ${user?.email ?: ""}",
                fontSize = 15.sp,
                color = Color.Gray
            )

            Spacer(modifier = Modifier.height(40.dp))

            // ===== LOGOUT BUTTON =====
            Button(
                onClick = {
                    viewModel.logout {
                        navController.navigate(Screen.Login.route) {
                            popUpTo(0)
                        }
                    }
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(50.dp),
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFFE68A1E)
                )
            ) {
                Text("Log Out", fontSize = 16.sp)
            }
        }
    }
}

/*@Composable
fun ProfileScreen(
    navController: NavController,
    viewModel: AppViewModel
) {
    val user by viewModel.currentUser.collectAsState(initial = null)

    Scaffold(
        bottomBar = {
            BottomBar(navController, currentRoute = Screen.Profile.route)
        }
    ) { padding ->

        Column(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
                .padding(24.dp)
        ) {

            Text(
                text = user?.fullName
                    ?.firstOrNull()
                    ?.uppercase() ?: "?",
                fontSize = 40.sp,
                color = Color.White
            )


            Spacer(modifier = Modifier.height(20.dp))
            Text(
                text = user?.fullName ?: "No user",
                fontSize = 22.sp,
                fontFamily = FontFamily.Serif
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "Email: ${user?.email ?: ""}",
                fontSize = 15.sp,
                color = Color.Gray
            )
        }
        Button(
            onClick = {
                viewModel.logout {
                    navController.navigate(Screen.Login.route) {
                        popUpTo(0)
                    }
                }
            },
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
}*/



