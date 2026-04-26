package com.irvingr.instadev.data.datasource.api

import com.irvingr.instadev.data.response.UserResponse
import retrofit2.http.GET

interface ApiService {
    @GET("doLogin/.json")
    suspend fun doLogin(): List<UserResponse>
}