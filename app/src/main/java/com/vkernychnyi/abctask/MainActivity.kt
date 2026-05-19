package com.vkernychnyi.abctask

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import com.vkernychnyi.abctask.core.theme.ABCTaskTheme
import com.vkernychnyi.abctask.di.ProductViewModelFactory
import com.vkernychnyi.abctask.presentation.ProductsScreen

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ABCTaskTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { _ ->
                    ProductsScreen(
                        viewModel = viewModel(
                            factory = ProductViewModelFactory(
                                appModule = (application as AbcApp).appModule
                            )
                        )
                    )
                }
            }
        }
    }
}