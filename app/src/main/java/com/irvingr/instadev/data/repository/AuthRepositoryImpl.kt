package com.irvingr.instadev.data.repository

import com.irvingr.instadev.data.datasource.api.ApiService
import com.irvingr.instadev.data.response.UserResponse
import com.irvingr.instadev.data.response.toDomain
import com.irvingr.instadev.domain.entity.UserEntity
import com.irvingr.instadev.domain.repository.AuthRepository
import javax.inject.Inject

class AuthRepositoryImpl @Inject constructor(val api: ApiService): AuthRepository {
    override fun doLogin(user: String, password: String): UserEntity {
        val userResponse: UserResponse = UserResponse("", "", "", 10, listOf(""), 0)
        return userResponse.toDomain()
    }

}