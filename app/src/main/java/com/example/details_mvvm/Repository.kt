package com.example.details_mvvm

class Repository {
    private val repository = RetrofitInstance.api

    suspend fun getPosts1(): List<Posts1>{
        return try {
            repository.getPosts1()
        }catch (e: Exception) {
            emptyList()
        }
    }
}