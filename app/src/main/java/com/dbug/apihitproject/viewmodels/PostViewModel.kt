package com.dbug.apihitproject.viewmodels

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.dbug.apihitproject.models.Post
import com.dbug.apihitproject.repository.Repository
import com.dbug.apihitproject.retrofit.Resource
import kotlinx.coroutines.launch

class PostViewModel : ViewModel() {
    private val repository = Repository()

    private val _post = MutableLiveData<Resource<List<Post>>>()
    val post: LiveData<Resource<List<Post>>> get() = _post

    private val _createdPost = MutableLiveData<Resource<Post>>()
    val createdPost: LiveData<Resource<Post>> = _createdPost

    fun fetchPost() {
        viewModelScope.launch {

            _post.value = Resource.Loading()  //  Emit Loading state
            try {
                val response = repository.getPost()
                _post.value = Resource.Success(response)  //  Success

            } catch (e: Exception) {
                _post.value = Resource.Error(e.localizedMessage ?: "Unknown error")   //  Error
            }
        }
    }

    fun createPost(post: Post) {
        viewModelScope.launch {
            _createdPost.value = Resource.Loading()
            try {
                val response = repository.createPost(post)
                _createdPost.value = Resource.Success(response)
            } catch (e: Exception) {
                _createdPost.value = Resource.Error(e.localizedMessage ?: "Unknown error")
            }
        }
    }
}