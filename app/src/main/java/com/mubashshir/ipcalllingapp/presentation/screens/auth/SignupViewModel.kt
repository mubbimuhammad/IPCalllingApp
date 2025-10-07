package com.mubashshir.ipcalllingapp.presentation.screens.auth

import AuthRepository
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.mubashshir.ipcalllingapp.data.model.RegisterRequest
import com.mubashshir.ipcalllingapp.utils.Resource
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class SignupViewModel @Inject constructor(
    private val authRepository: AuthRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(SignupUiState())
    val uiState: StateFlow<SignupUiState> = _uiState.asStateFlow()

    fun registerUser(
        fullName: String,
        userName: String,
        email: String,
        phone: String,
        password: String,
        confirmPassword: String
    ) {
        // Validation
        if (fullName.isEmpty() || userName.isEmpty() || email.isEmpty() || password.isEmpty()) {
            _uiState.update { it.copy(error = "All fields are required") }
            return
        }

        if (password != confirmPassword) {
            _uiState.update { it.copy(error = "Passwords do not match") }
            return
        }

        if (password.length < 6) {
            _uiState.update { it.copy(error = "Password must be at least 6 characters") }
            return
        }

        viewModelScope.launch {
            authRepository.registerUser(
                RegisterRequest(
                    fullName = fullName,
                    userName = userName,
                    email = email,
                    phone = phone.ifEmpty { "9516122011" }, // Default phone if not provided
                    password = password,
                    confirmPassword = confirmPassword
                )
            ).collect { resource ->
                when (resource) {
                    is Resource.Loading<*> -> {
                        _uiState.update { it.copy(isLoading = true, error = null) }
                    }
                    is Resource.Success<*> -> {
                        _uiState.update {
                            it.copy(
                                isLoading = false,
                                isRegistered = true,
                                userEmail = email,
                                error = null
                            )
                        }
                    }
                    is Resource.Error<*> -> {
                        _uiState.update {
                            it.copy(
                                isLoading = false,
                                error = resource.message
                            )
                        }
                    }
                }
            }
        }
    }
}

data class SignupUiState(
    val isLoading: Boolean = false,
    val isRegistered: Boolean = false,
    val userEmail: String = "",
    val error: String? = null
)