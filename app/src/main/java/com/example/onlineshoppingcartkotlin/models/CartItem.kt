package com.example.onlineshoppingcartkotlin.models

data class CartItem(
    val product: Product,
    val quantity: Int
) {
    // Calculate subtotal for this cart item
    fun getSubtotal(): Double {
        return product.price * quantity
    }
}
