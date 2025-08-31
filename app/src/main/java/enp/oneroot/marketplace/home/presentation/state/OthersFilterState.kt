package enp.oneroot.marketplace.home.presentation.state

import enp.oneroot.marketplace.home.domain.modal.FilterCategory
import enp.oneroot.marketplace.home.presentation.modals.FilterTagUi

data class OthersFilterState(
    override val cnfReady: FilterTagUi = FilterTagUi(
        name = "Ready to Harvest",
        category = FilterCategory.HARVEST,
        isSelected = false
    ),
    override val mayBeReady: FilterTagUi = FilterTagUi(
        name = "Verified Farmer",
        category = FilterCategory.VERIFIED,
        isSelected = false
    ),
    override val districts: List<FilterTagUi> = emptyList(),
    override val taluks: List<FilterTagUi> = emptyList(),
    override val varieties: List<FilterTagUi> = emptyList(),
): FiltersState()
