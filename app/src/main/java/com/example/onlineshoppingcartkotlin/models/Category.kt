package com.example.onlineshoppingcartkotlin.models

data class Category(
    val id: String,
    val title: String,
    val products: MutableList<Product> = mutableListOf()
) {
    // Add product to category
    fun addProduct(product: Product) {
        products.add(product)
    }

    // Remove product from category
    fun removeProduct(product: Product) {
        products.removeIf { it.id == product.id }
    }


}
