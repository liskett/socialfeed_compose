package com.example.prac4_4

sealed class AvatarState {
    object Loading : AvatarState()
    data class Success(val url: String) : AvatarState()
    object Error : AvatarState()
}

sealed class CommentsState {
    object Loading : CommentsState()
    data class Success(val comments: List<Comment>) : CommentsState()
    object Error : CommentsState()
}

data class Post(
    val id: Int,
    val userId: Int,
    val title: String,
    val body: String,
    val avatarUrl: String,
    val avatarState: AvatarState = AvatarState.Loading,
    val commentsState: CommentsState = CommentsState.Loading
)

data class Comment(
    val postId: Int,
    val id: Int,
    val name: String,
    val email: String,
    val body: String
)