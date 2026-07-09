package com.demo.demoapicall.ui.mvi

import com.demo.demoapicall.ui.mvi.modle.LoginResponse

data class LoginState (var email: String="",
                       var password: String="",
                       val isLoading : Boolean=false,
                       val isLoggedIn: Boolean=false,
    val loginResponse : LoginResponse?=null,val isError: String?=null)
