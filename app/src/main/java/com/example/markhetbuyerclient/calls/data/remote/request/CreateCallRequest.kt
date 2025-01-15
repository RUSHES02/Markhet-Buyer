package com.example.markhetbuyerclient.calls.data.remote.request

import kotlinx.serialization.Serializable

@Serializable
data class CreateCallRequest(
    val cropId: String,
    val cropName: String,
    val fromId: String,
    val toId: String
)