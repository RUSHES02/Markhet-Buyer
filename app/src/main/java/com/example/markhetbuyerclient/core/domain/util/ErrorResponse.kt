package com.example.markhetbuyerclient.core.domain.util

import kotlinx.serialization.Serializable

@Serializable
data class ErrorResponse(
    val error: String,
    val message: String,
    val path: String,
    val statusCode: Int,
    val timestamp: String
): Error