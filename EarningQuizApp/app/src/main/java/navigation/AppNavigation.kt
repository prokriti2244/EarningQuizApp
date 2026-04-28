package com.example.earningquiz.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import androidx.navigation.compose.rememberNavController
import com.example.earningquiz.data.AppRepository
import com.example.earningquiz.screens.HistoryScreen
import com.example.earningquiz.screens.HomeScreen
import com.example.earningquiz.screens.LoginScreen
import com.example.earningquiz.screens.PayoutScreen
import com.example.earningquiz.screens.ProfileScreen
import com.example.earningquiz.screens.QuizScreen
import com.example.earningquiz.screens.SignUpScreen
import com.example.earningquiz.screens.SpinScreen
import com.example.earningquiz.screens.WelcomeScreen

object Routes {
    const val WELCOME = "welcome"
    const val LOGIN = "login"
    const val SIGN_UP = "sign_up"
    const val HOME = "home"
    const val QUIZ = "quiz/{category}"
    const val SPIN = "spin"
    const val HISTORY = "history"
    const val PROFILE = "profile"
    const val PAYOUT = "payout"

    fun quizRoute(category: String): String = "quiz/$category"
}

@Composable
fun AppNavigation() {
    val navController = rememberNavController()

    val startDestination = if (AppRepository.isLoggedIn()) {
        Routes.HOME
    } else {
        Routes.WELCOME
    }

    NavHost(
        navController = navController,
        startDestination = startDestination
    ) {
        composable(Routes.WELCOME) {
            WelcomeScreen(navController)
        }

        composable(Routes.LOGIN) {
            LoginScreen(navController)
        }

        composable(Routes.SIGN_UP) {
            SignUpScreen(navController)
        }

        composable(Routes.HOME) {
            HomeScreen(navController)
        }

        composable(
            route = Routes.QUIZ,
            arguments = listOf(navArgument("category") { type = NavType.StringType })
        ) { backStackEntry ->
            val category = backStackEntry.arguments?.getString("category") ?: "Science"
            QuizScreen(navController, category)
        }

        composable(Routes.SPIN) {
            SpinScreen(navController)
        }

        composable(Routes.HISTORY) {
            HistoryScreen(navController)
        }

        composable(Routes.PROFILE) {
            ProfileScreen(navController)
        }

        composable(Routes.PAYOUT) {
            PayoutScreen(navController)
        }
    }
}