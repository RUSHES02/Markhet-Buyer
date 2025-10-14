package enp.oneroot.marketplace.core.domain.util

/**
 * @brief Enumeration representing different types of errors that can occur.
 *
 * This enum provides a standardized way to categorize and handle errors
 * in the application. Each enum value represents a distinct error type,
 * allowing for specific error handling and reporting.
 */
enum class ErrorType {
	NO_INTERNET,
	SERIALIZATION,
	UNKNOWN,
	BAD_REQUEST,
	UNAUTHORIZED,
	FORBIDDEN,
	NOT_FOUND,
	UNPROCESSABLE_ENTITY,
	SERVER_ERROR,
    GATEWAY_TIMEOUT
}
