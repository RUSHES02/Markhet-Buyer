package enp.oneroot.marketplace.authentication.domain

import enp.oneroot.marketplace.authentication.domain.modal.Auth
import enp.oneroot.marketplace.authentication.domain.modal.PincodeInfoList
import enp.oneroot.marketplace.authentication.domain.modal.SendOtp
import enp.oneroot.marketplace.authentication.domain.modal.StreamToken
import enp.oneroot.marketplace.core.domain.modal.Buyer
import enp.oneroot.marketplace.core.domain.util.NetworkError
import enp.oneroot.marketplace.core.domain.util.Result
import enp.oneroot.marketplace.home.domain.modal.Coordinates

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