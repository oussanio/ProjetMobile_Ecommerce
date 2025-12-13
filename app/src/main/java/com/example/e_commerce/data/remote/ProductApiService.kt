package com.example.e_commerce.data.remote


import retrofit2.Response
import retrofit2.http.GET

interface ProductApiService {

    @GET("products")
    suspend fun getProducts(): Response<List<ApiProduct>>
}
