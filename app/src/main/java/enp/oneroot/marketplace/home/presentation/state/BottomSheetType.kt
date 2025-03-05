package enp.oneroot.marketplace.home.presentation.state

/**
 * Enum class representing the different types of bottom sheets that can be displayed.
 * Each enum value corresponds to a specific type of content or functionality
 * to be shown within a bottom sheet. This enum class is tied for the home screen
 * bottom sheet. The "CROP_DETAILS" is to display the crop details of the selected crop.
 * The "FARM_LIST" is to display the list of farms in the bottom sheet
 */
enum class BottomSheetType {
	FARM_LIST,
	CROP_DETAILS
}