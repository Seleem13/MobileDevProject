package com.example.project.data

import UserResponse
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

interface GitHubApi {
    @GET("search/users")
    suspend fun searchUsers(
        @Query("q") query: String,
        @Query("page") page: Int = 1
    ): UserResponse

    @GET("users/{username}")
    suspend fun getUserDetails(
        @Path("username") username: String
    ): User

}
