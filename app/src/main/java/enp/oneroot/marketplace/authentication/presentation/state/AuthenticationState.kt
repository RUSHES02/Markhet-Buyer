package enp.oneroot.marketplace.authentication.presentation.state

import enp.oneroot.marketplace.authentication.domain.modal.Auth

/**
 * Represents the state of the authentication process.
 *
 * This data class encapsulates the different aspects of the authentication state,
 * including loading status, authentication details, state code, and success indication.
 *
 * @property loading Indicates whether the authentication process is currently in progress.
 *                   `true` if the process is loading, `false` otherwise. Default is `false`.
 * @property auth An [Auth] object containing the details related to the authentication,
 *                such as user information or tokens. Default is an empty [Auth] instance.
 * @property state An integer representing the current stage or status code of the
 *                 authentication process.
 * @property success Indicates whether the authentication process was successful.
 */
data class AuthenticationState (
	val loading: Boolean = false,
	val auth: Auth = Auth(),
	val state: Int = 0,
	val success: Boolean = false,
	val error: String? = null
)