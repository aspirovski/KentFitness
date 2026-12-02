package com.spirovski.kentapp.screens.register

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.spirovski.kentapp.data.AuthRepository
import com.spirovski.kentapp.data.RegisterRequest
import com.spirovski.kentapp.screens.login.AuthUiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class RegisterViewModel(private val repository: AuthRepository) : ViewModel() {

    private val _state = MutableStateFlow(AuthUiState())
    val state = _state.asStateFlow()

    fun register(
        firstName: String,
        lastName: String,
        phone: String,
        email: String,
        password: String,
        repeatPassword: String
    ) {

        val error = when {
            firstName.isBlank() && lastName.isBlank() && phone.isBlank() &&
                    email.isBlank() && password.isEmpty() -> "Please fill in all fields"
            firstName.isBlank() -> "First Name is missing"
            lastName.isBlank() -> "Last Name is missing"
            phone.isBlank() -> "Mobile Number is missing"
            email.isBlank() -> "Email is missing"
            password.isEmpty() -> "Password is missing"
            password != repeatPassword -> "Passwords do not match. Try again"
            else -> null

        }

        if (error != null) {
            _state.update { it.copy(error = error) }
            return
        }

        viewModelScope.launch {
            _state.update { it.copy(isLoading = true, error = null) }

            repository.register(
                RegisterRequest(
                    email = email.trim(),
                    password = password,
                    firstName = firstName.trim(),
                    lastName = lastName.trim(),
                    phone = phone.trim(),
                )
            )
                .onSuccess { _state.update { it.copy(isLoading = false, success = true) } }
                .onFailure { e -> _state.update { it.copy(isLoading = false, error = e.message) } }
        }

    }

    fun clearError() = _state.update { it.copy(error = null) }

}