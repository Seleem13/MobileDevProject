package com.example.project.data

import UserResponse

class UserRepository {
    private val api = RetrofitInstance.api

    suspend fun searchUsers(query: String, page: Int = 1): UserResponse {
        return api.searchUsers(query, page)
    }

    suspend fun getUserDetails(username: String): User {
        return api.getUserDetails(username)
    }
}
