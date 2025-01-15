package com.example.markhetbuyerclient.calls.presentation.state

import com.example.markhetbuyerclient.calls.domain.modal.Call
import com.example.markhetbuyerclient.home.domain.modal.Crop


data class CreateCallState(
	val loading: Boolean = false,
	val success: Boolean = false,
	val data: Call<out Crop> = Call()
)
