package com.irvingr.instadev.view.auth.register

import android.util.Patterns
import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update

class RegisterViewModel: ViewModel() {

    private val _uiState = MutableStateFlow(RegisterUiState())
    val uiState: StateFlow<RegisterUiState> = _uiState

    fun onChangeMode(){
        _uiState.update {
            it.copy(isPhoneMode = !it.isPhoneMode)
        }
    }
    fun onPhoneNumberChanged(phone: String){
        _uiState.update { state ->
            state.copy(phoneNumber = phone)
        }
        verifyPhoneNumber()
    }

    private fun verifyPhoneNumber(){
        val phoneNumberEnabled = isNumberValid(_uiState.value.phoneNumber)
        _uiState.update { state ->
            state.copy(isNextEnabled = phoneNumberEnabled)
        }
    }

    fun isNumberValid(phoneNumber: String) = phoneNumber.length == 10


}

data class RegisterUiState(
    val phoneNumber: String = "",
    val isNextEnabled: Boolean = false,
    val isPhoneMode:Boolean = true,
)