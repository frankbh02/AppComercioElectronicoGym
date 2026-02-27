package com.example.appcomercioelectronicofrankblanco.viewModel

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

class RegisterScreenViewModel : ViewModel() {

    private val _email = MutableStateFlow("")
    val email: StateFlow<String> = _email

    private val _passwordVisible = MutableStateFlow(false)
    val passwordVisible : StateFlow<Boolean> = _passwordVisible

    private val _password = MutableStateFlow("")
    val password: StateFlow<String> = _password

    private val _confirmarpasswordVisible = MutableStateFlow(false)
    val confirmarpasswordVisible : StateFlow<Boolean> = _confirmarpasswordVisible

    private val _confirmarpassword = MutableStateFlow("")
    val confirmarpassword: StateFlow<String> = _confirmarpassword



    fun setEmail(email: String) {
        _email.value = email
    }

    fun setPassword(password: String) {
        _password.value = password
    }

    fun setConfirmarPassword(confirmarpassword: String) {
        _confirmarpassword.value = confirmarpassword
    }
}