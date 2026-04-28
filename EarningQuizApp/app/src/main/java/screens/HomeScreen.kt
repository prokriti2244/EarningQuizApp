package com.example.earningquiz.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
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
fun HomeScreen(navController: NavController) {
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
                    modifier = Modifier.fillMaxSize()
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "👤 ${profile?.name ?: "Your Name"}",
                            color = Color.White,
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Bold
                        )

                        Text(
                            text = "🪙 ${profile?.coins ?: 0}",
                            color = Color.Yellow,
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }

                    Spacer(modifier = Modifier.height(28.dp))

                    Text(
                        text = "Category",
                        color = Color.White,
                        fontSize = 22.sp,
                        fontWeight = FontWeight.Bold
                    )

                    Spacer(modifier = Modifier.height(20.dp))

                    Row(modifier = Modifier.fillMaxWidth()) {
                        CategoryCard(
                            title = "Science",
                            emoji = "🔬",
                            modifier = Modifier.weight(1f),
                            onClick = {
                                navController.navigate(Routes.quizRoute("Science"))
                            }
                        )

                        Spacer(modifier = Modifier.width(14.dp))

                        CategoryCard(
                            title = "SST",
                            emoji = "🌍",
                            modifier = Modifier.weight(1f),
                            onClick = {
                                navController.navigate(Routes.quizRoute("SST"))
                            }
                        )
                    }

                    Spacer(modifier = Modifier.height(16.dp))

                    Row(modifier = Modifier.fillMaxWidth()) {
                        CategoryCard(
                            title = "English",
                            emoji = "📚",
                            modifier = Modifier.weight(1f),
                            onClick = {
                                navController.navigate(Routes.quizRoute("English"))
                            }
                        )

                        Spacer(modifier = Modifier.width(14.dp))

                        CategoryCard(
                            title = "Mathematics",
                            emoji = "➗",
                            modifier = Modifier.weight(1f),
                            onClick = {
                                navController.navigate(Routes.quizRoute("Mathematics"))
                            }
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun CategoryCard(
    title: String,
    emoji: String,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {
    Card(
        modifier = modifier
            .height(140.dp)
            .clickable { onClick() },
        colors = CardDefaults.cardColors(
            containerColor = Color.White.copy(alpha = 0.88f)
        )
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(14.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = emoji,
                fontSize = 42.sp
            )

            Spacer(modifier = Modifier.height(10.dp))

            Text(
                text = title,
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold,
                color = Color.Black
            )
        }
    }
}