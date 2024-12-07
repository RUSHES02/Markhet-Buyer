package com.example.markhetbuyerclient.authentication.presentation.state

import com.example.markhetbuyerclient.authentication.presentation.modal.LoginUser

data class OnBoardUserState(
	val user: LoginUser = LoginUser(),
)
