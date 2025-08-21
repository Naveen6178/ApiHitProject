package com.dbug.apihitproject.repository

import com.dbug.apihitproject.models.Post
import com.dbug.apihitproject.retrofit.RetrofitInstance

class Repository {
    suspend fun getPost() = RetrofitInstance.api.getPost()

    suspend fun createPost(post: Post) = RetrofitInstance.api.createPost(post)

}