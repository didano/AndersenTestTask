package com.vkernychnyi.abctask.di

import com.vkernychnyi.abctask.domain.repository.ProductsRepository

interface AppModule {
    val repository: ProductsRepository
}