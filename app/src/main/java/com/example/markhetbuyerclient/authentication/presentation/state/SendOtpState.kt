package com.example.markhetbuyerclient.authentication.presentation.state

import com.example.markhetbuyerclient.authentication.domain.SendOtp

data class SendOtpState(
	val loading: Boolean = false,
	val data: SendOtp = SendOtp(),
	val success: Boolean = false
)
