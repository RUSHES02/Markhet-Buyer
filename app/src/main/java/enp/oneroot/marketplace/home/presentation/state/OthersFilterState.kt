package enp.oneroot.marketplace.home.presentation.state

import enp.oneroot.marketplace.home.domain.modal.CropReportedType
import enp.oneroot.marketplace.home.domain.modal.FilterCategory
import enp.oneroot.marketplace.home.presentation.modals.FilterTagUi

data class OthersFilterState(
    override val cnfReady: FilterTagUi = FilterTagUi(
        name = "Ready to Harvest",
        category = FilterCategory.MAYBE_READY,
        isSelected = false
    ),
    override val mayBeReady: FilterTagUi = FilterTagUi(
        name = "Verified Farmer",
        category = FilterCategory.PAKKA_READY,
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
): FiltersState()
