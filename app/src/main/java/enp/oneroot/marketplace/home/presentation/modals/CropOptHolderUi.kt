package enp.oneroot.marketplace.home.presentation.modals

import enp.oneroot.marketplace.core.presentation.modal.CropOverviewUi


/**
 * Data class representing the UI state of a crop option holder.
 *
 * This class encapsulates the data needed to display a single crop within a list of
 * potential crop options. It includes information about the crop's readiness for harvest,
 * any distress it might be experiencing, the underlying crop details, and the ID of the
 * farmer associated with it.
 *
 * @property readyToHarvest Indicates whether the crop is ready to be harvested.
 *                           Defaults to `false`.
 * @property distress Indicates whether the crop is currently experiencing any distress.
 *                   Defaults to `false`.
 * @property crop The [CropOverviewUi] object containing the detailed information about the crop.
 * @property farmerId The unique identifier of the farmer who owns/manages this crop.
 */
data class CropOptHolderUi(
	val readyToHarvest: Boolean = false,
	val distress: Boolean = false,
	val crop: CropOverviewUi,
	val farmerId: String,
)