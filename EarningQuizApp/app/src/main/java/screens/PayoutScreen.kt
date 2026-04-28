package com.example.earningquiz.screens

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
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
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.earningquiz.data.AppRepository
import com.example.earningquiz.model.UserProfile
import com.example.earningquiz.ui.GradientScreen
import com.example.earningquiz.ui.MainBottomBar

@Composable
fun PayoutScreen(navController: NavController) {
    var profile by remember { mutableStateOf<UserProfile?>(null) }
    var amount by remember { mutableStateOf("") }
    var payNumber by remember { mutableStateOf("") }
    var message by remember { mutableStateOf("") }
    var loading by remember { mutableStateOf(false) }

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
                    Spacer(modifier = Modifier.height(60.dp))

                    Text(
                        text = "Withdraw Money",
                        color = Color.White,
                        fontSize = 26.sp,
                        fontWeight = FontWeight.Bold
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    Text(
                        text = "Total Coin: ${profile?.coins ?: 0}",
                        color = Color.White,
                        fontSize = 18.sp
                    )

                    Text(
                        text = "1000 Coin = 10 Tk/Rs",
                        color = Color.White,
                        fontSize = 16.sp
                    )

                    Spacer(modifier = Modifier.height(30.dp))

                    OutlinedTextField(
                        value = amount,
                        onValueChange = { amount = it },
                        modifier = Modifier.fillMaxWidth(),
                        label = { Text("Enter Coin Amount") },
                        singleLine = true,
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
                    )

                    Spacer(modifier = Modifier.height(14.dp))

                    OutlinedTextField(
                        value = payNumber,
                        onValueChange = { payNumber = it },
                        modifier = Modifier.fillMaxWidth(),
                        label = { Text("Enter PayTo Number") },
                        singleLine = true,
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone)
                    )

                    Spacer(modifier = Modifier.height(25.dp))

                    Button(
                        modifier = Modifier.fillMaxWidth(),
                        enabled = !loading,
                        onClick = {
                            val coinAmount = amount.toIntOrNull() ?: 0
                            loading = true

                            AppRepository.createPayoutRequest(
                                coinAmount = coinAmount,
                                payToNumber = payNumber
                            ) { success, msg ->
                                loading = false
                                message = msg

                                if (success) {
                                    amount = ""
                                    payNumber = ""
                                }
                            }
                        }
                    ) {
                        Text(if (loading) "Submitting..." else "Transfer Amount")
                    }

                    Spacer(modifier = Modifier.height(15.dp))

                    Text(
                        text = message,
                        color = Color.White
                    )
                }
            }
        }
    }
}