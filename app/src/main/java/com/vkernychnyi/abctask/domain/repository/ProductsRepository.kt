package com.vkernychnyi.abctask.domain.repository

import com.vkernychnyi.abctask.domain.model.Product
import kotlinx.coroutines.flow.Flow

interface ProductsRepository {
    fun getProducts(query: String, categoryId: Int): Flow<List<Product>>
    suspend fun populateDataIfNeeded()
}