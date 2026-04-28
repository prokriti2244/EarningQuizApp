package com.example.earningquiz.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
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
import com.example.earningquiz.data.QuestionBank
import com.example.earningquiz.navigation.Routes
import com.example.earningquiz.ui.GradientScreen

@Composable
fun QuizScreen(navController: NavController, category: String) {
    val questions = remember(category) {
        QuestionBank.getQuestions(category)
    }

    var currentIndex by remember { mutableStateOf(0) }
    var selectedIndex by remember { mutableStateOf<Int?>(null) }
    var message by remember { mutableStateOf("") }

    val question = questions[currentIndex]

    GradientScreen {
        Column(
            modifier = Modifier.fillMaxSize()
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = category,
                    color = Color.White,
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold
                )

                Text(
                    text = "Q ${currentIndex + 1}/${questions.size}",
                    color = Color.White,
                    fontSize = 16.sp
                )
            }

            Spacer(modifier = Modifier.height(35.dp))

            Card(
                colors = CardDefaults.cardColors(containerColor = Color.White.copy(alpha = 0.9f)),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Spacer(modifier = Modifier.height(20.dp))

                    Text(text = "🧠", fontSize = 60.sp)

                    Spacer(modifier = Modifier.height(12.dp))

                    Text(
                        text = "Question",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.Gray
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    Text(
                        text = question.question,
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.Black
                    )

                    Spacer(modifier = Modifier.height(20.dp))
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            question.options.forEachIndexed { index, option ->
                val selected = selectedIndex == index
                val correct = question.answerIndex == index

                val buttonColor = when {
                    selected && correct -> Color(0xFF4CAF50)
                    selected && !correct -> Color(0xFFE53935)
                    else -> Color.White
                }

                val textColor = if (selected) Color.White else Color.Black

                Button(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(52.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = buttonColor),
                    enabled = selectedIndex == null,
                    onClick = {
                        selectedIndex = index

                        if (index == question.answerIndex) {
                            message = "Correct! You earned 100 coins."
                            AppRepository.addCoins(100, "Correct Answer - $category")
                        } else {
                            message = "Wrong answer. Try next question."
                        }
                    }
                ) {
                    Text(text = option, color = textColor)
                }

                Spacer(modifier = Modifier.height(12.dp))
            }

            Spacer(modifier = Modifier.height(10.dp))

            Text(text = message, color = Color.White)

            Spacer(modifier = Modifier.height(20.dp))

            Button(
                modifier = Modifier.fillMaxWidth(),
                enabled = selectedIndex != null,
                onClick = {
                    if (currentIndex < questions.lastIndex) {
                        currentIndex++
                        selectedIndex = null
                        message = ""
                    } else {
                        navController.navigate(Routes.HOME) {
                            popUpTo(Routes.HOME) { inclusive = true }
                        }
                    }
                }
            ) {
                Text(if (currentIndex < questions.lastIndex) "Next Question" else "Finish Quiz")
            }
        }
    }
}