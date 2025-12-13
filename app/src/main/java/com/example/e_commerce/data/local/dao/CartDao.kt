package com.example.e_commerce.data.local.dao

import androidx.room.*
import com.example.e_commerce.data.local.entities.ProductCartEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface CartDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun addToCart(item: ProductCartEntity)

    @Query("SELECT * FROM cart")
    fun getCartItems(): Flow<List<ProductCartEntity>>

    @Query("DELETE FROM cart WHERE id = :id")
    suspend fun removeFromCart(id: Int)

    @Query("DELETE FROM cart")
    suspend fun clearCart()
}
