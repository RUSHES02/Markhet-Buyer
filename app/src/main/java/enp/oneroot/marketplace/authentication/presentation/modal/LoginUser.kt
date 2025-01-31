package enp.oneroot.marketplace.authentication.presentation.modal

data class LoginUser(
	val mobileNumber: String = "",
	val otp: String = ""
)