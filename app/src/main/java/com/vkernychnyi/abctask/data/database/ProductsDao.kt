package com.vkernychnyi.abctask.data.database

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.vkernychnyi.abctask.data.entities.ProductEntity
import kotlinx.coroutines.flow.Flow

@Dao
internal interface ProductsDao {
    @Query(
        """
    SELECT * FROM products 
    WHERE categoryId = :categoryId 
    AND (title LIKE '%' || :query || '%' COLLATE NOCASE 
         OR subtitle LIKE '%' || :query || '%' COLLATE NOCASE)
"""
    )
    fun searchByCategoryAndQuery(query: String, categoryId: Int): Flow<List<ProductEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(products: List<ProductEntity>)

    @Query("SELECT COUNT(id) FROM products")
    suspend fun getCount(): Int
}