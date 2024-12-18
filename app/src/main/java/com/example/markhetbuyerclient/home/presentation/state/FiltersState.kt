package com.example.markhetbuyerclient.home.presentation.state

import com.example.markhetbuyerclient.home.domain.modal.FilterCategory
import com.example.markhetbuyerclient.home.presentation.modals.FilterTagUi

data class FiltersState(
	val harvested: FilterTagUi = FilterTagUi(
		name = "Ready to Harvest",
		category = FilterCategory.HARVEST,
		isSelected = false
	),
	val verified: FilterTagUi = FilterTagUi(
		name = "Verified farmer",
		category = FilterCategory.VERIFIED,
		isSelected = false
	),
	val districts: List<FilterTagUi> = emptyList<FilterTagUi>(),
	val taluks: List<FilterTagUi> = emptyList<FilterTagUi>(),
	val varieties: List<FilterTagUi> = emptyList<FilterTagUi>()
)
