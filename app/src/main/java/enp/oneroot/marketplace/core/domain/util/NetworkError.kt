package enp.oneroot.marketplace.core.domain.util

/**
 * Represents various types of network errors that can occur during network operations.
 *
 * This sealed class provides a structured way to handle different network error scenarios,
 * such as no internet connection, serialization issues, HTTP errors, and custom errors.
 *
 * Each error case carries a descriptive [message] and an associated [ErrorType]
 * to further categorize the specific error.
 *
 * @property message A human-readable description of the network error.
 * @property type The [ErrorType] that categorizes the specific nature of the error.
 */
sealed class NetworkError(
	open val message: String,
	val type: ErrorType
) : Error {
	object NoInternet : NetworkError("No internet connection.", ErrorType.NO_INTERNET)
	object Serialization : NetworkError("Serialization error occurred.", ErrorType.SERIALIZATION)
	object UnknownError : NetworkError("An unknown error occurred.", ErrorType.UNKNOWN)

    object GatewayTimeout: NetworkError("Gateway timeout.", ErrorType.GATEWAY_TIMEOUT)
	
	data class BadRequest(override val message: String) : NetworkError(message, ErrorType.BAD_REQUEST)
	data class Unauthorized(override val message: String) : NetworkError(message, ErrorType.UNAUTHORIZED)
	data class Forbidden(override val message: String) : NetworkError(message, ErrorType.FORBIDDEN)
	data class NotFound(override val message: String) : NetworkError(message, ErrorType.NOT_FOUND)
	data class UnprocessableEntity(override val message: String) : NetworkError(message, ErrorType.UNPROCESSABLE_ENTITY)
	
	data class ServerError(override val message: String) : NetworkError(message, ErrorType.SERVER_ERROR)
	
	data class CustomError(
		override val message: String,
		val customType: ErrorType
	) : NetworkError(message, customType)
}
