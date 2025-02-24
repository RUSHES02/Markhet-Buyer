package enp.oneroot.marketplace.core.data.networking

import android.util.Log
import enp.oneroot.marketplace.authentication.data.remote.dto.RefreshTokenResponse
import enp.oneroot.marketplace.authentication.data.remote.request.RefreshTokenRequest
import enp.oneroot.marketplace.core.data.local.TokenManager
import enp.oneroot.marketplace.core.domain.util.Result
import io.ktor.client.HttpClient
import io.ktor.client.engine.HttpClientEngine
import io.ktor.client.plugins.HttpTimeout
import io.ktor.client.plugins.auth.Auth
import io.ktor.client.plugins.auth.providers.BearerTokens
import io.ktor.client.plugins.auth.providers.bearer
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.plugins.defaultRequest
import io.ktor.client.plugins.logging.ANDROID
import io.ktor.client.plugins.logging.LogLevel
import io.ktor.client.plugins.logging.Logger
import io.ktor.client.plugins.logging.Logging
import io.ktor.client.request.post
import io.ktor.client.request.setBody
import io.ktor.http.ContentType
import io.ktor.http.contentType
import io.ktor.serialization.kotlinx.json.json
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock
import kotlinx.serialization.json.Json
import kotlin.time.Duration.Companion.seconds

object HttpClientFactory {
	private val mutex = Mutex()
	fun create (
		engine: HttpClientEngine,
		tokenManager: TokenManager,
	): HttpClient {
		
		val refreshClient = HttpClient(engine) {
			install(ContentNegotiation) {
				json(
					json = Json {
						ignoreUnknownKeys = true
						prettyPrint = true
						isLenient = true
						encodeDefaults = true
					}
				)
			}
			install(HttpTimeout) {
				connectTimeoutMillis = 60.seconds.inWholeMilliseconds
				requestTimeoutMillis = 60.seconds.inWholeMilliseconds
				socketTimeoutMillis = 60.seconds.inWholeMilliseconds
			}
		}
		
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
						encodeDefaults = true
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
						
						if (accessToken != null && refreshToken != null) {
							BearerTokens(
								accessToken = accessToken,
								refreshToken = refreshToken
							)
						} else {
							// Handle case when tokens are not available
							Log.d("HttpClient", "ApiCall Error: Tokens are null, cannot load BearerTokens")
							throw Throwable("Tokens are null, cannot load BearerTokens")
						}
					}
					refreshTokens {
						mutex.withLock {
							val refreshToken = tokenManager.getRefreshToken()
							try {
								Log.d("HttpClient", "refreshTokens1: $refreshToken")
								if (refreshToken.isNullOrBlank()) {
									tokenManager.clearToken()
									Log.d("HttpClient", "refreshTokens2: $refreshToken")
									throw Throwable("Refresh token is null")
								}
								
								val result = safeCall<RefreshTokenResponse> {
									refreshClient.post(
										urlString = constructUrl("/auth/refresh")
									) {
										setBody(RefreshTokenRequest(refreshToken = refreshToken))
										contentType(ContentType.Application.Json)
									}
								}
								when (result){
									is Result.Error -> {
										Log.e("HttpClient", "Refresh Error: ${result.error.message}")
										tokenManager.clearToken()
										null
									}
									is Result.Success -> {
										Log.d("HttpClient", "Refresh Success: ${result.data.data.refreshToken}")
										tokenManager.saveAccessTokens(
											accessToken = result.data.data.accessToken,
											refreshToken = result.data.data.refreshToken
										)
										return@refreshTokens BearerTokens(
											accessToken = result.data.data.accessToken,
											refreshToken = result.data.data.refreshToken
										)
									}
								}
								
							} catch (e: Exception){
								Log.d("HttpClient", "${e.message}")
								tokenManager.clearToken()
								throw Throwable("Failed to refresh tokens")
							}
							finally {
								Log.d("HttpClient", "Refresh Finally")
								refreshClient.close()
							}
						}
					}
					
					sendWithoutRequest { request ->
						val accessToken = tokenManager.getAccessToken()
						accessToken != null && (
							request.url.host == "ec2-43-204-114-19.ap-south-1.compute.amazonaws.com" &&
								request.url.port == 8001 || request.url.port == 8000
							)
					}
				}
			}
		}
		
		return client
	}
}