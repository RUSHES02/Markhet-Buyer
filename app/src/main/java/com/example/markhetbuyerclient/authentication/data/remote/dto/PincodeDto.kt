package com.example.markhetbuyerclient.authentication.data.remote.dto

import kotlinx.serialization.Serializable

@Serializable
data class PincodeDto(
    val district: String,
    val id: String,
    val officeName: String,
    val pincode: String,
    val state: String,
    val taluk: String,
    val village: String
)