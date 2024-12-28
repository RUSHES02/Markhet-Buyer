package com.example.markhetbuyerclient.home.presentation.state

import com.example.markhetbuyerclient.home.domain.modal.FilterCategory
import com.example.markhetbuyerclient.home.presentation.modals.FilterTagUi

data class TurmericFilterState(
	override val harvested: FilterTagUi = FilterTagUi(
		name = "Ready to Harvest Wheat",
		category = FilterCategory.HARVEST,
		isSelected = false
	),
	override val verified: FilterTagUi = FilterTagUi(
		name = "Verified Wheat Farmer",
		category = FilterCategory.VERIFIED,
		isSelected = false
	),
	override val districts: List<FilterTagUi> = emptyList(),
	override val taluks: List<FilterTagUi> = emptyList(),
	override val varieties: List<FilterTagUi> = emptyList(),
	val polished: List<FilterTagUi> = emptyList(),
	val type: List<FilterTagUi> = emptyList(),
): FiltersState()
