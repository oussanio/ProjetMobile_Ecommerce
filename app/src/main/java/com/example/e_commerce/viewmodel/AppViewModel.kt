package com.example.e_commerce.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.e_commerce.data.local.entities.ProductCartEntity
import com.example.e_commerce.data.local.entities.UserEntity
import com.example.e_commerce.data.remote.ApiProduct
import com.example.e_commerce.data.repository.AppRepository
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch


class AppViewModel(
    private val repository: AppRepository
) : ViewModel() {

    /* ===================== PRODUCTS ===================== */

    val products: StateFlow<List<ApiProduct>> =
        repository.products.stateIn(
            viewModelScope,
            SharingStarted.WhileSubscribed(5000),
            emptyList()
        )

    fun getProductById(id: Int): ApiProduct? =
        products.value.firstOrNull { it.id == id }

    /* ===================== CART ===================== */

    val cartItems: StateFlow<List<ProductCartEntity>> =
        repository.cartItems.stateIn(
            viewModelScope,
            SharingStarted.WhileSubscribed(5000),
            emptyList()
        )

    fun addToCart(product: ApiProduct) {
        viewModelScope.launch {
            repository.addToCart(product)
        }
    }

    /* ===================== USER ===================== */

    val currentUser: StateFlow<UserEntity?> =
        repository.getLoggedInUser().stateIn(
            viewModelScope,
            SharingStarted.WhileSubscribed(5000),
            null
        )

    fun signup(
        email: String,
        fullName: String?,
        onSuccess: () -> Unit
    ) {
        viewModelScope.launch {
            repository.signup(email, fullName)
            onSuccess()
        }
    }

    fun login(
        email: String,
        onSuccess: () -> Unit,
        onError: () -> Unit
    ) {
        viewModelScope.launch {
            val user = repository.login(email)
            if (user != null) onSuccess() else onError()
        }
    }

    fun logout(onDone: () -> Unit) {
        viewModelScope.launch {
            repository.logout()
            onDone()
        }
    }
}


/*class AppViewModel(
    private val repository: AppRepository
) : ViewModel() {

    /* ===================== PRODUCTS ===================== */

    val products: StateFlow<List<ApiProduct>> =
        repository.products.stateIn(
            viewModelScope,
            SharingStarted.WhileSubscribed(5000),
            emptyList()
        )

    fun getProductById(id: Int): ApiProduct? {
        return products.value.firstOrNull { it.id == id }
    }

    /* ===================== CART ===================== */

    val cartItems: StateFlow<List<ProductCartEntity>> =
        repository.cartItems.stateIn(
            viewModelScope,
            SharingStarted.WhileSubscribed(5000),
            emptyList()
        )

    fun addToCart(product: ApiProduct) {
        viewModelScope.launch {
            repository.addToCart(product)
        }
    }

    /* ===================== USER ===================== */

    val currentUser: StateFlow<UserEntity?> =
        repository.getLoggedInUser().stateIn(
            viewModelScope,
            SharingStarted.WhileSubscribed(5000),
            null
        )

    fun signup(
        email: String,
        fullName: String?,
        onSuccess: () -> Unit
    ) {
        viewModelScope.launch {
            repository.signup(email, fullName)
            onSuccess()
        }
    }

    fun login(
        email: String,
        onSuccess: () -> Unit,
        onError: () -> Unit
    ) {
        viewModelScope.launch {
            val user = repository.login(email)
            if (user != null) onSuccess() else onError()
        }
    }

    fun logout(onDone: () -> Unit) {
        viewModelScope.launch {
            repository.logout()
            onDone()
        }
    }
}*/
