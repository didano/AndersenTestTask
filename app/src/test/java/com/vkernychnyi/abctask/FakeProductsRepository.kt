package com.vkernychnyi.abctask

import com.vkernychnyi.abctask.domain.model.Product
import com.vkernychnyi.abctask.domain.repository.ProductsRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.map

class FakeProductsRepository : ProductsRepository {

    private val _productsFlow = MutableStateFlow<List<Product>>(emptyList())

    fun setMockData(products: List<Product>) {
        _productsFlow.value = products
    }

    override fun getProducts(query: String, categoryId: Int): Flow<List<Product>> {
        return _productsFlow.map { list ->
            list.filter {
                it.categoryId == categoryId &&
                        (it.title.contains(query, ignoreCase = true) ||
                                it.subtitle.contains(query, ignoreCase = true))
            }
        }
    }

    override suspend fun populateDataIfNeeded() {}
}