package com.example

import kotlinx.serialization.Serializable

@Serializable
data class Post(
    val id: Int = 0,
    val title: String,
    val content: String
)
