package com.example.markhetbuyerclient.core.data.networking

import android.util.Log
import com.example.markhetbuyerclient.authentication.data.remote.dto.RefreshTokenDto
import com.example.markhetbuyerclient.authentication.data.remote.request.RefreshTokenRequest
import com.example.markhetbuyerclient.core.data.local.TokenManager
import com.example.markhetbuyerclient.core.domain.util.NetworkError
import com.example.markhetbuyerclient.core.domain.util.Result
import com.example.markhetbuyerclient.core.domain.util.onError
import com.example.markhetbuyerclient.core.domain.util.onSuccess
import io.ktor.client.HttpClient
import io.ktor.client.engine.HttpClientEngine
import io.ktor.client.plugins.auth.Auth
import io.ktor.client.plugins.auth.providers.BearerTokens
import io.ktor.client.plugins.auth.providers.bearer
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.plugins.defaultRequest
import io.ktor.client.plugins.logging.ANDROID
import io.ktor.client.plugins.logging.LogLevel
import io.ktor.client.plugins.logging.Logger
import io.ktor.client.plugins.logging.Logging
import io.ktor.client.request.headers
import io.ktor.client.request.post
import io.ktor.client.request.setBody
import io.ktor.http.ContentType
import io.ktor.http.contentType
import io.ktor.serialization.kotlinx.json.json
import kotlinx.serialization.json.Json

object HttpClientFactory {
	
	fun create (
		engine: HttpClientEngine,
		tokenManager: TokenManager,
	): HttpClient {
		val TAG = "HttpClientFactory"
		
		val client = HttpClient(engine){
			install(Logging){
				level = LogLevel.ALL
				logger = Logger.ANDROID
			}
			
			install(ContentNegotiation){
				json(
					json = Json {
						ignoreUnknownKeys = true
						prettyPrint = true
						isLenient = true
					}
				)
			}
			
			defaultRequest {
				contentType(ContentType.Application.Json)
			}
			
			install(Auth){
				bearer {
					loadTokens {
						val accessToken: String? = tokenManager.getAccessToken()
						val refreshToken = tokenManager.getRefreshToken()
						Log.d(TAG, "sendWithToken: $accessToken")
						
						if (accessToken != null && refreshToken != null) {
							BearerTokens(
								accessToken = accessToken,
								refreshToken = refreshToken
							)
						} else {
							// Handle case when tokens are not available
							throw IllegalStateException("Tokens are null, cannot load BearerTokens")
						}
					}
					refreshTokens {
						val accessToken = tokenManager.getAccessToken()
						val refreshToken = tokenManager.getRefreshToken()
						
						val refreshClient = HttpClient {
							install(ContentNegotiation) {
								json(
									json = Json {
										ignoreUnknownKeys = true
									}
								)
							}
						}
						val response: Result<RefreshTokenDto, NetworkError> =
							safeCall<RefreshTokenDto> {
								refreshClient.post(
									urlString = constructUrl("/auth/refresh")
								) {
									setBody(RefreshTokenRequest(refreshToken = refreshToken!!))
									contentType(ContentType.Application.Json)
									headers {
										append("Authorization", "Bearer $accessToken")
									}
								}
							}.onSuccess {
								tokenManager.saveAccessTokens(
									accessToken = it.accessToken,
									refreshToken = it.refreshToken
								)
								BearerTokens(
									accessToken = it.accessToken,
									refreshToken = it.refreshToken
								)
								refreshClient.close()
							}.onError {
								tokenManager.clearToken()
								refreshClient.close()
							}
						BearerTokens(
							accessToken = "",
							refreshToken = ""
						)
					}
					
					sendWithoutRequest { request ->
						val accessToken = tokenManager.getAccessToken()
						Log.d(TAG, "sendWithoutToken: $accessToken")
						accessToken != null && (
							request.url.host == "ec2-13-233-46-16.ap-south-1.compute.amazonaws.com" &&
								request.url.port == 8000
							)					}
				}
			}
		}
		
		return client
	}
}