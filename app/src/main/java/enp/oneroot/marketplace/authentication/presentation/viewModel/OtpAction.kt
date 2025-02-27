package enp.oneroot.marketplace.authentication.presentation.viewModel

/**
 * Sealed interface representing actions related to OTP (One-Time Password) input.
 * This interface defines the different events or actions that can occur during the OTP input process,
 * such as entering a digit, changing the focused input field, or pressing the back button on the keyboard.
 */
sealed interface OtpAction {
	data class OnEnterNumber(val number: Int?, val index: Int): OtpAction
	data class OnChangeFieldFocused(val index: Int): OtpAction
	data object OnKeyboardBack: OtpAction
}