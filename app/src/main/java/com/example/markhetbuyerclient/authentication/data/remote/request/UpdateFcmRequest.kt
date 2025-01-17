package com.example.markhetbuyerclient.authentication.data.remote.request

import kotlinx.serialization.Serializable

@Serializable
data class UpdateFcmRequest(
	val fcmToken: String
)
