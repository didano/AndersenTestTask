package com.vkernychnyi.abctask.di

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.vkernychnyi.abctask.presentation.ProductsViewModel

internal class ProductViewModelFactory(
    private val appModule: AppModule
) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(ProductsViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return ProductsViewModel(appModule.repository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}