package com.example.markhetbuyerclient.connection.presentation.state

import com.example.markhetbuyerclient.connection.domain.Channel

data class CreateChannelUserState(
	val loading: Boolean = false,
	val success: Boolean = false,
	val channel: Channel? = null,
)
