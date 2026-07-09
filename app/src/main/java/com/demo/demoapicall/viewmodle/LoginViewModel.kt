package com.demo.demoapicall.viewmodle

import androidx.core.util.PatternsCompat
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.demo.demoapicall.ui.mvi.LoginEffect
import com.demo.demoapicall.ui.mvi.LoginIntent
import com.demo.demoapicall.ui.mvi.LoginState
import com.demo.demoapicall.ui.mvi.modle.LoginResponse
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class LoginViewModel @Inject constructor() : ViewModel() {

    private val _loginState = MutableStateFlow(LoginState())
    val loginState = _loginState.asStateFlow()

    private val _loginEffect = MutableSharedFlow<LoginEffect>()
    val loginEffect = _loginEffect.asSharedFlow()


    fun processIntent(loginIntent: LoginIntent) {

        when (loginIntent) {

            is LoginIntent.OnEmailChange -> {
                _loginState.update {
                    it.copy(email = loginIntent.email)
                }

            }

            is LoginIntent.OnPasswordChange -> {

                _loginState.update {
                    it.copy(password = loginIntent.password)
                }
            }

            is LoginIntent.LoginClick -> {
                if (isValid()) {
                    _loginState.update {
                        it.copy(isLoading = true, isError = null)
                    }
                   viewModelScope.launch {
                       delay(5000)
                       _loginState.update {
                           it.copy(isLoading = false, loginResponse = LoginResponse("This is a success token."), isError = null)
                       }
                   }
                }

            }


        }

    }

    fun CharSequence?.isValidEmail(): Boolean {
        return !isNullOrEmpty() && PatternsCompat.EMAIL_ADDRESS.matcher(this).matches()
    }

    fun isValid(): Boolean {

        val email = loginState.value.email
        val password = loginState.value.password
        if (email.isEmpty()) {
            sendEffect("Please enter email")
            return false
        } else if (password.isEmpty()) {
            sendEffect("Please enter password")
            return false
        } else if (!email.isValidEmail()) {
            sendEffect("Invalid email")
            return false
        } else if (password.length<4) {
            sendEffect("Password should be minimum 4 character")
            return false
        }
        return true
    }


    fun sendEffect(msg: String) {
        viewModelScope.launch {
            _loginEffect.emit(LoginEffect.ShowToast(msg))
        }
    }
}