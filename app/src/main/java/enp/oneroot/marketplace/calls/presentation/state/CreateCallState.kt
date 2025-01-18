package enp.oneroot.marketplace.calls.presentation.state

import enp.oneroot.marketplace.calls.domain.modal.Call
import enp.oneroot.marketplace.home.domain.modal.Crop


data class CreateCallState(
	val loading: Boolean = false,
	val success: Boolean = false,
	val data: Call<out Crop> = Call()
)
