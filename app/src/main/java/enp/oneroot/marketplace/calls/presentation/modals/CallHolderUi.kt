package enp.oneroot.marketplace.calls.presentation.modals

import enp.oneroot.marketplace.calls.domain.modal.CallType
import enp.oneroot.marketplace.core.domain.CropTypes
import java.time.LocalDate

data class CallHolderUi(
	val name: String,
	val qty: String,
	val village: String = "",
	val distance: String = "",
	val duration: String? = null,
	val callType: CallType,
	val timeStamp: String,
	val date: LocalDate?,
	val cropId: String,
	val cropType: CropTypes,
	val farmerId: String
)