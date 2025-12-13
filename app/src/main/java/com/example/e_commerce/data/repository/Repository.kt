package com.example.e_commerce.data.repository

import com.example.e_commerce.data.local.dao.CartDao
import com.example.e_commerce.data.local.dao.UserDao
import com.example.e_commerce.data.local.entities.ProductCartEntity
import com.example.e_commerce.data.local.entities.UserEntity
import com.example.e_commerce.data.remote.ApiProduct
import com.example.e_commerce.data.remote.ProductApiService
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow


class AppRepository(
    private val userDao: UserDao,
    private val cartDao: CartDao,
    private val api: ProductApiService
) {

    /* ===================== API ===================== */

    val products: Flow<List<ApiProduct>> = flow {
        val response = api.getProducts()
        emit(response.body() ?: emptyList())
    }

    /* ===================== USER ===================== */

    fun getLoggedInUser(): Flow<UserEntity?> =
        userDao.getLoggedInUser()

    suspend fun signup(email: String, fullName: String?) {
        // logout previous users
        userDao.logout()

        userDao.saveUser(
            UserEntity(
                email = email,
                fullName = fullName,
                isLoggedIn = true
            )
        )
    }

    suspend fun login(email: String): UserEntity? {
        val user = userDao.getUserByEmail(email)
        return if (user != null) {
            userDao.logout()
            userDao.saveUser(user.copy(isLoggedIn = true))
            user
        } else {
            null
        }
    }

    suspend fun logout() {
        userDao.logout()

    }

    /* ===================== CART ===================== */

    val cartItems: Flow<List<ProductCartEntity>> =
        cartDao.getCartItems()

    suspend fun addToCart(product: ApiProduct) {
        cartDao.addToCart(
            ProductCartEntity(
                productId = product.id.toString(),
                productName = product.title,
                price = product.price,
                quantity = 1,
                imageUrl = product.image
            )
        )
    }
}


/*class AppRepository(
    private val userDao: UserDao,
    private val cartDao: CartDao,
    private val api: ProductApiService
) {

    /* ===================== API ===================== */

    val products: Flow<List<ApiProduct>> = flow {
        val response = api.getProducts()
        if (response.isSuccessful) {
            emit(response.body() ?: emptyList())
        } else {
            emit(emptyList())
        }
    }

    /* ===================== USER ===================== */

    fun getLoggedInUser(): Flow<UserEntity?> =
        userDao.getLoggedInUser()

    suspend fun signup(email: String, fullName: String?) {
        userDao.saveUser(
            UserEntity(
                email = email,
                fullName = fullName,
                isLoggedIn = true
            )
        )
    }

    suspend fun login(email: String): UserEntity? {
        val user = userDao.getUserByEmail(email)
        if (user != null) {
            userDao.saveUser(user.copy(isLoggedIn = true))
        }
        return user
    }

    suspend fun logout() {
        userDao.logout()
        cartDao.clearCart()
    }

    /* ===================== CART ===================== */

    val cartItems: Flow<List<ProductCartEntity>> =
        cartDao.getCartItems()

    suspend fun addToCart(product: ApiProduct) {
        cartDao.addToCart(
            ProductCartEntity(
                productId = product.id.toString(),
                productName = product.title,
                price = product.price,
                quantity = 1
            )
        )
    }
}*/









