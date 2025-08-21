package com.dbug.apihitproject.retrofit

import com.dbug.apihitproject.models.Post
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST

interface ApiService {

    @GET("posts")
    suspend fun getPost(): List<Post> // get api

    @POST("posts")
    suspend fun createPost(@Body post : Post) : Post // post api

}