package com.demo.demoapicall.ui.mvi
sealed class LoginIntent {
    data class OnEmailChange(val email: String): LoginIntent()
    data class OnPasswordChange(val password: String): LoginIntent()
    object LoginClick : LoginIntent()
}