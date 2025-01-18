package enp.oneroot.marketplace.calls.presentation.state

import enp.oneroot.marketplace.calls.domain.modal.Call
import enp.oneroot.marketplace.home.domain.modal.Crop

data class CallRecordState(
	val loading: Boolean = false,
	val success: Boolean = false,
	val calls: List<Call<Crop>> = emptyList(),
	val isLoading: Boolean = false,
	val error: String? = null,
	val endReached: Boolean = false,
	val page: Int = 1
)
