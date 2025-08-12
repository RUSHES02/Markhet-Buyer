package enp.oneroot.marketplace.authentication.presentation.modal

import enp.oneroot.marketplace.home.domain.modal.Coordinates

/**
 * Data class to represent the user data on boarding.
 * Stores the data of the user who is still in the authentication process.
 */
data class OnBoardingUser(
	val deviceId: String = "",
	val district: String = "",
	val fcmToken: String = "",
	val identity: String = "",
	val language: String = "",
	val mobileNumber: String = "",
	val name: String = "",
	val otp: String = "",
	val state: String = "",
	val districtId: String = "",
	val taluk: String = "",
	val village: String = "",
	val pincode: String = "",
	val crops: List<String> = emptyList<String>(),
	val coordinates: Coordinates = Coordinates()
)
