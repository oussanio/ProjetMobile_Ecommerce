package com.example.e_commerce.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.e_commerce.navigation.Screen
import com.example.e_commerce.viewmodel.AppViewModel

@Composable
fun LoginScreen(
    navController: NavController,
    viewModel: AppViewModel
) {
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var errorMessage by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Spacer(modifier = Modifier.height(60.dp))

        Text(text = "Log In", fontSize = 28.sp, fontWeight = FontWeight.Bold)

        Spacer(modifier = Modifier.height(40.dp))

        TextField(
            value = email,
            onValueChange = { email = it },
            placeholder = { Text("Email") },
            singleLine = true,
            shape = RoundedCornerShape(10.dp),
            colors = TextFieldDefaults.colors(
                unfocusedContainerColor = Color(0xFFF5F1EE),
                focusedContainerColor = Color(0xFFF5F1EE)
            ),
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(16.dp))

        TextField(
            value = password,
            onValueChange = { password = it },
            placeholder = { Text("Password") },
            singleLine = true,
            shape = RoundedCornerShape(10.dp),
            colors = TextFieldDefaults.colors(
                unfocusedContainerColor = Color(0xFFF5F1EE),
                focusedContainerColor = Color(0xFFF5F1EE)
            ),
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(10.dp))

        if (errorMessage.isNotEmpty()) {
            Text(text = errorMessage, color = Color.Red, fontSize = 14.sp)
            Spacer(modifier = Modifier.height(6.dp))
        }

        Button(
            onClick = {
                if (email.isBlank() || password.isBlank()) {
                    errorMessage = "Please enter both email and password"
                } else {
                    viewModel.login(
                        email = email,
                        onSuccess = {
                            navController.navigate(Screen.Home.route) {
                                popUpTo(Screen.Login.route) { inclusive = true }
                            }
                        },
                        onError = {
                            errorMessage = "No account found. Please sign up first."
                        }
                    )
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
            Text("Log In", fontSize = 16.sp, fontWeight = FontWeight.Bold)
        }

        Spacer(modifier = Modifier.height(20.dp))

        Text(
            text = "Don't have an account? Sign Up",
            fontSize = 14.sp,
            color = Color.Gray,
            modifier = Modifier.clickable {
                navController.navigate(Screen.Signup.route)
            }
        )
    }
}



/*@Composable
fun LoginScreen(navController: NavController, viewModel: AppViewModel) {


    var email: String? by remember { mutableStateOf(null) }
    var password: String? by remember { mutableStateOf(null) }
    var errorMessage by remember { mutableStateOf("") } // this is state

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Spacer(modifier = Modifier.height(60.dp))

        Text(text = "Log In", fontSize = 28.sp, fontWeight = FontWeight.Bold)

        Spacer(modifier = Modifier.height(40.dp))

        TextField(
            value = email ?: "",
            onValueChange = { email = it },
            placeholder = { Text("Email") },
            singleLine = true,
            shape = RoundedCornerShape(10.dp),
            colors = TextFieldDefaults.colors(
                unfocusedContainerColor = Color(0xFFF5F1EE),
                focusedContainerColor = Color(0xFFF5F1EE),
            ),
            modifier = Modifier.fillMaxWidth()
        )

        // Password
        TextField(
            value = password ?: "",
            onValueChange = { password = it },
            placeholder = { Text("Password") },
            singleLine = true,
            shape = RoundedCornerShape(10.dp),
            colors = TextFieldDefaults.colors(
                unfocusedContainerColor = Color(0xFFF5F1EE),
                focusedContainerColor = Color(0xFFF5F1EE),

        ),
            modifier = Modifier.fillMaxWidth()
                    )
        Spacer(modifier = Modifier.height(10.dp))

        // Error message (recomposes when errorMessage changes)
        if (errorMessage.isNotEmpty()) {
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = errorMessage,
                color = Color.Red,
                fontSize = 14.sp
            )
            Spacer(modifier = Modifier.height(4.dp))
        }

        // Login Button
        Button(
            onClick = {
                if (!email.isNullOrBlank() && !password.isNullOrBlank()) {
                    navController.navigate(Screen.Home.route) {
                        popUpTo(Screen.Login.route) { inclusive = true }
                    }
                    errorMessage = "" // clear message if successful
                } else {
                    errorMessage = "Please enter both email and password"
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
            Text("Log In", fontSize = 16.sp, fontWeight = FontWeight.Bold)
        }

        Spacer(modifier = Modifier.height(20.dp))


        // Go to Sign Up
        Text(
            text = "Don't have an account? Sign Up",
            fontSize = 14.sp,
            color = Color.Gray,
            modifier = Modifier.clickable {
                navController.navigate(Screen.Signup.route)
            }
        )
    }
}*/
