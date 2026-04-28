package com.example.earningquiz.data

import com.example.earningquiz.model.QuizQuestion

object QuestionBank {

    fun getQuestions(category: String): List<QuizQuestion> {
        return when (category) {
            "Science" -> scienceQuestions()
            "SST" -> sstQuestions()
            "English" -> englishQuestions()
            "Mathematics" -> mathQuestions()
            else -> scienceQuestions()
        }
    }

    private fun scienceQuestions() = listOf(
        QuizQuestion(
            question = "What is the chemical formula of water?",
            options = listOf("CO2", "H2O", "O2", "NaCl"),
            answerIndex = 1
        ),
        QuizQuestion(
            question = "Which planet is known as the Red Planet?",
            options = listOf("Earth", "Venus", "Mars", "Jupiter"),
            answerIndex = 2
        ),
        QuizQuestion(
            question = "Which gas do plants absorb?",
            options = listOf("Oxygen", "Carbon dioxide", "Nitrogen", "Hydrogen"),
            answerIndex = 1
        )
    )

    private fun sstQuestions() = listOf(
        QuizQuestion(
            question = "What is the capital of Bangladesh?",
            options = listOf("Dhaka", "Chittagong", "Khulna", "Sylhet"),
            answerIndex = 0
        ),
        QuizQuestion(
            question = "How many continents are there?",
            options = listOf("5", "6", "7", "8"),
            answerIndex = 2
        ),
        QuizQuestion(
            question = "Which is the largest ocean?",
            options = listOf("Indian", "Pacific", "Atlantic", "Arctic"),
            answerIndex = 1
        )
    )

    private fun englishQuestions() = listOf(
        QuizQuestion(
            question = "Choose the correct spelling.",
            options = listOf("Enviroment", "Environment", "Enveronment", "Envaironment"),
            answerIndex = 1
        ),
        QuizQuestion(
            question = "What is the opposite of 'Hot'?",
            options = listOf("Cold", "Warm", "Big", "Small"),
            answerIndex = 0
        ),
        QuizQuestion(
            question = "Which one is a noun?",
            options = listOf("Run", "Beautiful", "Book", "Quickly"),
            answerIndex = 2
        )
    )

    private fun mathQuestions() = listOf(
        QuizQuestion(
            question = "What is 5 + 7?",
            options = listOf("10", "11", "12", "13"),
            answerIndex = 2
        ),
        QuizQuestion(
            question = "What is 9 × 3?",
            options = listOf("18", "24", "27", "30"),
            answerIndex = 2
        ),
        QuizQuestion(
            question = "What is 50 ÷ 5?",
            options = listOf("5", "10", "15", "20"),
            answerIndex = 1
        )
    )
}