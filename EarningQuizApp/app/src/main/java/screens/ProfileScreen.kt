package com.example.earningquiz.screens

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.height
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.earningquiz.data.AppRepository
import com.example.earningquiz.model.UserProfile
import com.example.earningquiz.navigation.Routes
import com.example.earningquiz.ui.GradientScreen
import com.example.earningquiz.ui.MainBottomBar

@Composable
fun ProfileScreen(navController: NavController) {
    var profile by remember { mutableStateOf<UserProfile?>(null) }

    DisposableEffect(Unit) {
        val listener = AppRepository.listenProfile { profile = it }
        onDispose {
            AppRepository.removeProfileListener(listener)
        }
    }

    Scaffold(
        bottomBar = { MainBottomBar(navController) }
    ) { paddingValues ->
        Box(modifier = Modifier.padding(paddingValues)) {
            GradientScreen {
                Column(
                    modifier = Modifier.fillMaxSize(),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Spacer(modifier = Modifier.height(35.dp))

                    Text(text = "👤", fontSize = 100.sp)

                    Text(
                        text = profile?.name ?: "My Name",
                        color = Color.White,
                        fontSize = 24.sp,
                        fontWeight = FontWeight.Bold
                    )

                    Spacer(modifier = Modifier.height(25.dp))

                    ProfileInfoCard(label = "Name", value = profile?.name ?: "")
                    ProfileInfoCard(label = "Email", value = profile?.email ?: "")
                    ProfileInfoCard(label = "Age", value = profile?.age ?: "")
                    ProfileInfoCard(label = "Country", value = profile?.country ?: "")
                    ProfileInfoCard(label = "Coins", value = "${profile?.coins ?: 0}")

                    Spacer(modifier = Modifier.height(20.dp))

                    Button(
                        modifier = Modifier.fillMaxWidth(),
                        onClick = { navController.navigate(Routes.PAYOUT) }
                    ) {
                        Text("Withdraw / Payout")
                    }

                    Spacer(modifier = Modifier.height(10.dp))

                    Button(
                        modifier = Modifier.fillMaxWidth(),
                        onClick = {
                            AppRepository.logout()
                            navController.navigate(Routes.WELCOME) {
                                popUpTo(Routes.HOME) { inclusive = true }
                            }
                        }
                    ) {
                        Text("Log Out")
                    }
                }
            }
        }
    }
}

@Composable
fun ProfileInfoCard(label: String, value: String) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 5.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White.copy(alpha = 0.9f))
    ) {
        Text(
            text = "$label: $value",
            modifier = Modifier.padding(14.dp),
            color = Color.Black,
            fontWeight = FontWeight.Medium
        )
    }
}