package com.example.data.products.commons.product

import com.example.data.products.dummyjson.DummyJsonProductProvider
import com.example.data.products.fakestore.FakeStoreProductProvider
import com.example.data.products.mydummyapi.MyDummyProductProvider
import com.example.data.products.platzy.PlatzyProductProvider
import com.example.model.state.models.ProductSource

class ProductProviderResolver
    constructor(
        private val dummyProvider: DummyJsonProductProvider,
        private val fakeProvider: FakeStoreProductProvider,
        private val platziProvider: PlatzyProductProvider,
        private val productsApiProvider: MyDummyProductProvider
    ) {
        fun resolve(source: ProductSource): ProductProvider =
            when (source) {
                ProductSource.DUMMY_JSON -> dummyProvider
                ProductSource.FAKE_STORE -> fakeProvider
                ProductSource.PLATZI -> platziProvider
                ProductSource.MY_DUMMY_API -> productsApiProvider
            }
    }
