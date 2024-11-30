package com.example.markhetbuyerclient.authentication.domain

import com.example.markhetbuyerclient.core.domain.util.NetworkError
import com.example.markhetbuyerclient.core.domain.util.Result

interface AuthenticationRepository {
	
	suspend fun sendOtp(
		mobileNumber: String
	): Result<SendOtp, NetworkError>
	
	suspend fun loginUser(
		mobileNumber: String, 
		otp: String,
		deviceId: String
	): Result<Auth, NetworkError>
	
	suspend fun signUpUser(
		deviceId: String,
		district: String,
		fcmToken: String,
		identity: String,
		language: String,
		mobileNumber: String,
		name: String,
		taluk: String,
		village: String,
		pincode: String,
		crops: List<String>
	): Result<Auth, NetworkError>
	
	suspend fun getPincodeInfo(
		pincode: String
	): Result<BuyerLocation, NetworkError>
	
	suspend fun getStreamToken(): Result<StreamToken, NetworkError>
}