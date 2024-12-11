package com.example.markhetbuyerclient.profile.data.remote.dto

import kotlinx.serialization.Serializable

@Serializable
data class UserDto(
    val createdAt: String,
    val cropNames: List<String>,
    val deviceId: String,
    val district: String,
    val fcmToken: String,
    val id: String,
    val identity: String,
    val isVerified: Boolean,
    val language: String,
    val mobileNumber: String,
    val name: String,
    val pincode: String,
    val taluk: String,
    val updatedAt: String,
    val village: String
)