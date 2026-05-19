package com.vkernychnyi.abctask.di

import android.content.Context
import com.vkernychnyi.abctask.data.ProductsRepositoryImpl
import com.vkernychnyi.abctask.data.database.AppDatabase
import com.vkernychnyi.abctask.domain.repository.ProductsRepository

internal class AppModuleImpl(private val context: Context) : AppModule {
    private val database: AppDatabase by lazy {
        AppDatabase.getDatabase(context)
    }

    override val repository: ProductsRepository by lazy {
        ProductsRepositoryImpl(database.productsDao())
    }
}