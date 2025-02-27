package enp.oneroot.marketplace.authentication.presentation.state

import enp.oneroot.marketplace.authentication.domain.modal.SendOtp

/**
 * Represents the state of the "Send OTP" operation.
 *
 * This data class encapsulates the different states that the send OTP process can be in,
 * such as loading, success, or failure (implicitly represented by the absence of success).
 *
 * @property loading Indicates whether the send OTP process is currently in progress.
 *                   Defaults to `false`.
 * @property data    Holds the data associated with the send OTP operation, specifically the
 *                   response from the server.
 *                   Defaults to an empty [SendOtp] object.
 * @property success Indicates whether the send OTP operation was successful.
 */
data class SendOtpState(
	val loading: Boolean = false,
	val data: SendOtp = SendOtp(),
	val success: Boolean = false
)
