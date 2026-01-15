package com.example.account.presentation.login

interface LoginActions {
    data object OnLoginButtonClick: LoginActions
    data class OnForgotPasswordButtonClick(val email: String) : LoginActions
}