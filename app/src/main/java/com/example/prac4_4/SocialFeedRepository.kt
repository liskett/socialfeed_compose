package com.example.prac4_4

import android.content.Context
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.withContext
import kotlin.random.Random

class SocialFeedRepository(private val context: Context) {
    private val gson = Gson()

    suspend fun loadPosts(): List<Post> = withContext(Dispatchers.IO) {
        delay(400)
        val json = context.assets.open("social_posts.json").bufferedReader().use { it.readText() }
        val type = object : TypeToken<List<Post>>() {}.type
        val posts: List<Post> = gson.fromJson(json, type)
        posts.map {
            it.copy(
                avatarState = AvatarState.Loading,
                commentsState = CommentsState.Loading
            )
        }
    }

    suspend fun loadCommentsForPost(postId: Int): CommentsState = withContext(Dispatchers.IO) {
        val randomDelay = Random.nextLong(500, 2500)
        delay(randomDelay)

        val hasError = Random.nextInt(1, 101) <= 20
        if (hasError) {
            return@withContext CommentsState.Error
        }

        try {
            val json = context.assets.open("comments.json").bufferedReader().use { it.readText() }
            val type = object : TypeToken<List<Comment>>() {}.type
            val allComments: List<Comment> = gson.fromJson(json, type)
            CommentsState.Success(allComments.filter { it.postId == postId })
        } catch (e: Exception) {
            CommentsState.Error
        }
    }

    suspend fun loadAvatar(url: String): AvatarState = withContext(Dispatchers.IO) {
        val randomDelay = Random.nextLong(500, 2000)
        delay(randomDelay)

        val hasError = Random.nextInt(1, 101) <= 10
        if (hasError) {
            return@withContext AvatarState.Error
        }

        try {
            AvatarState.Success(url)
        } catch (e: Exception) {
            AvatarState.Error
        }
    }
}