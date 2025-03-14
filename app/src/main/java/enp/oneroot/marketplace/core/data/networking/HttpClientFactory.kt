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
import io.ktor.client.request.header
import io.ktor.client.request.post
import io.ktor.client.request.setBody
import io.ktor.http.ContentType
import io.ktor.http.contentType
import io.ktor.serialization.kotlinx.json.json
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock
import kotlinx.serialization.json.Json
import kotlin.time.Duration.Companion.seconds

/**
 * A factory object responsible for creating and configuring HTTP clients.
 *
 * This object provides a centralized way to create `HttpClient` instances
 * with predefined configurations, such as content negotiation, logging,
 * timeouts, and authentication. It also handles token refreshing using a
 * `TokenManager`.
 */
object HttpClientFactory {
	private val mutex = Mutex()
	/**
	 * Creates and configures an [HttpClient] for making API requests, including token refresh handling.
	 *
	 * This function sets up two HTTP clients:
	 * 1. **refreshClient:** Used specifically for refreshing access tokens.
	 * 2. **client:** The main HTTP client used for general API requests.
	 *
	 * The `client` is configured with:
	 *   - Logging: Logs all requests and responses.
	 *   - Content Negotiation: Handles JSON serialization and deserialization.
	 *   - Authentication: Uses Bearer token authentication with automatic token refresh.
	 *   - Default Request Settings: Sets the default content type to `application/json`.
	 *
	 * The `refreshClient` is configured with:
	 *    - Content Negotiation: Handles JSON serialization and deserialization.
	 *    - Timeout: Sets connect, request and socket timeouts to 60 seconds.
	 *
	 * **Token Refresh Logic:**
	 *   - The `refreshTokens` block within the `Auth` plugin handles the token refresh process.
	 *   - It first checks if a refresh token is available. If not, it clears the stored tokens and throws an exception.
	 *   - It makes a `POST` request to the `/auth/refresh` endpoint with the refresh token.
	 *   - If the request is successful, it updates the stored access and refresh tokens.
	 *   - If the request fails or an exception occurs, it clears the stored tokens and throws an exception.
	 *   - It uses a `Mutex` to ensure that only one token refresh request is active
	 */
	fun create (
		engine: HttpClientEngine,
		tokenManager: TokenManager,
	): HttpClient {
		
		// Http client for refresh tokens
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
		
		// Http client for main requests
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
				val accessToken = tokenManager.getAccessToken()
				if (!accessToken.isNullOrBlank()) {
					Log.d("HttpClient", "Adding Authorization Header: Bearer $accessToken")
					header("Authorization", "Bearer $accessToken")
				} else {
					Log.d("HttpClient", "No access token found, request sent without Authorization header!")
				}
			}
			
			install(Auth){
				
				bearer {
					loadTokens {
						val accessToken: String? = tokenManager.getAccessToken()
						val refreshToken = tokenManager.getRefreshToken()
						
//						if (accessToken != null && refreshToken != null) {
						accessToken?.let {
							BearerTokens(
								accessToken = accessToken,
								refreshToken = refreshToken!!
							)
						}
//						} else {
//							// Handle case when tokens are not available
//							Log.d("HttpClient", "loadTokens: Tokens are null $accessToken")
//							throw Throwable("Tokens are null, cannot load BearerTokens")
//						}
					}
					refreshTokens {
						mutex.withLock {
							val refreshToken = tokenManager.getRefreshToken()
							val accessToken = tokenManager.getAccessToken()
							Log.d("HttpClient", "refreshTokens: $accessToken")
							try {
								if (refreshToken.isNullOrBlank()) {
									Log.d("HttpClient", "refreshTokens: Refresh token is null")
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
										null
									}
									is Result.Success -> {
										Log.d("HttpClient", "refreshTokens: ${result.data.data.accessToken}")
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
								Log.d("HttpClient", "refreshTokens: ${e.message}")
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
						Log.d("HttpClient", "sendWithoutToken: $accessToken")
						Log.d("HttpClient", "sendWithoutToken: ${accessToken != null && (
							request.url.host == "ec2-43-204-114-19.ap-south-1.compute.amazonaws.com" &&
								request.url.port == 8001 || request.url.port == 8000
							)}")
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