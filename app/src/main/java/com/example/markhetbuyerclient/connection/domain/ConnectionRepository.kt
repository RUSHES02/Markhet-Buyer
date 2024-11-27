package com.example.markhetbuyerclient.connection.domain

import com.example.markhetbuyerclient.core.domain.util.NetworkError
import com.example.markhetbuyerclient.core.domain.util.Result

interface ConnectionRepository {

	suspend fun createChannel(
		type: ChannelType,
		name: String,
		members: List<String>
	): Result<Channel, NetworkError>
}