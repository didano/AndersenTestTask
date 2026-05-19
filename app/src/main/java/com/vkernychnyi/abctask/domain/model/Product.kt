package com.vkernychnyi.abctask.domain.model

data class Product(
    val id: Int,
    val title: String,
    val subtitle: String,
    val imageUrl: String,
    val categoryId: Int
)