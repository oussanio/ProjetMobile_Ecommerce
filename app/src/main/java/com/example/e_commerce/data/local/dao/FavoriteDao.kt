package com.example.e_commerce.data.local.dao

import androidx.room.*
import com.example.e_commerce.data.local.entities.FavoriteProductEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface FavoriteDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun addFavorite(product: FavoriteProductEntity)

    @Query("SELECT * FROM favorites")
    fun getFavorites(): Flow<List<FavoriteProductEntity>>

    @Query("DELETE FROM favorites WHERE productId = :productId")
    suspend fun removeFavorite(productId: String)
}

