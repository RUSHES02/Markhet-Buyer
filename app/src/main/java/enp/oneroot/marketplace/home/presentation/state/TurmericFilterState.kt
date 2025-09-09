package enp.oneroot.marketplace.home.presentation.state

import enp.oneroot.marketplace.home.domain.modal.CropReportedType
import enp.oneroot.marketplace.home.domain.modal.FilterCategory
import enp.oneroot.marketplace.home.presentation.modals.FilterTagUi

/**
 * Represents the state of filters applied to a list of turmeric.
 *
 * This data class holds the state of various filter tags related to banana characteristics
 * such as harvest status, farmer verification, geographical location (districts, taluks), and
 * banana variety. It inherits from [FiltersState], suggesting that it is part of a larger
 * filtering system.
 *
 * @property cnfReady Represents the filter tag for bananas that are "Ready to Harvest".
 * @property mayBeReady Represents the filter tag for bananas from "Verified Farmers".
 * @property districts A list of [FilterTagUi] representing the selected districts.
 *                    Defaults to an empty list, indicating no districts are selected initially.
 * @property taluks A list of [FilterTagUi] representing the selected taluks (sub-districts).
 *                 Defaults to an empty list, indicating no taluks are selected initially.
 * @property varieties A list of [FilterTagUi] representing the selected banana varieties.
 *                    Defaults to an empty list, indicating no varieties are selected initially.
 *
 * @see FilterTagUi
 * @see FilterCategory
 * @see FiltersState
 */
data class TurmericFilterState(
	override val cnfReady: FilterTagUi = FilterTagUi(
		name = "Pakka Ready",
		category = FilterCategory.PAKKA_READY,
		isSelected = false,
	),
	override val mayBeReady: FilterTagUi = FilterTagUi(
		name = "May be Ready",
		category = FilterCategory.MAYBE_READY,
		isSelected = false
	),
	override val farmerReported: FilterTagUi = FilterTagUi(
		name = "Farmer Reported",
		category = FilterCategory.FARMER_REPORTED,
		isSelected = false,
	),
	override val cropReportedType: CropReportedType? = null,
	override val districts: List<FilterTagUi> = emptyList(),
	override val taluks: List<FilterTagUi> = emptyList(),
	override val varieties: List<FilterTagUi> = emptyList(),
	val polished: List<FilterTagUi> = emptyList(),
	val type: List<FilterTagUi> = emptyList(),
): FiltersState()
