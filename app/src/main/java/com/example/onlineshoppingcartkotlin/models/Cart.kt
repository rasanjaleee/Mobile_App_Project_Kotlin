package com.example.onlineshoppingcartkotlin.models

data class Cart(
    val id: String,
    val owner: User,
    val items: MutableList<CartItem> = mutableListOf()
) {

    // Add item to cart
    fun addItem(product: Product, quantity: Int) {
        val existingItemIndex = items.indexOfFirst { it.product.id == product.id }

        if (existingItemIndex != -1) {
            val existingItem = items[existingItemIndex]
            items[existingItemIndex] = existingItem.copy(quantity = existingItem.quantity + quantity)
        } else {
            items.add(CartItem(product, quantity))
        }
    }

    // Remove item from cart
    fun removeItem(product: Product) {
        items.removeAll { it.product.id == product.id }
    }

    // Update item quantity
    fun updateQuantity(product: Product, newQuantity: Int) {
        val itemIndex = items.indexOfFirst { it.product.id == product.id }
        if (itemIndex != -1) {
            if (newQuantity <= 0) {
                removeItem(product)
            } else {
                val item = items[itemIndex]
                items[itemIndex] = item.copy(quantity = newQuantity)
            }
        }
    }

    // Calculate total amount
    fun getTotal(): Double {
        return items.sumOf { it.getSubtotal() }
    }

    // Clear cart
    fun clear() {
        items.clear()
    }
}
