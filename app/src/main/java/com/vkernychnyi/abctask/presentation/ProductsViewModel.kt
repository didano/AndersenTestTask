package com.vkernychnyi.abctask.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.vkernychnyi.abctask.domain.model.CharacterCount
import com.vkernychnyi.abctask.domain.model.Product
import com.vkernychnyi.abctask.domain.repository.ProductsRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.FlowPreview
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.debounce
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

private const val TOP_CHARACTERS_COUNT = 3
private const val STOP_TIMEOUT = 5000L
private const val DEBOUNCE_TIME = 300L

@OptIn(ExperimentalCoroutinesApi::class)
class ProductsViewModel(
    private val repository: ProductsRepository
) : ViewModel() {

    private val _searchQuery = MutableStateFlow("")
    private val _selectedCategoryId = MutableStateFlow(0)

    @OptIn(FlowPreview::class)
    val uiState: StateFlow<ProductUiState> = combine(
        _searchQuery.debounce(DEBOUNCE_TIME).distinctUntilChanged(),
        _selectedCategoryId
    ) { query, categoryId ->
        Pair(query, categoryId)
    }.flatMapLatest { (query, categoryId) ->
        repository.getProducts(query, categoryId).map { productsList ->
            val stats = withContext(Dispatchers.Default) {
                calculateStatistics(productsList)
            }

            ProductUiState(
                searchQuery = query,
                selectedCategoryId = categoryId,
                products = productsList,
                topCharactersFormatted = formatTopCharacters(stats),
            )
        }
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(STOP_TIMEOUT),
        initialValue = ProductUiState()
    )

    init {
        viewModelScope.launch {
            repository.populateDataIfNeeded()
        }
    }

    fun onSearchQueryChanged(newQuery: String) {
        _searchQuery.value = newQuery
    }

    fun onCategorySelected(index: Int) {
        _selectedCategoryId.value = index
    }

    private fun formatTopCharacters(stats: List<CharacterCount>): String {
        if (stats.isEmpty()) return ""

        return stats.mapIndexed { index, item ->
            "${index + 1}. '${item.character}' = ${item.count}"
        }.joinToString("\n")
    }

    private fun calculateStatistics(products: List<Product>): List<CharacterCount> {
        if (products.isEmpty()) return emptyList()

        return products.asSequence()
            .flatMap { sequenceOf(it.title, it.subtitle) }
            .flatMap { it.asSequence() }
            .filter { it.isLetter() }
            .map { it.lowercaseChar() }
            .groupingBy { it }
            .eachCount()
            .entries
            .sortedWith(
                compareByDescending<Map.Entry<Char, Int>> { it.value }
                    .thenBy { it.key }
            )
            .take(TOP_CHARACTERS_COUNT)
            .map { CharacterCount(it.key, it.value) }
            .toList()
    }
}