package enp.oneroot.marketplace.core.presentation.modal

import enp.oneroot.marketplace.core.domain.CropTypes
import enp.oneroot.marketplace.home.domain.modal.CropReportedType

/**
 * Data class representing the overview of a crop for display in the UI.
 *
 * This class encapsulates the essential details of a crop, including its name,
 * verification status, quantity, and other supplementary information relevant for
 * presentation in a user interface.
 *
 * @property name The name of the crop. This is a mandatory field.
 * @property isVerified Indicates whether the farm associated with the crop is verified. Defaults to `false`.
 * @property qty The quantity of the crop. This is a mandatory field, representing a numerical value with units.
 * @property subHeading A list of strings providing additional sub-headings related to the crop. Defaults to an empty list.
 * @property location The name of the village where the crop is located. Defaults to an empty string.
 * @property distance The distance to the crop location. Defaults to an empty string. The specific units (e.g., km).
 * @property info An optional list of strings providing more detailed information about the crop. Defaults to an empty list. Can be null.
 * @property cropId A unique identifier for the crop. This is a mandatory field, used for referencing and retrieving the crop.
 */
data class CropOverviewUi(
    val name: String,
    val isVerified: Boolean = false,
    val qty: String? = null,
    val subHeading: List<String> = emptyList<String>(),
    val location: String = "",
    val distance: String = "",
    val info: List<String>? = emptyList<String>(),
    val cropId: String,
    val cropType: CropTypes,

    val isNew: Boolean = false,
    val isPremium: Boolean? = null,
    val cropReportedType: CropReportedType? = null,
    val price : Int? = null,
    val images: List<String> = emptyList()
)