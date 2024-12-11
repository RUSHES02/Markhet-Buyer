package com.example.markhetbuyerclient.authentication.data.remote.request

import kotlinx.serialization.Serializable

@Serializable
data class SignUpRequest(
    val cropNames: List<String>,
    val deviceId: String,
    val district: String,
    val fcmToken: String,
    val identity: String,
    val language: String,
    val mobileNumber: String,
    val name: String,
    val pincode: String,
    val taluk: String,
    val village: String
)