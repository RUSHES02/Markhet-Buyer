package com.example.markhetbuyerclient.authentication.domain

import com.example.markhetbuyerclient.authentication.domain.modal.Auth
import com.example.markhetbuyerclient.authentication.domain.modal.PincodeInfoList
import com.example.markhetbuyerclient.authentication.domain.modal.SendOtp
import com.example.markhetbuyerclient.authentication.domain.modal.StreamToken
import com.example.markhetbuyerclient.core.domain.modal.Buyer
import com.example.markhetbuyerclient.core.domain.util.NetworkError
import com.example.markhetbuyerclient.core.domain.util.Result
import com.example.markhetbuyerclient.home.domain.modal.Coordinates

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
	): Result<PincodeInfoList, NetworkError>
	
	suspend fun updateFcmToken(buyerId: String, fcmToken: String): Result<Unit, NetworkError>
	
	suspend fun getCoordinates(address: String): Result<Coordinates, NetworkError>
	
	suspend fun getStreamToken(): Result<StreamToken, NetworkError>
	
	suspend fun saveUser(buyer: Buyer)
}