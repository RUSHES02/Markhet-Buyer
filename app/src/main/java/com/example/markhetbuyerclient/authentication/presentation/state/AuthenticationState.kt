package com.example.markhetbuyerclient.authentication.presentation.state

import com.example.markhetbuyerclient.authentication.domain.modal.Auth

data class AuthenticationState (
	val loading: Boolean = false,
	val auth: Auth = Auth(),
	val state: Int = 0,
	val success: Boolean = false
)