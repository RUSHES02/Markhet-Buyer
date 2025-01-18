package enp.oneroot.marketplace.home.presentation.state

import enp.oneroot.marketplace.home.domain.modal.FilterCategory
import enp.oneroot.marketplace.home.presentation.modals.FilterTagUi

abstract class FiltersState(
	open val harvested: FilterTagUi = FilterTagUi(
		name = "Ready to Harvest",
		category = FilterCategory.HARVEST,
		isSelected = false
	),
	open val verified: FilterTagUi = FilterTagUi(
		name = "Verified farmer",
		category = FilterCategory.VERIFIED,
		isSelected = false
	),
	open val districts: List<FilterTagUi> = emptyList<FilterTagUi>(),
	open val taluks: List<FilterTagUi> = emptyList<FilterTagUi>(),
	open val varieties: List<FilterTagUi> = emptyList<FilterTagUi>()
)
