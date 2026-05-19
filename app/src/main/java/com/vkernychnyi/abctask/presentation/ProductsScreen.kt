package com.vkernychnyi.abctask.presentation

import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.vkernychnyi.abctask.core.theme.FabColor
import com.vkernychnyi.abctask.core.theme.Sizes
import com.vkernychnyi.abctask.core.theme.Spaces
import com.vkernychnyi.abctask.presentation.components.ImagesCarousel
import com.vkernychnyi.abctask.presentation.components.ListItemCard
import com.vkernychnyi.abctask.presentation.components.SearchBar
import com.vkernychnyi.abctask.presentation.components.StatisticsContent

@OptIn(ExperimentalFoundationApi::class, ExperimentalMaterial3Api::class)
@Composable
fun ProductsScreen(
    viewModel: ProductsViewModel
) {
    val state by viewModel.uiState.collectAsStateWithLifecycle()
    var showBottomSheet by remember { mutableStateOf(false) }

    Scaffold(
        floatingActionButton = {
            FloatingActionButton(
                onClick = { showBottomSheet = true },
                containerColor = FabColor,
                contentColor = Color.White,
                shape = CircleShape
            ) {
                Icon(
                    imageVector = Icons.Default.MoreVert,
                    contentDescription = "Statistics"
                )
            }
        },
        containerColor = Color.White
    ) { paddingValues ->

        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(horizontal = Spaces.m),
            verticalArrangement = Arrangement.spacedBy(space = Spaces.xs)
        ) {
            item {
                Spacer(modifier = Modifier.height(height = Sizes.m))
                ImagesCarousel(
                    imageCount = state.categories.size,
                    viewModel::onCategorySelected
                )
            }

            stickyHeader {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(Color.White)
                        .padding(vertical = Spaces.xs)
                ) {
                    SearchBar(
                        query = state.searchQuery,
                        onQueryChange = viewModel::onSearchQueryChanged
                    )
                }
            }

            items(state.products, key = { it.id }) { item ->
                ListItemCard(item)
            }

            item {
                Spacer(modifier = Modifier.height(height = Sizes.xl9))
            }
        }

        if (showBottomSheet) {
            ModalBottomSheet(
                onDismissRequest = { showBottomSheet = false }
            ) {
                StatisticsContent(state = state)
            }
        }
    }
}


