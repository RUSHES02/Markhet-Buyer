package com.example.markhetbuyerclient.authentication.presentation.viewModel

sealed class AuthenticationAction {
	object Login : AuthenticationAction()
	object SignUp : AuthenticationAction()
}