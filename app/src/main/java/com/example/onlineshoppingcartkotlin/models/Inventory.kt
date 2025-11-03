package com.example.onlineshoppingcartkotlin.models

class Inventory {
    private val stock: MutableMap<String, Int> = mutableMapOf()

    // Update stock for a product
    fun updateStock(productId: String, delta: Int) {
        val currentStock = stock[productId] ?: 0
        var newStock = currentStock + delta
        if (newStock < 0) newStock = 0
        stock[productId] = newStock
    }

    // Check availability of a product
    fun checkAvailability(productId: String): Boolean {
        return (stock[productId] ?: 0) > 0
    }

    // Get current stock for a product
    fun getStock(productId: String): Int {
        return stock[productId] ?: 0
    }
}
