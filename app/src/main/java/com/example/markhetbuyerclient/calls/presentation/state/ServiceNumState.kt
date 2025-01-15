package com.example.markhetbuyerclient.calls.presentation.state

data class ServiceNumState(
	val loading: Boolean = false,
	val success: Boolean = false,
	val data: String = "",
)
