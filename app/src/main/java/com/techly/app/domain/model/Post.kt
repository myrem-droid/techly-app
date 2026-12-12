package com.techly.app.domain.model

data class Post(
    val id: String,
    val author: String,
    val handle: String,
    val category: String,
    val message: String,
    val likes: Int,
    val comments: Int,
    val mediaType: MediaType = MediaType.NONE
)

enum class MediaType { NONE, IMAGE, VIDEO }
