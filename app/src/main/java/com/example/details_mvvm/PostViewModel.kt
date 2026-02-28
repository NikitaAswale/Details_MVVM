package com.example.details_mvvm

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch


class PostViewModel : ViewModel() {
    private val repository = Repository()

    private val _posts1 = MutableStateFlow<List<Posts1>>(emptyList())
    val posts1: StateFlow<List<Posts1>> = _posts1

    init {
        fetchPosts()
    }

    fun fetchPosts() {
        viewModelScope.launch {
            _posts1.value = repository.getPosts1()
        }
    }
}
