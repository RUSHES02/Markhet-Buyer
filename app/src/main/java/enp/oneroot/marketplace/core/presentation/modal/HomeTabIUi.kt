package enp.oneroot.marketplace.core.presentation.modal

import enp.oneroot.marketplace.core.domain.CropTypes

data class CropTabIUi(
	val cropType: CropTypes,
	val selected: Boolean,
	val isReadyToHarvest: Boolean = false
)
