package com.example.onlineshoppingcartkotlin.models

import java.time.LocalDateTime
import java.time.format.DateTimeFormatter

class Order(
    var id: String,
    var buyer: User,
    var items: MutableList<CartItem>,
    var totalAmount: Double,
    var status: String,
    var orderDate: LocalDateTime
) {

    // Simple logger (you can replace with Android Log or Timber)
    private fun logInfo(message: String) = println("INFO: $message")
    private fun logWarning(message: String) = println("WARNING: $message")

    // Place order
    fun place() {
        status = "Placed"
        logInfo("Order $id placed successfully")
    }

    // Cancel order
    fun cancel() {
        status = "Cancelled"
        logWarning("Order $id cancelled")
    }

    // Get order details
    fun getDetails(): Map<String, Any> {
        val formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")

        val itemDetails = items.map { item ->
            mapOf(
                "product" to item.product.name,
                "quantity" to item.quantity,
                "subtotal" to item.getSubtotal()
            )
        }

        return mapOf(
            "id" to id,
            "buyer" to buyer.name,
            "items" to itemDetails,
            "totalAmount" to totalAmount,
            "status" to status,
            "orderDate" to orderDate.format(formatter)
        )
    }
}
