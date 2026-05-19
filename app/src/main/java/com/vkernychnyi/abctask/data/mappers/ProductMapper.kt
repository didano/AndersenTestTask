package com.vkernychnyi.abctask.data.mappers

import com.vkernychnyi.abctask.data.entities.ProductEntity
import com.vkernychnyi.abctask.domain.model.Product

internal fun ProductEntity.toDomain() = Product(
    id = this.id,
    title = this.title,
    subtitle = this.subtitle,
    imageUrl = this.imageUrl,
    categoryId = this.categoryId
)