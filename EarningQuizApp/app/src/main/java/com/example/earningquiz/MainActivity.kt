package com.example.earningquiz

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.example.earningquiz.navigation.AppNavigation
import com.example.earningquiz.ui.theme.EarningQuizTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            EarningQuizTheme {
                AppNavigation()
            }
        }
    }
}