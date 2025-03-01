package enp.oneroot.marketplace.core.domain.util

// Type alias to represent domain-specific errors.
typealias DomainError = Error

/**
 * A sealed interface representing a generic result with either:
 * - `Success(data: D)`: Contains the successful result.
 * - `Error(error: E)`: Contains an error of type `E` (must extend `Error`).
 */
sealed interface Result<out D, out E: Error> {
    data class Success<out D>(val data: D): Result<D, Nothing>
    data class Error<out E: DomainError>(val error: E): Result<Nothing, E>
}

/**
 * Maps a successful result (`Success<D>`) to a new result of type `Result<R, E>`.
 * If the result is an error, it remains unchanged.
 */
inline fun <T, E: Error, R> Result<T, E>.map(map: (T) -> R): Result<R, E> {
    return when (this) {
        is Result.Error -> Result.Error(error)  // Pass through error unchanged.
        is Result.Success -> Result.Success(map(data))  // Apply mapping function to success data.
    }
}

/**
 * Converts a successful result (`Success<T>`) into an `EmptyResult<E>` (Success<Unit>).
 * If the result is an error, it remains unchanged.
 */
fun <T, E: Error> Result<T, E>.asEmptyDataResult(): EmptyResult<E> {
    return map { Unit }  // Converts success value to `Unit`
}

/**
 * Executes the given action if the result is a `Success<T>`.
 * Returns the original result unchanged.
 */
inline fun <T, E: Error> Result<T, E>.onSuccess(action: (T) -> Unit): Result<T, E> {
    return when (this) {
        is Result.Error -> this  // Return unchanged if an error.
        is Result.Success -> {
            action(data)  // Execute action with success data.
            this  // Return unchanged.
        }
    }
}

/**
 * Executes the given action if the result is an `Error<E>`.
 * Returns the original result unchanged.
 */
inline fun <T, E: Error> Result<T, E>.onError(action: (E) -> Unit): Result<T, E> {
    return when (this) {
        is Result.Error -> {
            action(error)  // Execute action with error data.
            this  // Return unchanged.
        }
        is Result.Success -> this  // Return unchanged if success.
    }
}

// Type alias for results that return no data (`Unit`) but may contain an error.
typealias EmptyResult<E> = Result<Unit, E>