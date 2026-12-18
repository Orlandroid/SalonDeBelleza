package com.example.data.products.fakestore

interface FakeStoreApi {
    suspend fun getProducts(): List<FakeStoreProduct>

    suspend fun getSingleProduct(id: Int): FakeStoreProduct

    suspend fun getCategories(): List<String>

    suspend fun getProducts(categoria: String): List<FakeStoreProduct>
}
