package com.example.markhetbuyerclient.authentication.presentation.state

import com.example.markhetbuyerclient.authentication.domain.modal.StreamToken

data class GetStreamTokenState(
	val loading: Boolean = false,
	val success: Boolean = false,
	val data: StreamToken? = StreamToken(),
)
