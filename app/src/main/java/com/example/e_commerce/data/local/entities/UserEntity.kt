package com.example.e_commerce.data.local.entities

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "user")
data class UserEntity(
    @PrimaryKey val email: String,
    val fullName: String?,
    val isLoggedIn: Boolean = false
)

