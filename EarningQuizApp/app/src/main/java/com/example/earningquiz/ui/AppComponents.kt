package com.example.earningquiz.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.navigation.compose.currentBackStackEntryAsState
import com.example.earningquiz.navigation.Routes

val AppGradient = Brush.verticalGradient(
    colors = listOf(
        Color(0xFFE84355),
        Color(0xFFFF6A3D)
    )
)

@Composable
fun GradientScreen(content: @Composable () -> Unit) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(AppGradient)
            .padding(18.dp)
    ) {
        content()
    }
}

@Composable
fun CenterColumn(content: @Composable () -> Unit) {
    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center
    ) {
        content()
    }
}

@Composable
fun MainBottomBar(navController: NavController) {
    val items = listOf(
        Triple(Routes.HOME, "Home", "🏠"),
        Triple(Routes.SPIN, "Spin", "🎡"),
        Triple(Routes.HISTORY, "History", "↩"),
        Triple(Routes.PROFILE, "Profile", "👤")
    )

    val currentBackStack by navController.currentBackStackEntryAsState()
    val currentRoute = currentBackStack?.destination?.route

    NavigationBar(
        containerColor = Color.White
    ) {
        items.forEach { item ->
            NavigationBarItem(
                selected = currentRoute == item.first,
                onClick = {
                    navController.navigate(item.first) {
                        popUpTo(Routes.HOME) {
                            saveState = true
                        }
                        launchSingleTop = true
                        restoreState = true
                    }
                },
                icon = {
                    Text(text = item.third)
                },
                label = {
                    Text(text = item.second)
                }
            )
        }
    }
}