package com.example.earningquiz.model

data class UserProfile(
    val uid: String = "",
    val name: String = "",
    val email: String = "",
    val age: String = "",
    val country: String = "Bangladesh",
    val coins: Int = 0
)

data class HistoryItem(
    val title: String = "",
    val coins: Int = 0,
    val time: Long = 0L
)

data class PayoutRequest(
    val uid: String = "",
    val name: String = "",
    val coinAmount: Int = 0,
    val payToNumber: String = "",
    val status: String = "Pending",
    val createdAt: Long = 0L
)

data class QuizQuestion(
    val question: String,
    val options: List<String>,
    val answerIndex: Int
)