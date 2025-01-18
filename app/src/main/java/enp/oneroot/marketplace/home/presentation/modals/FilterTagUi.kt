package enp.oneroot.marketplace.home.presentation.modals

import enp.oneroot.marketplace.home.domain.modal.FilterCategory

data class FilterTagUi(
	val name: String,
	val category: FilterCategory = FilterCategory.OTHER,
	val isSelected: Boolean,
	val variableName: String = ""
)
