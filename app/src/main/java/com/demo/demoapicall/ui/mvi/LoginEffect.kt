package com.demo.demoapicall.ui.mvi

sealed class LoginEffect {


    data class ShowToast(val msg: String?=null): LoginEffect()

}