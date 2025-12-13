package com.example.e_commerce.data.local.entities

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "favorites")
data class FavoriteProductEntity(
    @PrimaryKey val productId: String,
    val name: String,
    val price: Double
)
