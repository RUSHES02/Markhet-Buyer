package enp.oneroot.marketplace.authentication.data.remote.networking

import android.util.Log
import enp.oneroot.marketplace.authentication.data.remote.dto.AuthenticateDto
import enp.oneroot.marketplace.authentication.data.remote.dto.GetCoordinatesDto
import enp.oneroot.marketplace.authentication.data.remote.dto.GetStreamTokenDto
import enp.oneroot.marketplace.authentication.data.remote.dto.PinCodeResponseDto
import enp.oneroot.marketplace.authentication.data.remote.dto.RefreshTokenDto
import enp.oneroot.marketplace.authentication.data.remote.dto.SendOtpDto
import enp.oneroot.marketplace.authentication.data.remote.mapper.toAuth
import enp.oneroot.marketplace.authentication.data.remote.mapper.toCoordinates
import enp.oneroot.marketplace.authentication.data.remote.mapper.toPinCodeResponse
import enp.oneroot.marketplace.authentication.data.remote.mapper.toRefreshToken
import enp.oneroot.marketplace.authentication.data.remote.mapper.toSendOtp
import enp.oneroot.marketplace.authentication.data.remote.mapper.toStreamToken
import enp.oneroot.marketplace.authentication.data.remote.request.LoginRequest
import enp.oneroot.marketplace.authentication.data.remote.request.RefreshTokenRequest
import enp.oneroot.marketplace.authentication.data.remote.request.SendOtpRequest
import enp.oneroot.marketplace.authentication.data.remote.request.SignUpRequest
import enp.oneroot.marketplace.authentication.data.remote.request.UpdateFcmRequest
import enp.oneroot.marketplace.authentication.domain.modal.Auth
import enp.oneroot.marketplace.authentication.domain.modal.PincodeInfoList
import enp.oneroot.marketplace.authentication.domain.modal.RefreshToken
import enp.oneroot.marketplace.authentication.domain.modal.SendOtp
import enp.oneroot.marketplace.authentication.domain.modal.StreamToken
import enp.oneroot.marketplace.core.data.networking.constructUrl
import enp.oneroot.marketplace.core.data.networking.safeCall
import enp.oneroot.marketplace.core.domain.util.NetworkError
import enp.oneroot.marketplace.core.domain.util.Result
import enp.oneroot.marketplace.core.domain.util.map
import enp.oneroot.marketplace.home.domain.modal.Coordinates
import io.ktor.client.HttpClient
import io.ktor.client.request.get
import io.ktor.client.request.headers
import io.ktor.client.request.parameter
import io.ktor.client.request.patch
import io.ktor.client.request.post
import io.ktor.client.request.setBody
import io.ktor.http.ContentType
import io.ktor.http.contentType

class AuthDataSource(
	private val httpClient: HttpClient
) {
	val TAG = "AuthDataSource"
	suspend fun sendOtp(request: SendOtpRequest): Result<SendOtp, NetworkError> {
		Log.d(TAG, "sendOptRequest: ${request}")
		return safeCall<SendOtpDto> {
			httpClient.post(
				urlString = constructUrl("/otp/send")
			) {
				setBody(request)
				contentType(ContentType.Application.Json)
			}
		}.map { it.toSendOtp() }
	}
	
	suspend fun loginUser(request: LoginRequest): Result<Auth, NetworkError> {
		return safeCall<AuthenticateDto> {
			httpClient.post(
				urlString = constructUrl("/auth/login")
			){
				setBody(request)
				contentType(ContentType.Application.Json)
			}
		}.map { it.toAuth() }
	}
	
	suspend fun getPincodeInfo(pincode: String, language: String): Result<PincodeInfoList, NetworkError> {
		return safeCall<PinCodeResponseDto> {
			httpClient.get(
				urlString = constructUrl("/locations/$pincode")
			){
				headers{
					append("Accept-Language", language)
				}
			}
		}.map { it.toPinCodeResponse() }
	}
	
	suspend fun signUpUser(request: SignUpRequest): Result<Auth, NetworkError> {
		return safeCall<AuthenticateDto> {
			httpClient.post(
				urlString = constructUrl("/auth/signup")
			){
				setBody(request)
				contentType(ContentType.Application.Json)
			}
		}.map { it.toAuth() }
	}
	
	suspend fun refreshToken(request: RefreshTokenRequest): Result<RefreshToken, NetworkError> {
		return safeCall<RefreshTokenDto> {
			httpClient.post(
				urlString = constructUrl("/auth/refresh")
			){
				setBody(request)
				contentType(ContentType.Application.Json)
			}
		}.map { it.toRefreshToken() }
	}
	
	suspend fun getCoordinates(address: String): Result<Coordinates, NetworkError>{
		return safeCall<GetCoordinatesDto> {
			httpClient.get(
				urlString = constructUrl("/locations/coordinates")
			){
				parameter("address", address)
			}
		}.map { it.toCoordinates() }
	}
	suspend fun getSteamToken(): Result<StreamToken, NetworkError>{
		return safeCall<GetStreamTokenDto> {
			httpClient.get(
				urlString = constructUrl("/users/get-stream/token")
			)
		}.map { it.toStreamToken() }
	}
	
	suspend fun updateFcmToken(id: String, request: UpdateFcmRequest): Result<Unit, NetworkError> {
		return safeCall {
			httpClient.patch(
				urlString = constructUrl("/users/$id/fcm-token")
			){
				setBody(request)
			}
		}
	}
}