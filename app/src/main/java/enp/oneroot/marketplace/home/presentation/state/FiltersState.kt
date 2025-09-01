package enp.oneroot.marketplace.home.presentation.state

import enp.oneroot.marketplace.home.domain.modal.CropReportedType
import enp.oneroot.marketplace.home.domain.modal.FilterCategory
import enp.oneroot.marketplace.home.presentation.modals.FilterTagUi

/**
 * `FiltersState` is an abstract class that represents the state of filters applied to a list of items.
 * It defines the common filter properties and their default values.
 *
 * This class is designed to be extended by concrete filter state classes that represent specific filter configurations.
 *
 * @property cnfReady Represents the filter for items that are ready to be harvested.
 *                     It's a [FilterTagUi] object with the name "Ready to Harvest", category [FilterCategory.HARVEST], and initially not selected.
 * @property mayBeReady Represents the filter for items associated with a verified farmer.
 *                    It's a [FilterTagUi] object with the name "Verified farmer", category [FilterCategory.VERIFIED], and initially not selected.
 * @property districts Represents the list of filters for different districts.
 *                     It's a list of [FilterTagUi] objects, initially empty.
 * @property taluks Represents the list of filters for different taluks.
 *                  It's a list of [FilterTagUi] objects, initially empty.
 * @property varieties Represents the list of filters for different varieties.
 *                    It's a list of [FilterTagUi] objects, initially empty.
 */
abstract class FiltersState(
	open val cnfReady: FilterTagUi = FilterTagUi(
		name = "Pakka Ready",
		category = FilterCategory.PAKKA_READY,
		isSelected = false
	),
	open val mayBeReady: FilterTagUi = FilterTagUi(
		name = "May be ready",
		category = FilterCategory.MAYBE_READY,
		isSelected = false
	),
	open val farmerReported: FilterTagUi = FilterTagUi(
        name = "Farmer Reported",
        category = FilterCategory.FARMER_REPORTED,
        isSelected = false,
    ),

	open val cropReportedType: CropReportedType? = CropReportedType.MAYBE_READY,
	open val districts: List<FilterTagUi> = emptyList<FilterTagUi>(),
	open val taluks: List<FilterTagUi> = emptyList<FilterTagUi>(),
	open val varieties: List<FilterTagUi> = emptyList<FilterTagUi>()
)
