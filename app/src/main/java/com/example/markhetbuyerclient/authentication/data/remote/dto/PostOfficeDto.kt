package com.example.markhetbuyerclient.authentication.data.remote.dto

import kotlinx.serialization.Serializable

@Serializable
data class PostOfficeDto(
    val Block: String,
    val BranchType: String,
    val Circle: String,
    val Country: String,
    val DeliveryStatus: String,
    val Description: String?,
    val District: String,
    val Division: String,
    val Name: String,
    val Pincode: String,
    val Region: String,
    val State: String
)