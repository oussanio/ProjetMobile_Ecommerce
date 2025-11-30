package com.example.e_commerce.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.e_commerce.navigation.Screen


@Composable
fun WelcomeScreen(navController: NavController) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "Naghmeh",
            style = MaterialTheme.typography.titleSmall.copy(
                fontFamily = FontFamily.Serif
            ),
            textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.height(64.dp))

        Text(
            text = "Feel the Echo of\nTradition",
            style = MaterialTheme.typography.headlineMedium.copy(
                fontFamily = FontFamily.Serif
            ),
            textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.height(16.dp))

        // TITLE


        // DESCRIPTION
        Text(
            text = "Discover a curated collection of Eastern\n" +
                    "musical instruments, from the soulful sitar to\n" +
                    "the rhythmic darbuka .",
            style = MaterialTheme.typography.bodyMedium.copy(
                fontFamily = FontFamily.Serif
            ),
            textAlign = TextAlign.Center,
            modifier = Modifier.padding(horizontal = 8.dp)
        )

        Spacer(modifier = Modifier.height(32.dp))

        // BUTTON
        Button(
            onClick = { navController.navigate(Screen.Login.route) },
            modifier = Modifier.height(48.dp),
            shape = RoundedCornerShape(10.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = Color(0xFFD67822) // orange like screenshot
            )
        ) {
            Text(
                text = "Get Started",
                style = MaterialTheme.typography.bodyMedium.copy(
                    fontFamily = FontFamily.Serif
                          //  color = Color.Black
                )
                        //color = Color.Black
            )
        }
    }
}


/*
@Composable
fun WelcomeScreen(navController: NavController) {
    Column(
        modifier = Modifier.fillMaxSize().padding(32.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(text = "Bienvenue dans notre Boutique !", style = MaterialTheme.typography.headlineMedium)
        Spacer(modifier = Modifier.height(32.dp))
        Text(text = "Explorez la collection Winter Sport", style = MaterialTheme.typography.bodyMedium)
        Spacer(modifier = Modifier.height(64.dp))

        Button(onClick = {
            // Lien vers l'écran de Login
            navController.navigate(Screen.Login.route)
        }) {
            Text("GET STARTED")
        }
    }
}*/