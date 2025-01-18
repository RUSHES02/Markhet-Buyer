package enp.oneroot.marketplace.home.presentation.state

import enp.oneroot.marketplace.home.domain.modal.Crop

data class GetCropState<crop: Crop> (
	val loading: Boolean = false,
	val success: Boolean = false,
	val crop: crop? = null
)