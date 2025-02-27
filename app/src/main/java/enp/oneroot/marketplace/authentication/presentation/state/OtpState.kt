package enp.oneroot.marketplace.authentication.presentation.state

/**
 * Represents the state of an OTP (One-Time Password) input field.
 *
 * This data class holds information about the current OTP code, the currently focused input field,
 * and the validity status of the entered code.
 *
 * @property code A list of integers representing the individual digits of the OTP code.
 *                 Each element in the list can be:
 *                 - `null`: if the corresponding digit field is empty.
 *                 - `Int`: if the corresponding digit field contains a digit.
 *                 The list has a fixed size of 4, representing a 4-digit OTP.
 *                 Defaults to a list of 4 null values, representing an empty OTP.
 * @property focusedIndex The index of the currently focused input field.
 *                         - `null`: if no input field is focused.
 *                         - `Int`: the index of the focused field (0-based, e.g., 0 for the first field, 3 for the last).
 *                         Defaults to `null`.
 * @property isValid A boolean indicating whether the entered OTP code is valid.
 *                    - `null`: if the validity is not yet determined (e.g., before a complete code is entered).
 *                    - `true`: if the entered code is valid.
 *                    - `false`: if the entered code is invalid.
 *                    Defaults to `null`.
 */
data class OtpState(
	val code: List<Int?> = (1..4).map { null },
	val focusedIndex: Int? = null,
	val isValid: Boolean? = null
)