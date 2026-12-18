package com.example.data.products.dummyjson

interface DummyJsonApiV2 {
    suspend fun getProducts(): ProductsResponse
}
