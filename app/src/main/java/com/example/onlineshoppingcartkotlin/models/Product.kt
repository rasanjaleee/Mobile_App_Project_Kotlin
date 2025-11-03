package com.example.onlineshoppingcartkotlin.models

class Product(
    var id: String,
    var name: String,
    var description: String,
    var price: Double,
    var stock: Int,
    var imageUrl: String
) {

    // Get product details
    fun getDetails(): Map<String, Any> {
        return mapOf(
            "id" to id,
            "name" to name,
            "description" to description,
            "price" to price,
            "stock" to stock,
            "imageUrl" to imageUrl
        )
    }

    // Check if product is available
    fun isAvailable(): Boolean {
        return stock > 0
    }
}
