package com.example.markhetbuyerclient.connection.presentation.state

data class CallConnectState(
	val name: String= "",
	val isConnected: Boolean = false,
	val errorMessage: String? = null

)
