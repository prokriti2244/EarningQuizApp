package com.example.earningquiz.screens

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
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
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.earningquiz.data.AppRepository
import com.example.earningquiz.model.HistoryItem
import com.example.earningquiz.ui.GradientScreen
import com.example.earningquiz.ui.MainBottomBar
import com.example.earningquiz.utils.formatDate

@Composable
fun HistoryScreen(navController: NavController) {
    var historyList by remember { mutableStateOf<List<HistoryItem>>(emptyList()) }

    DisposableEffect(Unit) {
        val listener = AppRepository.listenHistory { historyList = it }
        onDispose {
            AppRepository.removeHistoryListener(listener)
        }
    }

    Scaffold(
        bottomBar = { MainBottomBar(navController) }
    ) { paddingValues ->
        Box(modifier = Modifier.padding(paddingValues)) {
            GradientScreen {
                Column(modifier = Modifier.fillMaxSize()) {
                    Text(
                        text = "History",
                        color = Color.White,
                        fontSize = 26.sp,
                        fontWeight = FontWeight.Bold
                    )

                    Spacer(modifier = Modifier.height(20.dp))

                    if (historyList.isEmpty()) {
                        Text(
                            text = "No history found",
                            color = Color.White
                        )
                    } else {
                        LazyColumn {
                            items(historyList) { item ->
                                HistoryCard(item)
                                Spacer(modifier = Modifier.height(10.dp))
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun HistoryCard(item: HistoryItem) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = Color.White.copy(alpha = 0.9f))
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(14.dp),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Column {
                Text(
                    text = item.title,
                    fontWeight = FontWeight.Bold,
                    color = Color.Black
                )

                Text(
                    text = formatDate(item.time),
                    color = Color.Gray,
                    fontSize = 12.sp
                )
            }

            Text(
                text = if (item.coins >= 0) "+${item.coins}" else "${item.coins}",
                color = if (item.coins >= 0) Color(0xFF2E7D32) else Color(0xFFC62828),
                fontWeight = FontWeight.Bold
            )
        }
    }
}