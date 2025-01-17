package com.example.markhetbuyerclient.authentication.data.remote.networking

import com.example.markhetbuyerclient.authentication.data.remote.dto.AuthenticateDto
import com.example.markhetbuyerclient.authentication.data.remote.dto.GetCoordinatesDto
import com.example.markhetbuyerclient.authentication.data.remote.dto.GetStreamTokenDto
import com.example.markhetbuyerclient.authentication.data.remote.dto.PinCodeResponseDto
import com.example.markhetbuyerclient.authentication.data.remote.dto.RefreshTokenDto
import com.example.markhetbuyerclient.authentication.data.remote.dto.SendOtpDto
import com.example.markhetbuyerclient.authentication.data.remote.mapper.toAuth
import com.example.markhetbuyerclient.authentication.data.remote.mapper.toCoordinates
import com.example.markhetbuyerclient.authentication.data.remote.mapper.toPinCodeResponse
import com.example.markhetbuyerclient.authentication.data.remote.mapper.toRefreshToken
import com.example.markhetbuyerclient.authentication.data.remote.mapper.toSendOtp
import com.example.markhetbuyerclient.authentication.data.remote.mapper.toStreamToken
import com.example.markhetbuyerclient.authentication.data.remote.request.LoginRequest
import com.example.markhetbuyerclient.authentication.data.remote.request.RefreshTokenRequest
import com.example.markhetbuyerclient.authentication.data.remote.request.SendOtpRequest
import com.example.markhetbuyerclient.authentication.data.remote.request.SignUpRequest
import com.example.markhetbuyerclient.authentication.data.remote.request.UpdateFcmRequest
import com.example.markhetbuyerclient.authentication.domain.modal.Auth
import com.example.markhetbuyerclient.authentication.domain.modal.PincodeInfoList
import com.example.markhetbuyerclient.authentication.domain.modal.RefreshToken
import com.example.markhetbuyerclient.authentication.domain.modal.SendOtp
import com.example.markhetbuyerclient.authentication.domain.modal.StreamToken
import com.example.markhetbuyerclient.core.data.networking.constructUrl
import com.example.markhetbuyerclient.core.data.networking.safeCall
import com.example.markhetbuyerclient.core.domain.util.NetworkError
import com.example.markhetbuyerclient.core.domain.util.Result
import com.example.markhetbuyerclient.core.domain.util.map
import com.example.markhetbuyerclient.home.domain.modal.Coordinates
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