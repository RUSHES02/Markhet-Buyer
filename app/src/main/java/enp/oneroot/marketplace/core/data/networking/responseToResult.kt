package enp.oneroot.marketplace.core.data.networking

import enp.oneroot.marketplace.core.data.ApiErrorResponse
import enp.oneroot.marketplace.core.domain.util.ErrorType
import enp.oneroot.marketplace.core.domain.util.NetworkError
import enp.oneroot.marketplace.core.domain.util.Result
import io.ktor.client.call.body
import io.ktor.client.statement.HttpResponse
import io.ktor.http.HttpStatusCode
import kotlinx.serialization.SerializationException

/**
 * Converts an [HttpResponse] to a [Result] object, handling success and error scenarios.
 *
 * This function is designed to process responses from network requests and map them to a `Result`
 * type, which can either be a successful `Result.Success` containing the parsed data, or a
 * `Result.Error` containing a `NetworkError` describing the failure.
 *
 * **Success Scenarios (200-299):**
 *   - If the response status code is within the 200-299 range (indicating success):
 *     - **No Content (204):** If the status is `HttpStatusCode.NoContent`, it's treated as a successful
 *       operation with no content. In this case, `Result.Success(Unit as T)` is returned, assuming `T` is `Unit`.
 *     - **Content Present:** Otherwise, the function attempts to deserialize the response body to type `T`.
 *       - If successful, `Result.Success(data)` is returned.
 *       - If a `SerializationException` occurs during deserialization, it's considered a serialization error,
 *         and `Result.Error(NetworkError.Serialization)` is returned.
 *
 * **Error Scenarios (400-599):**
 *   - If the response status code is within the 400-599 range (indicating a client or server error):
 *     - The function attempts to parse the error response body as an `ApiErrorResponse`.
 *       - If parsing fails (due to `SerializationException`), a `null` `errorBody` is used, and a generic error message is used.
 *     - A `NetworkError` is constructed based on the HTTP status code:
 *       - `HttpStatusCode.BadRequest`: `NetworkError.BadRequest`
 *       - `HttpStatusCode.Unauthorized`: `NetworkError.Unauthorized`
 *       - `HttpStatusCode.Forbidden`: `NetworkError.Forbidden`
 *       - `HttpStatusCode.NotFound`: `NetworkError.NotFound`
 *       - `HttpStatusCode.UnprocessableEntity`: `NetworkError.UnprocessableEntity`
 *       - Other 4xx-
 */
suspend inline fun <reified T> responseToResult(response: HttpResponse): Result<T, NetworkError> {
	return when (response.status.value) {
		in 200..299 -> {
			if (response.status == HttpStatusCode.NoContent) {
				Result.Success(Unit as T) // Assuming T is Unit
			} else {
				val data: T = try {
					response.body()
					
				} catch (e: SerializationException) {
					return Result.Error(NetworkError.Serialization)
				}
				Result.Success(data)
			}
		}
		in 400..599 -> {
			val errorBody: ApiErrorResponse? = try {
				response.body()
			} catch (e: SerializationException) {
				null // Fallback to a generic error if the error response can't be parsed
			}
			
			val errorMessage = errorBody?.message ?: "An error occurred (${response.status})"
			val networkError = when (response.status) {
				HttpStatusCode.BadRequest -> NetworkError.BadRequest(errorMessage)
				HttpStatusCode.Unauthorized -> NetworkError.Unauthorized(errorMessage)
				HttpStatusCode.Forbidden -> NetworkError.Forbidden(errorMessage)
				HttpStatusCode.NotFound -> NetworkError.NotFound(errorMessage)
				HttpStatusCode.UnprocessableEntity -> NetworkError.UnprocessableEntity(errorMessage)
                HttpStatusCode.GatewayTimeout -> NetworkError.GatewayTimeout
				else -> NetworkError.CustomError(errorMessage, ErrorType.UNKNOWN)
			}
			
			Result.Error(networkError)
		}
		else -> {
			Result.Error(NetworkError.UnknownError)
		}
	}
}