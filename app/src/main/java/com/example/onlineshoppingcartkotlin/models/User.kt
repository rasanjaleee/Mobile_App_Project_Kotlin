package com.example.onlineshoppingcartkotlin.models

import java.util.UUID
import java.util.logging.Logger

class User(
    var id: String,
    var name: String,
    var email: String,
    var password: String,
    var phone: String
) {

    private val logger: Logger = Logger.getLogger(User::class.java.name)

    // Login method
    fun login(email: String, password: String): Boolean {
        return this.email == email && this.password == password
    }

    // Logout method
    fun logout() {
        logger.info("User $name logged out")
    }

    // Register method (static-like)
    companion object {
        fun register(userData: Map<String, Any?>): User {
            val id = userData["id"]?.toString() ?: UUID.randomUUID().toString()
            return User(
                id = id,
                name = userData["name"].toString(),
                email = userData["email"].toString(),
                password = userData["password"].toString(),
                phone = userData["phone"].toString()
            )
        }
    }

    // View order history
    fun viewOrderHistory() {
        logger.info("Viewing order history for user: $name")
    }

    // Reset password
    fun resetPassword(newPassword: String) {
        password = newPassword
        logger.info("Password reset successfully for $email")
    }
}
