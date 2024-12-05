package com.example.markhetbuyerclient.home.data.remote.dto

import kotlinx.serialization.Serializable

@Serializable
data class DataDto(
    val crops: List<CropDto>?,
    val priorityConfig: List<PriorityConfigDto>?
)