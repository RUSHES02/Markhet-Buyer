package com.example.markhetbuyerclient.core.data.networking

import com.example.markhetbuyerclient.authentication.data.remote.dto.FarmerDto
import com.example.markhetbuyerclient.authentication.data.remote.dto.RefreshTokenDto
import com.example.markhetbuyerclient.authentication.data.remote.request.RefreshTokenRequest
import com.example.markhetbuyerclient.authentication.data.remote.request.UpdateFcmTokenRequest
import com.example.markhetbuyerclient.core.domain.util.NetworkError
import com.example.markhetbuyerclient.core.domain.util.Result
import io.ktor.client.HttpClient
import io.ktor.client.request.headers
import io.ktor.client.request.patch
import io.ktor.client.request.post
import io.ktor.client.request.setBody
import io.ktor.http.ContentType
import io.ktor.http.contentType

class CoreDataSource(
	private val httpClient: HttpClient
) {
	suspend fun refreshAccessToken(
		request: RefreshTokenRequest
	): Result<RefreshTokenDto, NetworkError> {
		return safeCall<RefreshTokenDto> {
			httpClient.post(
				urlString = constructUrl("/auth/refresh")
			) {
				setBody(request)
				contentType(ContentType.Application.Json)
			}
		}
	}
	
	suspend fun updateFcmToken(
		request: UpdateFcmTokenRequest,
		userId: String
	): Result<FarmerDto, NetworkError> {
		return safeCall<FarmerDto> {
			httpClient.patch(
				urlString = constructUrl("/user")
			) {
				headers {
					append("userId", userId)
				}
				contentType(ContentType.Application.Json)
				setBody(request)
			}
		}
	}
}