package enp.oneroot.marketplace.home.presentation.modals

import enp.oneroot.marketplace.core.presentation.modal.CropOverviewUi

data class FarmOptHolderUi(
	val readyToHarvest: Boolean = false,
	val distress: Boolean = false,
	val crop: CropOverviewUi,
	val farmerId: String,
)
