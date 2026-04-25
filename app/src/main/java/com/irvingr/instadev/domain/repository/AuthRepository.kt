package com.irvingr.instadev.domain.repository

import com.irvingr.instadev.data.response.UserResponse
import com.irvingr.instadev.domain.entity.UserEntity

interface AuthRepository {
    fun doLogin(user:String, password: String): UserEntity

}