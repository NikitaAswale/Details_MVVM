package com.example.details_mvvm

import retrofit2.http.GET

interface APIService{

    @GET("posts/1")
    suspend fun getPosts1(): List<Posts1>
}