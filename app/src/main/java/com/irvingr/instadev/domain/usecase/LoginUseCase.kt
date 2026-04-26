package com.irvingr.instadev.domain.usecase


import com.irvingr.instadev.domain.repository.AuthRepository
import javax.inject.Inject

class LoginUseCase @Inject constructor(authRepository: AuthRepository) {
    operator fun invoke(user: String, password: String){
        if (user.contains("@hotmail.com"))
            return
    }
    val response = authRepository.doLogin()

}