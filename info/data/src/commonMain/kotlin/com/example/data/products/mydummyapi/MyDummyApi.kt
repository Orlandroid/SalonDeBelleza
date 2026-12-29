package com.example.data.products.mydummyapi

interface MyDummyApi {
    suspend fun getProducts(): List<ProductMyDummyApi>
}
