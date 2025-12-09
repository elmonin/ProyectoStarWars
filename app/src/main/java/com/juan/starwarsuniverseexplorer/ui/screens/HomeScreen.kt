package com.juan.starwarsuniverseexplorer.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.juan.starwarsuniverseexplorer.R

@Composable
fun HomeScreen(navController: NavController) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF1C1C1C))
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "STAR WARS\nUNIVERSE EXPLORER",
            color = Color(0xFFFFC107),
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold,
            textAlign = TextAlign.Center,
            lineHeight = 32.sp
        )

        Spacer(modifier = Modifier.height(24.dp))

        Image(
            painter = painterResource(id = R.drawable.logo_star_wars_png),
            contentDescription = "Logo Star Wars",
            contentScale = ContentScale.Fit,
            modifier = Modifier
                .fillMaxWidth()
                .height(150.dp)
        )

        Spacer(modifier = Modifier.height(40.dp))

        MenuButton(text = "PERSONAJES", onClick = { navController.navigate("people_list") })

        Spacer(modifier = Modifier.height(16.dp))

        MenuButton(text = "PELÍCULAS", onClick = { navController.navigate("films_list") })

        Spacer(modifier = Modifier.height(16.dp))

        MenuButton(text = "PLANETAS", onClick = { navController.navigate("planets_list") })

        Spacer(modifier = Modifier.height(16.dp))

        MenuButton(text = "NAVES / VEHÍCULOS", onClick = { navController.navigate("starships_list") })

        Spacer(modifier = Modifier.height(16.dp))
    }
}

@Composable
fun MenuButton(text: String, onClick: () -> Unit) {
    Button(
        onClick = onClick,
        modifier = Modifier
            .fillMaxWidth()
            .height(50.dp),
        colors = ButtonDefaults.buttonColors(
            containerColor = Color(0xFF2D2D2D)
        ),
        border = androidx.compose.foundation.BorderStroke(1.dp, Color(0xFFFFC107))
    ) {
        Text(text = text, color = Color(0xFFFFC107), fontSize = 16.sp, fontWeight = FontWeight.Bold)
    }
}