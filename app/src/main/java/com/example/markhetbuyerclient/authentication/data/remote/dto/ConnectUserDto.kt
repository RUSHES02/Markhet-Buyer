package com.example.markhetbuyerclient.authentication.data.remote.dto

import io.getstream.video.android.model.User

data class ConnectUserDto(
	val user: User,
	val connectionId: String
)
