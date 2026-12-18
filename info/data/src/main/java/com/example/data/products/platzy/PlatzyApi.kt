package com.example.data.products.platzy

interface PlatzyApi {
    suspend fun getProducts(): List<ProductPlatzi>

    suspend fun getSingleProduct(id: Int): ProductPlatzi

    suspend fun getCategories(): List<PlaztlyCategory>

    suspend fun getProductsByCategory(categoryId: String): List<ProductPlatzi>
}
