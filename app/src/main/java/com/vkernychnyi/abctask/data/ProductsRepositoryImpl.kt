package com.vkernychnyi.abctask.data

import com.vkernychnyi.abctask.data.database.ProductsDao
import com.vkernychnyi.abctask.data.entities.ProductEntity
import com.vkernychnyi.abctask.data.mappers.toDomain
import com.vkernychnyi.abctask.domain.model.Product
import com.vkernychnyi.abctask.domain.repository.ProductsRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private const val CATEGORY_COUNT = 5
private const val ITEMS_PER_CATEGORY = 10

internal class ProductsRepositoryImpl(
    private val dao: ProductsDao
) : ProductsRepository {

    private val mockTitles = listOf(
        "Smartphone Alpha",
        "Laptop Pro",
        "Wireless Earbuds",
        "Smart Watch",
        "Tablet Air"
    )
    private val mockSubtitles = listOf(
        "High-end mobile device",
        "Powerful workstation",
        "Noise cancelling audio",
        "Fitness tracker",
        "Portable media center"
    )

    override fun getProducts(query: String, categoryId: Int): Flow<List<Product>> {
        return dao.searchByCategoryAndQuery(query, categoryId).map { list ->
            list.map { it.toDomain() }
        }
    }

    override suspend fun populateDataIfNeeded() {
        if (dao.getCount() == 0) {
            val initialData = mutableListOf<ProductEntity>()

            for (categoryIndex in 0 until CATEGORY_COUNT) {
                for (itemIndex in 1..ITEMS_PER_CATEGORY) {
                    val title = "${mockTitles[itemIndex % mockTitles.size]} #$itemIndex"
                    val subtitle = mockSubtitles[categoryIndex % mockSubtitles.size] +
                            " for daily use"
                    initialData.add(
                        ProductEntity(
                            title = title,
                            subtitle = subtitle,
                            imageUrl = "https://picsum.photos/seed/" +
                                    "${categoryIndex}_${itemIndex}/200/200",
                            categoryId = categoryIndex
                        )
                    )
                }
            }
            dao.insertAll(initialData)
        }
    }
}