package com.example.prac4_4

import android.content.Context
import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.*
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class SocialFeedViewModel : ViewModel() {
    private val _posts = MutableStateFlow<List<Post>>(emptyList())
    val posts: StateFlow<List<Post>> = _posts.asStateFlow()

    private val _isLoading = MutableStateFlow(true)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()

    private var loadJob: Job? = null
    private lateinit var repository: SocialFeedRepository

    fun init(context: Context) {
        repository = SocialFeedRepository(context)
    }

    fun loadPosts() {
        loadJob?.cancel()
        loadJob = viewModelScope.launch {
            _isLoading.value = true
            _posts.value = emptyList()

            try {
                val postsList = repository.loadPosts()

                postsList.forEachIndexed { index, post ->
                    val currentList = _posts.value.toMutableList()
                    currentList.add(post)
                    _posts.value = currentList

                    launch {
                        val avatarDeferred = async { repository.loadAvatar(post.avatarUrl) }
                        val commentsDeferred = async { repository.loadCommentsForPost(post.id) }

                        val avatar = avatarDeferred.await()
                        val comments = commentsDeferred.await()

                        val updatedPost = post.copy(
                            avatarState = avatar,
                            commentsState = comments
                        )

                        val updatedList = _posts.value.toMutableList()
                        updatedList[index] = updatedPost
                        _posts.value = updatedList
                    }
                }
            } catch (e: Exception) {
                Log.d("rrr",e.toString())
            } finally {
                _isLoading.value = false
            }
        }
    }

    fun refresh() {
        loadPosts()
    }
}