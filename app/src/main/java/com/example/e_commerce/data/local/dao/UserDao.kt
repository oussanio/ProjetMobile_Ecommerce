package com.example.e_commerce.data.local.dao

import androidx.room.*
import com.example.e_commerce.data.local.entities.UserEntity
import kotlinx.coroutines.flow.Flow


@Dao
interface UserDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun saveUser(user: UserEntity)

    @Query("SELECT * FROM user WHERE email = :email LIMIT 1")
    suspend fun getUserByEmail(email: String): UserEntity?

    // ✅ ONLY logged-in user
    @Query("SELECT * FROM user WHERE isLoggedIn = 1 LIMIT 1")
    fun getLoggedInUser(): Flow<UserEntity?>

    // ✅ logout all users
    @Query("UPDATE user SET isLoggedIn = 0")
    suspend fun logout()
}

