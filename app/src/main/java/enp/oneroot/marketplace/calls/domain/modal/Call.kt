package enp.oneroot.marketplace.calls.domain.modal

import enp.oneroot.marketplace.core.domain.CropTypes
import enp.oneroot.marketplace.home.domain.modal.Coordinates
import enp.oneroot.marketplace.home.domain.modal.Crop

data class Call<crop: Crop>(
	val farmer: Caller = Caller(),
	val buyer: Caller = Caller(),
	val cropId: String = "",
	val distance: Double = 0.0,
	val cropType: CropTypes = CropTypes.TENDER_COCONUT,
	val farmCoords: Coordinates = Coordinates(0.0, 0.0),
	val answered: Boolean = false,
	val callId: String? = null,
	val createdAt: String? = null,
	val endStamp: String? = null,
	val id: String? = null,
	val callType: CallType = CallType.MISSED,
	val crop: crop? = null,
	val duration: Int? = null
)
