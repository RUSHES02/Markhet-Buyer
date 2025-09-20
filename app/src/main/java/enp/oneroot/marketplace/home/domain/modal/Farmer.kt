package enp.oneroot.marketplace.home.domain.modal

data class Farmer(
	val farmId: String,
	val coordinates: Coordinates,
    val actualCoordinates: Coordinates? = null,
	val village: String = "",
	val taluk: String = "",
	val district: String = "",
	val pincode: String = "",
	val isFarmVerified: Boolean = false,
	val farmerId: String,
	val isFarmerVerified: Boolean = false,
	val language: String? = null,
	val farmerName: String = "",
	val preferredPaymentModes: List<String> = emptyList<String>(),
	val knownLanguages: List<String> = emptyList<String>(),

	val profileImage: String? = null,
	val userPlan: String? = null,
)
