package com.example.onlineshoppingcartkotlin.services

import com.example.onlineshoppingcartkotlin.models.User

class AuthServices {

    private val users = mutableListOf<User>()
    private var currentUser: User? = null

    // Login method
    fun login(email: String, password: String): User? {
        val user = users.firstOrNull { it.email == email && it.password == password }

        return if (user != null) {
            currentUser = user
            println("Login successful: ${user.name}")
            user
        } else {
            println("Login failed: Invalid credentials")
            null
        }
    }

    // Register method
    fun register(userData: Map<String, Any?>): User {
        val user = User.register(userData)
        users.add(user)
        println("Registration successful: ${user.name}")
        return user
    }

    // Logout method
    fun logout() {
        currentUser?.let {
            it.logout()
            currentUser = null
        }
    }

    // Get current user
    fun getCurrentUser(): User? {
        return currentUser
    }

    // Reset password
    fun resetPassword(email: String, newPassword: String): Boolean {
        val user = users.firstOrNull { it.email == email }
        return if (user != null) {
            user.resetPassword(newPassword)
            true
        } else {
            false
        }
    }
}
