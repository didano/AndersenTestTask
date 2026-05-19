package com.vkernychnyi.abctask

import com.vkernychnyi.abctask.data.entities.ProductEntity
import com.vkernychnyi.abctask.data.mappers.toDomain
import junit.framework.TestCase.assertEquals
import org.junit.Test

class ProductMapperTest {
    @Test
    fun `map ProductEntity to Product successfully`() {
        val entity = ProductEntity(
            id = 1,
            title = "Test Phone",
            subtitle = "Description",
            imageUrl = "url",
            categoryId = 0
        )

        val domain = entity.toDomain()

        assertEquals(entity.id, domain.id)
        assertEquals(entity.title, domain.title)
        assertEquals(entity.categoryId, domain.categoryId)
    }
}