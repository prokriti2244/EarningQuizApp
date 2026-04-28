package com.example.earningquiz.data

import com.example.earningquiz.model.HistoryItem
import com.example.earningquiz.model.UserProfile
import java.util.UUID

object AppRepository {

    data class LocalListener(val id: String)

    private var currentUser: UserProfile? = null
    private val users = mutableMapOf<String, Pair<UserProfile, String>>()
    private val historyList = mutableListOf<HistoryItem>()

    private val profileListeners = mutableMapOf<String, (UserProfile?) -> Unit>()
    private val historyListeners = mutableMapOf<String, (List<HistoryItem>) -> Unit>()

    fun currentUserId(): String? = currentUser?.uid

    fun isLoggedIn(): Boolean = currentUser != null

    fun signUp(
        name: String,
        age: String,
        email: String,
        password: String,
        onResult: (Boolean, String) -> Unit
    ) {
        if (name.isBlank() || age.isBlank() || email.isBlank() || password.isBlank()) {
            onResult(false, "Please fill all fields")
            return
        }

        if (password.length < 6) {
            onResult(false, "Password must be at least 6 characters")
            return
        }

        if (users.containsKey(email.trim())) {
            onResult(false, "This email already exists")
            return
        }

        val uid = UUID.randomUUID().toString()

        val user = UserProfile(
            uid = uid,
            name = name.trim(),
            email = email.trim(),
            age = age.trim(),
            country = "Bangladesh",
            coins = 100
        )

        users[email.trim()] = Pair(user, password)
        currentUser = user

        historyList.clear()
        addHistory("Welcome Bonus", 100)

        notifyProfile()
        notifyHistory()

        onResult(true, "Account created successfully")
    }

    fun login(
        email: String,
        password: String,
        onResult: (Boolean, String) -> Unit
    ) {
        if (email.isBlank() || password.isBlank()) {
            onResult(false, "Please enter email and password")
            return
        }

        val savedUser = users[email.trim()]

        if (savedUser != null) {
            val profile = savedUser.first
            val savedPassword = savedUser.second

            if (savedPassword == password) {
                currentUser = profile
                notifyProfile()
                notifyHistory()
                onResult(true, "Login successful")
            } else {
                onResult(false, "Wrong password")
            }
        } else {
            val demoUser = UserProfile(
                uid = UUID.randomUUID().toString(),
                name = "Demo User",
                email = email.trim(),
                age = "18",
                country = "Bangladesh",
                coins = 100
            )

            users[email.trim()] = Pair(demoUser, password)
            currentUser = demoUser

            historyList.clear()
            addHistory("Demo Login Bonus", 100)

            notifyProfile()
            notifyHistory()

            onResult(true, "Demo login successful")
        }
    }

    fun logout() {
        currentUser = null
        notifyProfile()
    }

    fun listenProfile(onChange: (UserProfile?) -> Unit): LocalListener {
        val listener = LocalListener(UUID.randomUUID().toString())
        profileListeners[listener.id] = onChange
        onChange(currentUser)
        return listener
    }

    fun removeProfileListener(listener: LocalListener?) {
        if (listener != null) {
            profileListeners.remove(listener.id)
        }
    }

    fun addCoins(
        amount: Int,
        reason: String,
        onResult: ((Boolean, String) -> Unit)? = null
    ) {
        val user = currentUser

        if (user == null) {
            onResult?.invoke(false, "User not logged in")
            return
        }

        val updatedUser = user.copy(
            coins = user.coins + amount
        )

        currentUser = updatedUser
        users[updatedUser.email] = Pair(updatedUser, users[updatedUser.email]?.second ?: "")

        addHistory(reason, amount)

        notifyProfile()
        notifyHistory()

        onResult?.invoke(true, "Coins updated")
    }

    fun listenHistory(onChange: (List<HistoryItem>) -> Unit): LocalListener {
        val listener = LocalListener(UUID.randomUUID().toString())
        historyListeners[listener.id] = onChange
        onChange(historyList.sortedByDescending { it.time })
        return listener
    }

    fun removeHistoryListener(listener: LocalListener?) {
        if (listener != null) {
            historyListeners.remove(listener.id)
        }
    }

    private fun addHistory(title: String, coins: Int) {
        val item = HistoryItem(
            title = title,
            coins = coins,
            time = System.currentTimeMillis()
        )

        historyList.add(item)
    }

    fun createPayoutRequest(
        coinAmount: Int,
        payToNumber: String,
        onResult: (Boolean, String) -> Unit
    ) {
        val user = currentUser

        if (user == null) {
            onResult(false, "User not logged in")
            return
        }

        if (coinAmount <= 0) {
            onResult(false, "Enter valid coin amount")
            return
        }

        if (payToNumber.isBlank()) {
            onResult(false, "Enter payment number")
            return
        }

        if (user.coins < coinAmount) {
            onResult(false, "Not enough coins")
            return
        }

        val updatedUser = user.copy(
            coins = user.coins - coinAmount
        )

        currentUser = updatedUser
        users[updatedUser.email] = Pair(updatedUser, users[updatedUser.email]?.second ?: "")

        addHistory("Payout Request", -coinAmount)

        notifyProfile()
        notifyHistory()

        onResult(true, "Payout request submitted successfully")
    }

    private fun notifyProfile() {
        profileListeners.values.forEach { listener ->
            listener(currentUser)
        }
    }

    private fun notifyHistory() {
        val sortedHistory = historyList.sortedByDescending { it.time }

        historyListeners.values.forEach { listener ->
            listener(sortedHistory)
        }
    }
}