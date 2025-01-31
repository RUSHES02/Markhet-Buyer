package enp.oneroot.marketplace.home.presentation.state

import enp.oneroot.marketplace.home.domain.modal.FilterCategory
import enp.oneroot.marketplace.home.presentation.modals.FilterTagUi

data class TurmericFilterState(
	override val harvested: FilterTagUi = FilterTagUi(
		name = "Harvest",
		category = FilterCategory.HARVEST,
		isSelected = false
	),
	override val verified: FilterTagUi = FilterTagUi(
		name = "Verified Farmer",
		category = FilterCategory.VERIFIED,
		isSelected = false
	),
	override val districts: List<FilterTagUi> = emptyList(),
	override val taluks: List<FilterTagUi> = emptyList(),
	override val varieties: List<FilterTagUi> = emptyList(),
	val polished: List<FilterTagUi> = emptyList(),
	val type: List<FilterTagUi> = emptyList(),
): FiltersState()
