package com.vkernychnyi.abctask

import com.vkernychnyi.abctask.domain.model.Product
import com.vkernychnyi.abctask.presentation.ProductsViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch
import kotlinx.coroutines.test.UnconfinedTestDispatcher
import kotlinx.coroutines.test.advanceTimeBy
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class ProductsViewModelTest {

    private lateinit var viewModel: ProductsViewModel
    private lateinit var fakeRepository: FakeProductsRepository

    private val testDispatcher = UnconfinedTestDispatcher()

    @Before
    fun setup() {
        Dispatchers.setMain(testDispatcher)
        fakeRepository = FakeProductsRepository()
        viewModel = ProductsViewModel(fakeRepository)
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @Test
    fun `initial state contains all categories and empty products`() = runTest {
        val state = viewModel.uiState.value

        assertEquals(5, state.categories.size)
        assertEquals(0, state.selectedCategoryId)
    }

    @Test
    fun `when search query changes, products are filtered`() = runTest {
        val collectJob = launch(UnconfinedTestDispatcher()) {
            viewModel.uiState.collect {}
        }

        val mockProducts = listOf(
            Product(1, "Apple", "", "", 0),
            Product(2, "Other", "", "", 0),
        )
        fakeRepository.setMockData(mockProducts)

        viewModel.onSearchQueryChanged("Apple")

        assertEquals(1, viewModel.uiState.value.products.size)
        collectJob.cancel()
    }

    @Test
    fun `statistics correctly calculated in uiState`() = runTest {
        val mockProducts = listOf(
            Product(id = 1, title = "ab", subtitle = "c", imageUrl = "", categoryId = 0),
            Product(id = 2, title = "a", subtitle = "", imageUrl = "", categoryId = 0)
        )
        fakeRepository.setMockData(mockProducts)
        val finalState = viewModel.uiState.first {
            it.topCharactersFormatted.isNotEmpty()
        }

        val expectedString = "1. 'a' = 2\n2. 'b' = 1\n3. 'c' = 1"
        assertEquals(expectedString, finalState.topCharactersFormatted)
    }
}