package enp.oneroot.marketplace.authentication.presentation.modal

import enp.oneroot.marketplace.core.domain.CropTypes
import enp.oneroot.marketplace.home.domain.modal.Coordinates
import java.io.File

/**
 * Data class to represent the user data on boarding.
 * Stores the data of the user who is still in the authentication process.
 */
data class OnBoardingUser(
	val deviceId: String = "",
	val state: String = "",
	val district: String = "",
	val taluk: String = "",
	val village: String = "",
	val pincode: String = "",
	val fcmToken: String = "",
	val identity: String = "",
	val language: String = "",
	val mobileNumber: String = "",
	val name: String = "",
	val otp: String = "",
	val crops: List<CropTypes> = emptyList(),
	val coordinates: Coordinates = Coordinates(),
	val profileImage: File? = null,
)
