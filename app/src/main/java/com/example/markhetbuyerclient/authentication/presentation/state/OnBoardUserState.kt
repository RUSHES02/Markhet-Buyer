package com.example.markhetbuyerclient.authentication.presentation.state

import com.example.markhetbuyerclient.authentication.presentation.modals.LoginUser

data class OnBoardUserState(
	val user: LoginUser = LoginUser(),
)
