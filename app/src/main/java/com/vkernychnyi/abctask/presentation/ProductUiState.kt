package com.vkernychnyi.abctask.presentation

import com.vkernychnyi.abctask.domain.model.Product

data class ProductUiState(
    val searchQuery: String = "",
    val selectedCategoryId: Int = 0,
    val products: List<Product> = emptyList(),
    val topCharactersFormatted: String = "",
    val categories: List<Int> = listOf(1, 2, 3, 4, 5)
)
