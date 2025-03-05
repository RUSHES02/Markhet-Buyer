package enp.oneroot.marketplace.home.presentation.modals


/**
 * Represents detailed information about a specific crop.
 *
 * This data class holds the primary label and a sub-heading associated with a particular crop.
 *
 * @property label The main value of the detail of the crop, such as "700 Trees" or "Naati".
 * @property subHeading A secondary, more specific description or category for the crop (e.g., "Quantity", "Variety").
 */
data class CropDetail(
	val label: String,
	val subHeading: String,
)