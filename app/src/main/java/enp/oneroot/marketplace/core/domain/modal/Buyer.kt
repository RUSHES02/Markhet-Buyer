package enp.oneroot.marketplace.core.domain.modal

import enp.oneroot.marketplace.core.domain.CropTypes

/**
 * A data class entity that represents a Buyer. This is the user class of the application
 */
data class Buyer(
	val id: String? = "",
	val isVerified: Boolean = false,
	val identity: String = "BUYER",
	val language: String? = "",
	val mobileNumber: String? = "",
	val name: String? = "",
	val pincode: String? = "",
	val taluk: String? = "",
	val village: String? = "",
	val district: String?= "",
	val crops: CropTypes = CropTypes.TENDER_COCONUT,
)