package com.example.e_commerce.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.e_commerce.data.local.dao.*
import com.example.e_commerce.data.local.entities.*

@Database(
    entities = [
        UserEntity::class,
        ProductCartEntity::class,
        FavoriteProductEntity::class
    ],
    version = 1,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {

    abstract fun userDao(): UserDao
    abstract fun cartDao(): CartDao
    abstract fun favoriteDao(): FavoriteDao
}
