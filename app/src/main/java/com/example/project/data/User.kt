package com.example.project.data

data class User(
    val login: String,
    val id: Int,
    val avatar_url: String,
    val name: String? = null,
    val company: String? = null,
    val blog: String? = null,
    val location: String? = null,
    val bio: String? = null,
    val public_repos: Int? = null,
    val followers: Int? = null,
    val following: Int? = null,
    val html_url: String? = null
)

data class UserResponse(
    val items: List<User>
)
