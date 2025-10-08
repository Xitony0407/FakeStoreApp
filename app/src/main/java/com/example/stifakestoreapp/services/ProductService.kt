package com.example.stifakestoreapp.services

import com.example.stifakestoreapp.models.Product
import retrofit2.http.GET
import retrofit2.http.Path

interface ProductService {

    @GET("products")
    suspend fun getAllProducts() : List<Product> //RETORNA UN ALISTA O ARREGLO DE PRODUCTOS

    @GET("products/{id}")
    suspend fun getProductById(@Path("id") id: Int) : Product //RETORNA UN SOLO
}