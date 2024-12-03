package com.example.markhetbuyerclient.home.data.remote.dto

import kotlinx.serialization.Serializable

@Serializable
data class PriorityConfigDto(
    val base: Int,
    val crop: String,
    val id: String,
    val key: String,
    val multiplier: Int,
    val score: Int
)